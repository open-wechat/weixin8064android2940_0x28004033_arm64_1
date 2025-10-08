package com.tencent.mm.plugin.wallet.pay.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class u0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletPayUI f168796d;

    public u0(WalletPayUI walletPayUI) {
        this.f168796d = walletPayUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f168796d.finish();
    }
}
