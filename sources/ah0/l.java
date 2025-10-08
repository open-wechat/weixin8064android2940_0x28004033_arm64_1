package ah0;

import androidx.lifecycle.g0;
import androidx.lifecycle.k0;

/* loaded from: classes9.dex */
public final class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f3274d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k0 f3275e;

    public l(g0 g0Var, k0 k0Var) {
        this.f3274d = g0Var;
        this.f3275e = k0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object value = this.f3274d.getValue();
        if (value != null) {
            this.f3275e.onChanged(value);
        }
    }
}
