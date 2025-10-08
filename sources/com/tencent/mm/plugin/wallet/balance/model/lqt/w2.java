package com.tencent.mm.plugin.wallet.balance.model.lqt;

import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import wq4.mc;

/* loaded from: classes10.dex */
public class w2 implements f65.e {

    /* renamed from: a */
    public final /* synthetic */ a3 f167720a;

    public w2(a3 a3Var) {
        this.f167720a = a3Var;
    }

    @Override // f65.e
    public String a() {
        return "Vending.UI";
    }

    @Override // a65.a
    public Object call(Object obj) {
        h65.d dVar = (h65.d) obj;
        v2 v2Var = this.f167720a.f167590a;
        int iIntValue = ((Integer) dVar.a(0)).intValue();
        int iIntValue2 = ((Integer) dVar.a(1)).intValue();
        int iIntValue3 = ((Integer) dVar.a(2)).intValue();
        mc mcVar = (mc) dVar.a(3);
        v2Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtSaveFetchLogic", "fetchLqt, accountType: %s, %s", Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue3));
        v2Var.f167707f = iIntValue;
        WalletBaseUI walletBaseUI = v2Var.f167703b;
        String stringExtra = walletBaseUI.getIntent().getStringExtra("operate_id");
        v2Var.f167709h = iIntValue2;
        walletBaseUI.showLoading(true);
        e65.q qVar = (e65.q) ((e65.q) e65.u.i(Integer.valueOf(iIntValue), mcVar, Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue3), stringExtra)).u(v2Var.f167702a.f167623e).u(new r2(v2Var));
        qVar.p(new q2(v2Var));
        e65.u.a(qVar);
        return null;
    }
}
