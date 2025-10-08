package va3;

import f74.d3;
import f74.k8;

/* loaded from: classes9.dex */
public final class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f380697d;

    public z(g0 g0Var) {
        this.f380697d = g0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g0 g0Var = this.f380697d;
        d3 d3Var = g0Var.f380630m;
        if (d3Var != null) {
            ((k8) g0Var.n()).sa().a0(d3Var);
        }
        g0Var.h();
        g0Var.f();
    }
}
