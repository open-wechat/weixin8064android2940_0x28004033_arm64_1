package com.tencent.mm.plugin.wallet.pay.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class g0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletPayUI f168749d;

    public g0(WalletPayUI walletPayUI) {
        this.f168749d = walletPayUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f168749d.finish();
    }
}
