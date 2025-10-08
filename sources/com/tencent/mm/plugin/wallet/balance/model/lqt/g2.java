package com.tencent.mm.plugin.wallet.balance.model.lqt;

/* loaded from: classes10.dex */
public class g2 implements f65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h2 f167615a;

    public g2(h2 h2Var) {
        this.f167615a = h2Var;
    }

    @Override // f65.e
    public String a() {
        return "Vending.UI";
    }

    @Override // a65.a
    public Object call(Object obj) {
        h65.h hVar = (h65.h) obj;
        c2 c2Var = this.f167615a.f167619a;
        String str = (String) hVar.a(0);
        String str2 = (String) hVar.a(1);
        int iIntValue = ((Integer) hVar.a(2)).intValue();
        int iIntValue2 = ((Integer) hVar.a(3)).intValue();
        String str3 = (String) hVar.a(4);
        int iIntValue3 = ((Integer) hVar.a(5)).intValue();
        String str4 = (String) hVar.a(6);
        String str5 = (String) hVar.a(7);
        c2Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtSaveFetchInteractor", "do lqtSave, fundCode: %s, accountType: %s, spid: %s, purchaseScene: %s", str, Integer.valueOf(iIntValue2), str2, Integer.valueOf(iIntValue3));
        e65.b bVarB = e65.u.b();
        bVarB.b();
        new x(str, str2, iIntValue, iIntValue2, str3, iIntValue3, str4, str5).j().s(new y1(c2Var, bVarB));
        return null;
    }
}
