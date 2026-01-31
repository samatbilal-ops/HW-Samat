package edu.narxoz.galactic;

import edu.narxoz.galactic.bodies.Planet;
import edu.narxoz.galactic.bodies.SpaceStation;
import edu.narxoz.galactic.cargo.Cargo;
import edu.narxoz.galactic.dispatcher.Dispatcher;
import edu.narxoz.galactic.dispatcher.Result;
import edu.narxoz.galactic.drones.Drone;
import edu.narxoz.galactic.drones.HeavyDrone;
import edu.narxoz.galactic.drones.LightDrone;
import edu.narxoz.galactic.task.DeliveryTask;

public class Main {

    public static void main(String[] args) {

        Planet earth = new Planet("Earth", 0, 0, "Oxygen");
        SpaceStation station = new SpaceStation("ISS", 100, 0, 5);

        Cargo cargo = new Cargo(50, "Supplies");

        Drone light = new LightDrone("LD-1", 20);
        Drone heavy = new HeavyDrone("HD-1", 100);

        DeliveryTask task = new DeliveryTask(earth, station, cargo);
        Dispatcher dispatcher = new Dispatcher();

        Result r1 = dispatcher.assignTask(task, light);
        System.out.println("Light drone assign: " + r1);

        Result r2 = dispatcher.assignTask(task, heavy);
        System.out.println("Heavy drone assign: " + r2);

        System.out.println("Estimated time: " + task.estimateTime() + " minutes");

        Result r3 = dispatcher.completeTask(task);
        System.out.println("Completion: " + r3);

        System.out.println("Final task state: " + task.getState());
        System.out.println("Final drone status: " + heavy.getStatus());
    }
}
