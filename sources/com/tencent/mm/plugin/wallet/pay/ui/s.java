package com.tencent.mm.plugin.wallet.pay.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class s implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletLoanRepaymentUI f168790d;

    public s(WalletLoanRepaymentUI walletLoanRepaymentUI) {
        this.f168790d = walletLoanRepaymentUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        WalletLoanRepaymentUI walletLoanRepaymentUI = this.f168790d;
        if (walletLoanRepaymentUI.isTransparent()) {
            walletLoanRepaymentUI.finish();
        }
    }
}
