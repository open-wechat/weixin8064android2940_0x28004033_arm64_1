package com.tencent.mm.plugin.wallet.balance.ui;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public class r implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBalanceFetchUI f168480d;

    public r(WalletBalanceFetchUI walletBalanceFetchUI) {
        this.f168480d = walletBalanceFetchUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16398, this.f168480d.M, 4, "", "");
    }
}
