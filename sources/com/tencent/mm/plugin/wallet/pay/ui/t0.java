package com.tencent.mm.plugin.wallet.pay.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class t0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ int f168793d;

    /* renamed from: e */
    public final /* synthetic */ WalletPayUI f168794e;

    public t0(WalletPayUI walletPayUI, int i16) {
        this.f168794e = walletPayUI;
        this.f168793d = i16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        WalletPayUI walletPayUI = this.f168794e;
        if (walletPayUI.getProcess() != null) {
            com.tencent.mm.wallet_core.a.c(walletPayUI.getContext(), walletPayUI.getInput(), this.f168793d);
        }
        if (walletPayUI.isTransparent()) {
            walletPayUI.finish();
        }
    }
}
