package ai5;

import java.io.Closeable;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes6.dex */
public abstract class b {
    public static final void a(Closeable closeable, Throwable th6) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        if (closeable != null) {
            if (th6 == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th7) {
                oh5.a.a(th6, th7);
            }
        }
    }
}
