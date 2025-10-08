package com.tencent.mm.plugin.wallet.balance.model.lqt;

/* loaded from: classes10.dex */
public class r1 implements f65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t1 f167686a;

    public r1(t1 t1Var) {
        this.f167686a = t1Var;
    }

    @Override // f65.e
    public String a() {
        return "Vending.UI";
    }

    @Override // a65.a
    public Object call(Object obj) {
        h65.g gVar = (h65.g) obj;
        p1 p1Var = this.f167686a.f167691a;
        int iIntValue = ((Integer) gVar.a(0)).intValue();
        String str = (String) gVar.a(1);
        String str2 = (String) gVar.a(2);
        String str3 = (String) gVar.a(3);
        int iIntValue2 = ((Integer) gVar.a(4)).intValue();
        int iIntValue3 = ((Integer) gVar.a(5)).intValue();
        String str4 = (String) gVar.a(6);
        p1Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtPlanAddInteractor", "do add plan", null);
        e65.b bVarB = e65.u.b();
        bVarB.b();
        new i(iIntValue, str, str2, str3, iIntValue2, iIntValue3, str4).j().s(new n1(p1Var, bVarB));
        return null;
    }
}
