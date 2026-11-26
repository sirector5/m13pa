// DocumentRepository.java
// S. Rector
// 11/26/26
// manage documents for printer simulation

package edu.fscj.cop3330c.printsim;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class DocumentRepository {
    private List<String> documentList;
    private int documentIndex;
    private final Lock lock;

    public DocumentRepository() {
        this.documentList = new ArrayList<>();
        this.documentIndex = 0;
        lock = new ReentrantLock();
        initializeDocuments();
    }

    // Initialize the document list
    private void initializeDocuments() {
        //added try/catch block with lock 11/26
        try {
            lock.lock();
            for (int i = 1; i <= 50; i++) {
                documentList.add("Document_" +
                        String.format("%03d", i) + ".docx");
            }
        }finally{
            lock.unlock();
        }
    }

    // Get the next document
    public String getNextDocument() {
        String nextDocument = null;
        //added try/catch block with lock 11/26
        try {
            lock.lock();
            nextDocument = documentList.get(documentIndex++);
        } finally {
            lock.unlock();
            return nextDocument;
        }
    }

    // Check if there are more documents
    public boolean hasMoreDocuments() {
        //added try/catch block with lock 11/26
        try {
            lock.lock();
            return documentIndex < documentList.size();
        }finally{
            lock.unlock();
        }
    }
}
