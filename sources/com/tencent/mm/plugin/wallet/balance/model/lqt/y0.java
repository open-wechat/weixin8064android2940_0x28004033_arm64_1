package com.tencent.mm.plugin.wallet.balance.model.lqt;

/* loaded from: classes4.dex */
public class y0 implements f65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z0 f167725a;

    public y0(z0 z0Var) {
        this.f167725a = z0Var;
    }

    @Override // f65.e
    public String a() {
        return "Vending.UI";
    }

    @Override // a65.a
    public Object call(Object obj) {
        h65.b bVar = (h65.b) obj;
        s0 s0Var = this.f167725a.f167728a;
        int iIntValue = ((Integer) bVar.a(0)).intValue();
        int iIntValue2 = ((Integer) bVar.a(1)).intValue();
        s0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtDetailInteractor", "lqtOnClickRedeem, accountType: %s", Integer.valueOf(iIntValue));
        e65.b bVarB = e65.u.b();
        bVarB.b();
        new k(iIntValue, iIntValue2).j().s(new o0(s0Var, bVarB));
        return null;
    }
}
