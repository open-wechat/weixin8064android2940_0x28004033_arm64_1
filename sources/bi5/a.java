package bi5;

/* loaded from: classes6.dex */
public abstract class a {
    public static final void a(AutoCloseable autoCloseable, Throwable th6) throws Exception {
        if (autoCloseable != null) {
            if (th6 == null) {
                autoCloseable.close();
                return;
            }
            try {
                autoCloseable.close();
            } catch (Throwable th7) {
                oh5.a.a(th6, th7);
            }
        }
    }
}
