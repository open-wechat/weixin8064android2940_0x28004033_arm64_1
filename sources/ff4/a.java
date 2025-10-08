package ff4;

import android.os.Looper;
import androidx.lifecycle.j0;
import rd5.t0;

/* loaded from: classes6.dex */
public abstract class a {
    public static final void a(j0 j0Var, Object obj) {
        if (j0Var == null) {
            return;
        }
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            j0Var.setValue(obj);
            return;
        }
        ((t0) t0.f344539d).B(new b(j0Var, obj, null));
    }
}
