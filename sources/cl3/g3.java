package cl3;

import nt0.kc;
import wq4.b20;
import wq4.ml4;
import wq4.nh5;

/* loaded from: classes7.dex */
public final class g3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b20 f24825d;

    public g3(b20 b20Var) {
        this.f24825d = b20Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ml4 ml4Var = new ml4();
        ml4Var.f405007e = kc.c();
        ml4Var.f405006d = 0L;
        r53.g4 g4Var = (r53.g4) r53.f4.f342388a.get(5);
        if (g4Var != null) {
            b20 b20Var = this.f24825d;
            nh5 nh5Var = b20Var.f395257e;
            g4Var.a(null, b20Var, 0, nh5Var != null ? nh5Var.f405660f.f181696a : null, false, ml4Var, null);
        }
        ((rd5.t0) rd5.t0.f344539d).B(f3.f24813d);
    }
}
