package com.tencent.mm.plugin.wallet.bind.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class c0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletBindUI f168604d;

    public c0(WalletBindUI walletBindUI) {
        this.f168604d = walletBindUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f168604d.finish();
    }
}
