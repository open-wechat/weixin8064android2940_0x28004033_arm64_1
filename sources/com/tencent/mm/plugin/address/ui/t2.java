package com.tencent.mm.plugin.address.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class t2 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletSelectAddrUI f70256d;

    public t2(WalletSelectAddrUI walletSelectAddrUI) {
        this.f70256d = walletSelectAddrUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        WalletSelectAddrUI walletSelectAddrUI = this.f70256d;
        walletSelectAddrUI.L6(walletSelectAddrUI.f70123h.f332028d, 1);
    }
}
