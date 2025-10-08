package com.tencent.mm.plugin.wallet.balance.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class f1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletBalanceResultUI f167860d;

    public f1(WalletBalanceResultUI walletBalanceResultUI) {
        this.f167860d = walletBalanceResultUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        int i17 = WalletBalanceResultUI.f167798i;
        this.f167860d.M6();
    }
}
