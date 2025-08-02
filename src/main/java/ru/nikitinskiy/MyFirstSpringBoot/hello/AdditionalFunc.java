package ru.nikitinskiy.MyFirstSpringBoot.hello;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.rmi.server.UID;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.UUID;

@RestController
public class AdditionalFunc {

    private boolean isFirstCallArray = true;
    private boolean isFirstCallMap = true;

    ArrayList<String> stringArrayList = null;
    HashMap<Integer, String> stringHashMap = null;

    int id = 0;

    @GetMapping("/update-array")
    public void updateArrayList(@RequestParam String s){

        if(isFirstCallArray){
            stringArrayList = new ArrayList<>();
            isFirstCallArray = false;
        }

        stringArrayList.add(s);

        System.out.println("Добавлен элемент: " + s);
    }

    @GetMapping("/show-array")
    public ArrayList<String> showArrayList(){

        if (stringArrayList == null){
            System.out.println("Список пуст.");
            return null;
        }
        else{
            System.out.println(stringArrayList);
            return stringArrayList;
        }
    }

    @GetMapping("/update-map")
    public void updateHashMap(String s){

        if(isFirstCallMap){
            stringHashMap = new HashMap<>();
            isFirstCallMap = false;
        }

        stringHashMap.put(id, s);
        id++;

        System.out.println("Добавлен элемент: " + s);
    }

    @GetMapping("/show-map")
    public HashMap<Integer, String> showHashMap(){

        if (stringHashMap == null){
            System.out.println("Хэш-мапа пуста.");
            return null;
        }
        else{
            System.out.println(stringHashMap);
            return stringHashMap;
        }
    }

    @GetMapping("/show-all-length")
    public String showAllLength(){

        if (stringHashMap == null && stringArrayList == null){
            return "Количество элементов в ArrayList и HashMap = 0";
        }
        else if (stringHashMap == null || stringArrayList == null){
            if(stringHashMap == null){
                int length = stringArrayList.size();
                return "Количество элементов в ArrayList и HashMap = " + Integer.toString(length);
            }
            int length = stringHashMap.size();
            return "Количество элементов в ArrayList и HashMap = " + Integer.toString(length);
        }
        else {
            int length = stringArrayList.size() + stringHashMap.size();
            return "Количество элементов в ArrayList и HashMap = " + Integer.toString(length);
        }
    }
}
