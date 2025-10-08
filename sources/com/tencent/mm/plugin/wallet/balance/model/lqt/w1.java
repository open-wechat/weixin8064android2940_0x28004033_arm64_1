package com.tencent.mm.plugin.wallet.balance.model.lqt;

/* loaded from: classes4.dex */
public class w1 implements f65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x1 f167719a;

    public w1(x1 x1Var) {
        this.f167719a = x1Var;
    }

    @Override // f65.e
    public String a() {
        return "Vending.UI";
    }

    @Override // a65.a
    public Object call(Object obj) {
        h65.c cVar = (h65.c) obj;
        v1 v1Var = this.f167719a.f167722a;
        int iIntValue = ((Integer) cVar.a(0)).intValue();
        int iIntValue2 = ((Integer) cVar.a(1)).intValue();
        String str = (String) cVar.a(2);
        v1Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtPlanHomeInteractor", "do oper plan", null);
        e65.b bVarB = e65.u.b();
        bVarB.b();
        new h(iIntValue, iIntValue2, str).j().s(new u1(v1Var, bVarB));
        return null;
    }
}
