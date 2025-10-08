package com.tencent.mm.plugin.wallet.balance.model.lqt;

/* loaded from: classes4.dex */
public class w0 implements f65.e {

    /* renamed from: a */
    public final /* synthetic */ z0 f167718a;

    public w0(z0 z0Var) {
        this.f167718a = z0Var;
    }

    @Override // f65.e
    public String a() {
        return "Vending.UI";
    }

    @Override // a65.a
    public Object call(Object obj) {
        h65.c cVar = (h65.c) obj;
        s0 s0Var = this.f167718a.f167728a;
        int iIntValue = ((Integer) cVar.a(0)).intValue();
        int iIntValue2 = ((Integer) cVar.a(1)).intValue();
        long jLongValue = ((Long) cVar.a(2)).longValue();
        s0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtDetailInteractor", "lqtOnClickPurchase, accountType: %s", Integer.valueOf(iIntValue));
        e65.b bVarB = e65.u.b();
        bVarB.b();
        new j(iIntValue, iIntValue2, jLongValue).j().s(new q0(s0Var, iIntValue2, bVarB));
        return null;
    }
}
