package com.tencent.mm.plugin.wallet.balance.model.lqt;

/* loaded from: classes10.dex */
public class x2 implements f65.e {

    /* renamed from: a */
    public final /* synthetic */ a3 f167724a;

    public x2(a3 a3Var) {
        this.f167724a = a3Var;
    }

    @Override // f65.e
    public String a() {
        return "Vending.UI";
    }

    public e65.d b(int i16, int i17) {
        return ((e65.q) e65.u.f(Integer.valueOf(i16), Integer.valueOf(i17))).u(this);
    }

    @Override // a65.a
    public Object call(Object obj) {
        h65.b bVar = (h65.b) obj;
        v2 v2Var = this.f167724a.f167590a;
        int iIntValue = ((Integer) bVar.a(0)).intValue();
        int iIntValue2 = ((Integer) bVar.a(1)).intValue();
        v2Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtSaveFetchLogic", "reportLqtSaveShowingAndClickState, clickState: %s, showingState: %s", Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
        e65.b bVarB = e65.u.b();
        v2Var.f167713l = bVarB;
        bVarB.b();
        new e0(iIntValue, iIntValue2).j().s(new l2(v2Var));
        return null;
    }
}
