
package home;

import java.util.ArrayList;

public class Main { 
  public static void main(String[] args) { 
    ArrayList<String> cars = new ArrayList<String>();
    cars.add("Volvo");
    cars.add("BMW");
    cars.add("Ford");
    cars.add("Mazda");
    
     cars.add(0, "Mercidies");
     cars.set(1, "Opel");
     
     cars.remove(0);
     
     for (int i = 0; i < cars.size(); i++) {
      System.out.println(cars.get(i));
    }
     
     
     for (String i : cars) {
      System.out.println(i);
    }
     
     System.out.println(cars);
    
      System.out.println(cars.get(0));
    
  } 
}
