package com.tencent.mm.plugin.wallet.pay.ui;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class r implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletLoanRepaymentUI f168788d;

    public r(WalletLoanRepaymentUI walletLoanRepaymentUI) {
        this.f168788d = walletLoanRepaymentUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.WalletLoanRepaymentUI", "to bind a new bankcard", null);
        this.f168788d.L6();
    }
}
