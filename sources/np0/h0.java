package np0;

/* loaded from: classes6.dex */
public final class h0 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j2 f313118d;

    public h0(j2 j2Var) {
        this.f313118d = j2Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        pq0.r rVarN;
        lq0.e eVar = (lq0.e) obj;
        j2 j2Var = this.f313118d;
        pq0.a0 a0VarT4 = j2Var.t4();
        if (a0VarT4 == null || (rVarN = a0VarT4.n()) == null) {
            return;
        }
        if (rVarN.f329849c == bg.m.Narration && ph5.z.E(new lq0.e[]{lq0.e.f299259h, lq0.e.f299260i}, eVar)) {
            j2.h4(j2Var, rVarN);
        }
    }
}
