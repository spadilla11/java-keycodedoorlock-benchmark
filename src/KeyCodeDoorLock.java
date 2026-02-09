import java.util.Objects;

public class KeyCodeDoorLock  {

    private String code;
    private int attempts;
    private boolean unlocked;
    private boolean hard_locking;

    public KeyCodeDoorLock() {
        this.code = "0000";
        this.attempts = 0;
        this.unlocked = false;
        this.hard_locking= false;
    }

    public boolean enter_code(String user_code) {
        if (Objects.equals(user_code, code) && hard_locking == false) {
            unlocked = true;
            attempts = 0;
        } else  {
            unlocked= false;
            attempts ++;
        }
        return unlocked;
    }

    public boolean is_locked(){
        if (unlocked == true){
            unlocked = true;
            return false;
        } else{
            unlocked = false;
            return true;
        }
    }

    public boolean is_hard_locked(){
        if (attempts < 3){
            hard_locking = false;
            return false;
        } else  {
            hard_locking = true;
            return true;
        }
    }

    public boolean reset(String user_code){
        if (unlocked == true){
            code = user_code;
            unlocked = true;
            return true;
        } else {
            unlocked = false;
            return false;
        }
    }

    public boolean lock() {
        unlocked = false;
        return false;
    }
}

//# JavaBenchmark
//Your job is to create a `KeyCodeDoorLock` class that represents a digital door
//        lock that can be controlled using a key code. The lock supports features such as
//unlocking with a correct code, hard-locking after 3 failed attempts, resetting the code,
//and manual locking. You have been provided with test cases to check your functions.
//Download the KeyCodeDoorLockTest.java Download KeyCodeDoorLockTest.javaOpen this document with ReadSpeaker docReader file and add it to your source file to be able
//to run it.
//### You should have the following functions:
//
//        - enter_code(): Unlock the door by entering the correct code.
//        - is_locked(): Verify if the door is currently locked or unlocked.
//- is_hard_locked(): Determine if the lock is hard-locked after 3 failed attempts.
//        - reset(): Change the lock code if the lock is not currently locked.
//        - lock(): Manually lock the door.