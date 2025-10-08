package m42;

import nt0.kc;

/* loaded from: classes9.dex */
public final class s1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v1 f302391d;

    public s1(v1 v1Var) {
        this.f302391d = v1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int iE = kc.e();
        v1 v1Var = this.f302391d;
        v1Var.f302411j = iE;
        h1.f302308a.b(v1Var.f302410i, v1Var.f302411j, v1Var.f302413l, v1Var.f302412k);
    }
}
