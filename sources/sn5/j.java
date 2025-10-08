package sn5;

/* loaded from: classes14.dex */
public class j extends RuntimeException {
    public j(String str, Throwable th6) {
        super(str, th6 == null ? new NullPointerException() : th6);
    }

    public j(Throwable th6) {
        super(th6 != null ? th6.getMessage() : null, th6 == null ? new NullPointerException() : th6);
    }
}
