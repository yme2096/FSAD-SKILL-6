package klu.skill6.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import klu.skill6.model.Book;

@RestController
public class LibraryController {

    List<Book> books = new ArrayList<>();

    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to Library System";
    }

    @GetMapping("/count")
    public int countBooks() {
        return 100;
    }

    @GetMapping("/price")
    public double price() {
        return 499.99;
    }

    @GetMapping("/books")
    public List<String> getBooks() {

        List<String> list = new ArrayList<>();
        list.add("Java");
        list.add("Python");
        list.add("Spring Boot");

        return list;
    }

    @GetMapping("/books/{id}")
    public String getBookById(@PathVariable int id) {
        return "Book id is " + id;
    }

    @GetMapping("/search")
    public String searchBook(@RequestParam String title) {
        return "Searching book : " + title;
    }

    @GetMapping("/author/{name}")
    public String authorName(@PathVariable String name) {
        return "Author name is " + name;
    }

    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book) {

        books.add(book);

        return "Book Added Successfully";
    }

    @GetMapping("/viewbooks")
    public List<Book> viewBooks() {

        return books;
    }
}