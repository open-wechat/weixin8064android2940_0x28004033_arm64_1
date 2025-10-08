package com.tencent.mm.plugin.wallet.balance.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class e implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletBalanceFetchResultUI f167853d;

    public e(WalletBalanceFetchResultUI walletBalanceFetchResultUI) {
        this.f167853d = walletBalanceFetchResultUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        WalletBalanceFetchResultUI walletBalanceFetchResultUI = this.f167853d;
        walletBalanceFetchResultUI.getProcess().o(walletBalanceFetchResultUI, 0, walletBalanceFetchResultUI.getInput());
    }
}
