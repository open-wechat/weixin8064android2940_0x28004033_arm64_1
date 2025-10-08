package com.tencent.mm.plugin.wallet.pay.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class n0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletPayUI f168774d;

    public n0(WalletPayUI walletPayUI) {
        this.f168774d = walletPayUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        WalletPayUI walletPayUI = this.f168774d;
        if (walletPayUI.isTransparent()) {
            walletPayUI.finish();
        }
    }
}
