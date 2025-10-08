package com.tencent.mm.plugin.wallet.bind.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class e0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletBindUI f168607d;

    public e0(WalletBindUI walletBindUI) {
        this.f168607d = walletBindUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        WalletBindUI walletBindUI = this.f168607d;
        walletBindUI.setResult(0);
        int i17 = WalletBindUI.f168554u;
        walletBindUI.P6(0);
        walletBindUI.finish();
    }
}
