package com.tencent.mm.plugin.wallet.balance.model.lqt;

/* loaded from: classes10.dex */
public class e2 implements f65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h2 f167602a;

    public e2(h2 h2Var) {
        this.f167602a = h2Var;
    }

    @Override // f65.e
    public String a() {
        return "Vending.UI";
    }

    @Override // a65.a
    public Object call(Object obj) {
        h65.g gVar = (h65.g) obj;
        c2 c2Var = this.f167602a.f167619a;
        String str = (String) gVar.a(0);
        String str2 = (String) gVar.a(1);
        int iIntValue = ((Integer) gVar.a(2)).intValue();
        int iIntValue2 = ((Integer) gVar.a(3)).intValue();
        String str3 = (String) gVar.a(4);
        int iIntValue3 = ((Integer) gVar.a(5)).intValue();
        int iIntValue4 = ((Integer) gVar.a(6)).intValue();
        c2Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtSaveFetchInteractor", "do lqtQueryPurchaseResult, tradeNo: %s, transactionId: %s, accountType: %s", str, str2, Integer.valueOf(iIntValue2));
        e65.b bVarB = e65.u.b();
        bVarB.b();
        new y(str, str2, iIntValue, iIntValue2, str3, iIntValue3, iIntValue4).j().s(new z1(c2Var, bVarB));
        return null;
    }
}
