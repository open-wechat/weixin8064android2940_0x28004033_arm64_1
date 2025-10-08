package com.tencent.mm.plugin.wallet.balance.ui;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public class a2 implements DialogInterface.OnClickListener {
    public a2(WalletBalanceSaveUI walletBalanceSaveUI) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(17084, 7);
        dialogInterface.dismiss();
    }
}
