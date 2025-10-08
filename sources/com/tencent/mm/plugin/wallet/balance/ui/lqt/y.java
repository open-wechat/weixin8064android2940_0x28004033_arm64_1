package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.content.DialogInterface;

/* loaded from: classes8.dex */
public class y implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletLqtBalanceAutoTransferUI f168427d;

    public y(WalletLqtBalanceAutoTransferUI walletLqtBalanceAutoTransferUI) {
        this.f168427d = walletLqtBalanceAutoTransferUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtBalanceAutoTransferUI", "cancel close", null);
        this.f168427d.f167904e.setCheck(true);
    }
}
