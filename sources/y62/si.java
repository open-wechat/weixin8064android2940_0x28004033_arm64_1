package y62;

/* loaded from: classes3.dex */
public final class si implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ti f431711d;

    public si(ti tiVar) {
        this.f431711d = tiVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ti tiVar = this.f431711d;
        if (tiVar.F == null) {
            tiVar.F = new com.tencent.mm.ui.tools.z3(tiVar.A3());
            ti tiVar2 = this.f431711d;
            com.tencent.mm.ui.tools.z3 z3Var = tiVar2.F;
            if (z3Var != null) {
                z3Var.f197543b = new ri(tiVar2);
            }
        }
        com.tencent.mm.ui.tools.z3 z3Var2 = this.f431711d.F;
        if (z3Var2 != null) {
            z3Var2.e();
        }
    }
}
