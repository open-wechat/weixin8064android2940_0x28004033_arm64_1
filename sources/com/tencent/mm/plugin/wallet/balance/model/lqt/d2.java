package com.tencent.mm.plugin.wallet.balance.model.lqt;

import wq4.mc;

/* loaded from: classes10.dex */
public class d2 implements f65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h2 f167600a;

    public d2(h2 h2Var) {
        this.f167600a = h2Var;
    }

    @Override // f65.e
    public String a() {
        return "Vending.UI";
    }

    @Override // a65.a
    public Object call(Object obj) {
        h65.e eVar = (h65.e) obj;
        c2 c2Var = this.f167600a.f167619a;
        int iIntValue = ((Integer) eVar.a(0)).intValue();
        mc mcVar = (mc) eVar.a(1);
        int iIntValue2 = ((Integer) eVar.a(2)).intValue();
        int iIntValue3 = ((Integer) eVar.a(3)).intValue();
        String str = (String) eVar.a(4);
        c2Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtSaveFetchInteractor", "do lqtPreRedeemFund, accountType: %s", Integer.valueOf(iIntValue2));
        e65.b bVarB = e65.u.b();
        bVarB.b();
        new w(iIntValue, mcVar, iIntValue2, iIntValue3, str).j().s(new b2(c2Var, bVarB));
        return null;
    }
}
