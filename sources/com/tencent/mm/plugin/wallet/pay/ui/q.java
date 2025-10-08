package com.tencent.mm.plugin.wallet.pay.ui;

import android.content.DialogInterface;
import com.tencent.mm.plugin.wallet_core.ui.n8;

/* loaded from: classes10.dex */
public class q implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ WalletLoanRepaymentUI f168784d;

    public q(WalletLoanRepaymentUI walletLoanRepaymentUI) {
        this.f168784d = walletLoanRepaymentUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        WalletLoanRepaymentUI walletLoanRepaymentUI = this.f168784d;
        n8 n8Var = walletLoanRepaymentUI.f168661o;
        if (n8Var != null) {
            n8Var.cancel();
            walletLoanRepaymentUI.setResult(0);
            walletLoanRepaymentUI.finish();
        }
    }
}
