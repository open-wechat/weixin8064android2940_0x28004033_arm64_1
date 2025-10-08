package com.tencent.mm.plugin.wallet_core.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class g6 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletOrderInfoNewUI f170256d;

    public g6(WalletOrderInfoNewUI walletOrderInfoNewUI) {
        this.f170256d = walletOrderInfoNewUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f170256d.finish();
    }
}
