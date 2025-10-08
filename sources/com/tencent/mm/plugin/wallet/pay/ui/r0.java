package com.tencent.mm.plugin.wallet.pay.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class r0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletPayUI f168789d;

    public r0(WalletPayUI walletPayUI) {
        this.f168789d = walletPayUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        WalletPayUI walletPayUI = this.f168789d;
        walletPayUI.f168720x.putInt("key_pay_flag", 3);
        walletPayUI.i7(walletPayUI.f168720x);
    }
}
