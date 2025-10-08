package iv4;

import com.tencent.mm.sdk.platformtools.x3;
import rd5.t0;

/* loaded from: classes.dex */
public abstract class a {
    public static boolean a(Runnable runnable) {
        if (runnable == null) {
            return false;
        }
        ((t0) t0.f344539d).g(runnable);
        return true;
    }

    public static boolean b(boolean z16, Runnable runnable) {
        if (runnable == null) {
            return false;
        }
        if (!z16) {
            return a(runnable);
        }
        x3.h(runnable);
        return true;
    }
}
