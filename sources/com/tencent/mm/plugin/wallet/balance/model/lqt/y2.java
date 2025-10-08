package com.tencent.mm.plugin.wallet.balance.model.lqt;

import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;

/* loaded from: classes10.dex */
public class y2 implements f65.e {

    /* renamed from: a */
    public final /* synthetic */ a3 f167727a;

    public y2(a3 a3Var) {
        this.f167727a = a3Var;
    }

    @Override // f65.e
    public String a() {
        return "Vending.UI";
    }

    @Override // a65.a
    public Object call(Object obj) {
        h65.c cVar = (h65.c) obj;
        v2 v2Var = this.f167727a.f167590a;
        int iIntValue = ((Integer) cVar.a(0)).intValue();
        int iIntValue2 = ((Integer) cVar.a(1)).intValue();
        Bankcard bankcard = (Bankcard) cVar.a(2);
        v2Var.getClass();
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(iIntValue2);
        objArr[1] = bankcard != null ? bankcard.field_bindSerial : "";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtSaveFetchLogic", "saveLqt, accountType: %s, bankcard: %s", objArr);
        WalletBaseUI walletBaseUI = v2Var.f167703b;
        String stringExtra = walletBaseUI.getIntent().getStringExtra("lqt_save_fund_code");
        String stringExtra2 = walletBaseUI.getIntent().getStringExtra("lqt_fund_spid");
        String stringExtra3 = walletBaseUI.getIntent().getStringExtra("operate_id");
        v2Var.f167706e = iIntValue;
        v2Var.f167709h = iIntValue2;
        String str = bankcard.field_bankcardType;
        String str2 = bankcard.field_bindSerial;
        walletBaseUI.showLoading(true);
        Integer numValueOf = Integer.valueOf(iIntValue);
        Integer numValueOf2 = Integer.valueOf(iIntValue2);
        Integer numValueOf3 = Integer.valueOf(v2Var.f167712k);
        e65.q qVar = new e65.q();
        qVar.y(stringExtra, stringExtra2, numValueOf, numValueOf2, stringExtra3, numValueOf3, str, str2);
        qVar.u(v2Var.f167702a.f167620b);
        qVar.u(new o2(v2Var));
        qVar.u(new n2(v2Var, bankcard));
        qVar.p(new m2(v2Var));
        e65.u.a(qVar);
        return null;
    }
}
