package com.tencent.mm.plugin.address.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public final class o1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletAddAddressUI f70232d;

    public o1(WalletAddAddressUI walletAddAddressUI) {
        this.f70232d = walletAddAddressUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        this.f70232d.finish();
    }
}
