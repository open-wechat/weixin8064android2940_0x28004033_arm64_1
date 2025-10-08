package m42;

import nt0.kc;

/* loaded from: classes9.dex */
public final class c1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ g1 f302252d;

    public c1(g1 g1Var) {
        this.f302252d = g1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int iE = kc.e();
        g1 g1Var = this.f302252d;
        a2.a(g1Var.o(), iE, false, 2, null);
        g1Var.d().a(new a(k.f302345w, iE));
    }
}
