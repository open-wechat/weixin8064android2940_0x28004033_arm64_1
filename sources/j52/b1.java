package j52;

/* loaded from: classes.dex */
public final class b1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v1 f276914d;

    public b1(v1 v1Var) {
        this.f276914d = v1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v1 v1Var = this.f276914d;
        if (v1Var.M == null) {
            v1Var.M = new com.tencent.mm.ui.tools.z3(v1Var.getActivity());
            v1 v1Var2 = this.f276914d;
            com.tencent.mm.ui.tools.z3 z3Var = v1Var2.M;
            if (z3Var != null) {
                z3Var.f197543b = new a1(v1Var2);
            }
        }
        com.tencent.mm.ui.tools.z3 z3Var2 = this.f276914d.M;
        if (z3Var2 != null) {
            z3Var2.e();
        }
    }
}
