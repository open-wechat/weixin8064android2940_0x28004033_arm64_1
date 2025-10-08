package com.tencent.mm.plugin.wallet.bind.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class d0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletBindUI f168605d;

    public d0(WalletBindUI walletBindUI) {
        this.f168605d = walletBindUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f168605d.finish();
    }
}
