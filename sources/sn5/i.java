package sn5;

/* loaded from: classes14.dex */
public class i extends RuntimeException {
    public i(String str, Throwable th6) {
        super(str, th6 == null ? new NullPointerException() : th6);
    }

    public i(Throwable th6) {
        super(th6 != null ? th6.getMessage() : null, th6 == null ? new NullPointerException() : th6);
    }
}
