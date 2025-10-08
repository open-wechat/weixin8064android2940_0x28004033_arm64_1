package ah0;

import androidx.lifecycle.g0;
import androidx.lifecycle.k0;

/* loaded from: classes9.dex */
public final class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f3278d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.y f3279e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k0 f3280f;

    public n(g0 g0Var, androidx.lifecycle.y yVar, k0 k0Var) {
        this.f3278d = g0Var;
        this.f3279e = yVar;
        this.f3280f = k0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object value = this.f3278d.getValue();
        if (value == null || !this.f3279e.getLifecycle().b().a(androidx.lifecycle.n.STARTED)) {
            return;
        }
        this.f3280f.onChanged(value);
    }
}
