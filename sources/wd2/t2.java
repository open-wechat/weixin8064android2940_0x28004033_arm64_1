package wd2;

/* loaded from: classes.dex */
public final class t2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x3 f391086d;

    public t2(x3 x3Var) {
        this.f391086d = x3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x3 x3Var = this.f391086d;
        if (x3Var.M1 == null) {
            x3Var.M1 = new com.tencent.mm.ui.tools.z3(x3Var.getActivity());
            x3 x3Var2 = this.f391086d;
            com.tencent.mm.ui.tools.z3 z3Var = x3Var2.M1;
            if (z3Var != null) {
                z3Var.f197543b = new s2(x3Var2);
            }
        }
        com.tencent.mm.ui.tools.z3 z3Var2 = this.f391086d.M1;
        if (z3Var2 != null) {
            z3Var2.e();
        }
    }
}
