package ra1;

import android.os.Looper;

/* loaded from: classes3.dex */
public class b1 implements c1 {
    @Override // ra1.c1
    public void a(Runnable runnable) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            ((rd5.t0) rd5.t0.f344539d).B(runnable);
        }
    }
}
