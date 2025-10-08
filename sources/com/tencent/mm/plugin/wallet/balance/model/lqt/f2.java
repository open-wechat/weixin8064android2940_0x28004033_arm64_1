package com.tencent.mm.plugin.wallet.balance.model.lqt;

/* loaded from: classes10.dex */
public class f2 implements f65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h2 f167608a;

    public f2(h2 h2Var) {
        this.f167608a = h2Var;
    }

    @Override // f65.e
    public String a() {
        return "Vending.UI";
    }

    @Override // a65.a
    public Object call(Object obj) {
        h65.e eVar = (h65.e) obj;
        c2 c2Var = this.f167608a.f167619a;
        int iIntValue = ((Integer) eVar.a(0)).intValue();
        String str = (String) eVar.a(1);
        String str2 = (String) eVar.a(2);
        int iIntValue2 = ((Integer) eVar.a(3)).intValue();
        String str3 = (String) eVar.a(4);
        c2Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtSaveFetchInteractor", "do lqtRedeemFund, redeemListId: %s, accountType: %s", str2, Integer.valueOf(iIntValue2));
        e65.b bVarB = e65.u.b();
        bVarB.b();
        new a0(iIntValue, str, str2, iIntValue2, str3).j().s(new a2(c2Var, bVarB));
        return null;
    }
}
