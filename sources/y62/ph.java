package y62;

/* loaded from: classes3.dex */
public final class ph implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ th f431483d;

    public ph(th thVar) {
        this.f431483d = thVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        th thVar = this.f431483d;
        if (thVar.E == null) {
            thVar.E = new com.tencent.mm.ui.tools.z3(thVar.A3());
            th thVar2 = this.f431483d;
            com.tencent.mm.ui.tools.z3 z3Var = thVar2.E;
            if (z3Var != null) {
                z3Var.f197543b = new oh(thVar2);
            }
        }
        com.tencent.mm.ui.tools.z3 z3Var2 = this.f431483d.E;
        if (z3Var2 != null) {
            z3Var2.e();
        }
    }
}
