package fd5;

import gd5.h;
import java.security.spec.AlgorithmParameterSpec;

/* loaded from: classes8.dex */
public abstract class c {
    public c(String str, int i16) {
    }

    public static c b(String str, int i16) {
        if (dd5.a.l()) {
            return new b(str, i16);
        }
        h.b("Soter.KeyGenParameterSpecCompatBuilder", "soter: not support soter. return dummy", new Object[0]);
        return new a(str, i16);
    }

    public abstract AlgorithmParameterSpec a();

    public abstract c c(String... strArr);

    public abstract c d(String... strArr);

    public abstract c e(boolean z16);
}
