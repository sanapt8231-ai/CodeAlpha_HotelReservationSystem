import java.io.*;
import java.util.*;

class Room {
    int roomNo;
    String type;
    boolean available;

    Room(int roomNo, String type) {
        this.roomNo = roomNo;
        this.type = type;
        this.available = true;
    }
}

public class HotelReservationSystem {

    static Scanner sc = new Scanner(System.in);

    static Room[] rooms = {
            new Room(101, "Standard"),
            new Room(102, "Standard"),
            new Room(201, "Deluxe"),
            new Room(202, "Deluxe"),
            new Room(301, "Suite")
    };

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. Search Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. View Booking Details");
            System.out.println("5. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    searchRooms();
                    break;

                case 2:
                    bookRoom();
                    break;

                case 3:
                    cancelReservation();
                    break;

                case 4:
                    viewBookings();
                    break;

                case 5:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);
    }

    static void searchRooms() {

        System.out.println("\nAvailable Rooms:");

        for (Room r : rooms) {
            System.out.println("Room No: " + r.roomNo +
                    " | Type: " + r.type +
                    " | Available: " + r.available);
        }
    }

    static void bookRoom() {

        sc.nextLine();

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Room Number: ");
        int roomNo = sc.nextInt();

        for (Room r : rooms) {

            if (r.roomNo == roomNo) {

                if (r.available) {

                    System.out.println("Payment Successful!");

                    r.available = false;

                    try {
                        FileWriter fw = new FileWriter("bookings.txt", true);
                        fw.write("Customer: " + name +
                                ", Room: " + roomNo +
                                ", Type: " + r.type + "\n");
                        fw.close();
                    } catch (Exception e) {
                        System.out.println("File Error");
                    }

                    System.out.println("Room Booked Successfully!");
                } else {
                    System.out.println("Room Already Booked!");
                }
                return;
            }
        }

        System.out.println("Room Not Found!");
    }

    static void cancelReservation() {

        System.out.print("Enter Room Number: ");
        int roomNo = sc.nextInt();

        for (Room r : rooms) {

            if (r.roomNo == roomNo) {

                if (!r.available) {
                    r.available = true;
                    System.out.println("Reservation Cancelled!");
                } else {
                    System.out.println("Room is not booked.");
                }
                return;
            }
        }

        System.out.println("Room Not Found!");
    }

    static void viewBookings() {

        try {
            File file = new File("bookings.txt");

            if (!file.exists()) {
                System.out.println("No Bookings Found.");
                return;
            }

            Scanner fileReader = new Scanner(file);

            System.out.println("\nBooking Details:");

            while (fileReader.hasNextLine()) {
                System.out.println(fileReader.nextLine());
            }

            fileReader.close();

        } catch (Exception e) {
            System.out.println("Error Reading File");
        }
    }
}