package com.tencent.mm.plugin.wallet.balance.model.lqt;

/* loaded from: classes10.dex */
public class s1 implements f65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t1 f167688a;

    public s1(t1 t1Var) {
        this.f167688a = t1Var;
    }

    @Override // f65.e
    public String a() {
        return "Vending.UI";
    }

    @Override // a65.a
    public Object call(Object obj) {
        h65.c cVar = (h65.c) obj;
        p1 p1Var = this.f167688a.f167691a;
        int iIntValue = ((Integer) cVar.a(0)).intValue();
        int iIntValue2 = ((Integer) cVar.a(1)).intValue();
        int iIntValue3 = ((Integer) cVar.a(2)).intValue();
        p1Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtPlanAddInteractor", "doPlanOrderList", null);
        e65.b bVarB = e65.u.b();
        bVarB.b();
        new u(iIntValue, iIntValue2, iIntValue3).j().s(new o1(p1Var, bVarB));
        return null;
    }
}
