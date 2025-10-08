package com.tencent.mm.plugin.wallet.pay.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class p0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletPayUI f168783d;

    public p0(WalletPayUI walletPayUI) {
        this.f168783d = walletPayUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        WalletPayUI walletPayUI = this.f168783d;
        if (walletPayUI.isTransparent()) {
            walletPayUI.finish();
        }
    }
}
