package com.tencent.mm.plugin.wallet.balance.model.lqt;

/* loaded from: classes4.dex */
public class v0 implements f65.e {

    /* renamed from: a */
    public final /* synthetic */ z0 f167701a;

    public v0(z0 z0Var) {
        this.f167701a = z0Var;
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
        s0 s0Var = this.f167701a.f167728a;
        int iIntValue = ((Integer) bVar.a(0)).intValue();
        int iIntValue2 = ((Integer) bVar.a(1)).intValue();
        s0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtDetailInteractor", "lqtOnClickPurchase, accountType: %s", Integer.valueOf(iIntValue));
        e65.b bVarB = e65.u.b();
        bVarB.b();
        new j(iIntValue, iIntValue2).j().s(new p0(s0Var, iIntValue2, bVarB));
        return null;
    }
}
