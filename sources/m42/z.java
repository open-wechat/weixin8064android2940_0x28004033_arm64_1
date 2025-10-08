package m42;

import nt0.kc;

/* loaded from: classes9.dex */
public final class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f302448d;

    public z(c0 c0Var) {
        this.f302448d = c0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int iE = kc.e();
        c0 c0Var = this.f302448d;
        c0Var.f302249p = iE;
        h1.f302308a.b(c0Var.g(), c0Var.f302249p, c0Var.f302251r, c0Var.f302250q);
    }
}
