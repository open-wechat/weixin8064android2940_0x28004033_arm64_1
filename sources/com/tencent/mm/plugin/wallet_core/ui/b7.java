package com.tencent.mm.plugin.wallet_core.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class b7 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletOrderInfoUI f170119d;

    public b7(WalletOrderInfoUI walletOrderInfoUI) {
        this.f170119d = walletOrderInfoUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f170119d.finish();
    }
}
