package pv4;

import java.io.Closeable;
import java.io.IOException;

/* loaded from: classes9.dex */
public abstract class f {
    public static void a(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }
}
