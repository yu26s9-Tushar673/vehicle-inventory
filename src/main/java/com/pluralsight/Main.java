package com.pluralsight;

import java.util.Scanner;

public class Main
{
    static void main()
    {
        Scanner scanner = new Scanner(System.in);
        Vehicle[] vehicles = new Vehicle[20];
        int counter = 6;
        vehicles[0] = new Vehicle(101121, "Ford Explorer" ,"Red",45000,13500);
        vehicles[1] = new Vehicle(101122,"Toyota Camry" ,"Blue" ,60000,11000);
        vehicles[2] = new Vehicle(101123,"Chevrolet Malibu", "Black" ,50000,9700);
        vehicles[3] = new Vehicle(101124, "Honda Civic", "White" ,70000,7500);
        vehicles[4] = new Vehicle(101125, "Subaru Outback" , "Green" ,55000,14500);
        vehicles[5] = new Vehicle(101126, "Jeep Wrangler" , "Yellow" ,30000,16000);

        int command;

        do {
            System.out.println("What do you want to do?");
            System.out.println(" 1 - List all vehicles");
            System.out.println(" 2 - Search by make/model");
            System.out.println(" 3 - Search by price range");
            System.out.println(" 4 - Search by color");
            System.out.println(" 5 - Add a vehicle");
            System.out.println(" 6 - Quit");
            System.out.print("Enter your command: ");
            command = scanner.nextInt();
            scanner.nextLine();

            switch(command) {
                case 1:
                    listAllVehicles(vehicles, counter);
                    break;
                case 2:
                    findVehiclesByMakeModel(vehicles, counter, scanner);
                    break;
                case 3:
                    findVehiclesByPrice(vehicles, counter, scanner);
                    break;
                case 4:
                    findVehiclesByColor(vehicles, counter, scanner);
                    break;
                case 5:
                   counter = addAVehicle(vehicles, counter, scanner);
                    break;
                case 6:
                    return;
                }
            }while(true);

    }

    public static void listAllVehicles(Vehicle[] vehicles, int counter)
    {
        for(int i = 0; i < counter; i++)
        {
            System.out.println(vehicles[i].getMakeModel());
        }
    }

    public static void findVehiclesByMakeModel(Vehicle[] vehicles, int counter, Scanner scanner)
    {
        String searchVehicle;
        System.out.print("Enter Vehicle Make and model: ");
        scanner.nextLine();
        searchVehicle = scanner.nextLine().trim();

        for(int i = 0; i < counter; i++)
        {
            if (vehicles[i].getMakeModel().equalsIgnoreCase(searchVehicle))
            {
                System.out.println(vehicles[i].getVehicleID() + "\n" + vehicles[i].getMakeModel()
                        + "\n " + vehicles[i].getColor() + "\n " + vehicles[i].getOdometerReading()
                        + "\n" + vehicles[i].getPrice());
            }
        }
    }

    public static void findVehiclesByPrice(Vehicle[] vehicles, int counter, Scanner scanner)
    {
        int searchVehiclePrice;
        System.out.print("Enter Vehicle Price: ");
        searchVehiclePrice = scanner.nextInt();
        scanner.nextLine(); // Buffer handling

        for(int i = 0; i < counter; i++)
        {
            if (vehicles[i].getPrice() == searchVehiclePrice)
            {
                System.out.println(vehicles[i].getVehicleID() + "\n" + vehicles[i].getMakeModel()
                        + "\n " + vehicles[i].getColor() + "\n " + vehicles[i].getOdometerReading()
                        + "\n" + vehicles[i].getPrice());
            }
        }

    }

    public static void findVehiclesByColor(Vehicle[] vehicles, int counter, Scanner scanner)
    {
        System.out.print("Enter Vehicle Color: ");
        String searchVehicleColor = scanner.nextLine();

        for(int i = 0; i < counter; i++)
        {
            if (vehicles[i].getColor().equalsIgnoreCase(searchVehicleColor))
            {
                System.out.println(vehicles[i].getVehicleID() + "\n" + vehicles[i].getMakeModel()
                        + "\n " + vehicles[i].getColor() + "\n " + vehicles[i].getOdometerReading()
                        + "\n" + vehicles[i].getPrice());
            }
        }
        scanner.nextLine();
    }

    public static int addAVehicle(Vehicle[] vehicles, int counter, Scanner scanner)
    {
        long vehicleID ;
        String makeModel;
        String color;
        int odometer;
        float price;

        System.out.println("Enter Vehicle info: ");
        System.out.print("Vehicle ID: ");
        vehicleID = scanner.nextLong();
        scanner.nextLine();
        System.out.print("Make/model: ");
        makeModel = scanner.nextLine();
        System.out.print("Color: ");
        color = scanner.nextLine();
        System.out.print("Odometer: ");
        odometer = scanner.nextInt();
        System.out.print("Price: ");
        price = scanner.nextFloat();


        vehicles[counter] = new Vehicle(vehicleID, makeModel, color, odometer, price);
        counter += 1;
        return counter;

    }
}
