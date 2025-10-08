package com.tencent.mm.plugin.wallet.pay.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.plugin.wallet_core.ui.n8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.z1;

/* loaded from: classes10.dex */
public class p extends z1 {

    /* renamed from: d */
    public final /* synthetic */ Bankcard f168781d;

    /* renamed from: e */
    public final /* synthetic */ WalletLoanRepaymentUI f168782e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(WalletLoanRepaymentUI walletLoanRepaymentUI, Bankcard bankcard) {
        super(false);
        this.f168782e = walletLoanRepaymentUI;
        this.f168781d = bankcard;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) throws ClassNotFoundException {
        String str = this.f168781d.field_bindSerial;
        int i16 = WalletLoanRepaymentUI.f168653x;
        WalletLoanRepaymentUI walletLoanRepaymentUI = this.f168782e;
        walletLoanRepaymentUI.getClass();
        m2.j("MicroMsg.WalletLoanRepaymentUI", "to change a bankcard " + str, null);
        Intent intent = new Intent(walletLoanRepaymentUI, (Class<?>) WalletChangeLoanRepayBankcardUI.class);
        intent.putExtra("bindSerial", str);
        walletLoanRepaymentUI.startActivityForResult(intent, 1);
        n8 n8Var = walletLoanRepaymentUI.f168661o;
        if (n8Var != null) {
            n8Var.dismiss();
        }
    }
}
