package com.tencent.mm.plugin.wallet.pay.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class v0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletPayUI f168798d;

    public v0(WalletPayUI walletPayUI) {
        this.f168798d = walletPayUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f168798d.finish();
    }
}
