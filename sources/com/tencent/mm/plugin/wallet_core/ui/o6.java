package com.tencent.mm.plugin.wallet_core.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class o6 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletOrderInfoOldUI f170527d;

    public o6(WalletOrderInfoOldUI walletOrderInfoOldUI) {
        this.f170527d = walletOrderInfoOldUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f170527d.S6();
    }
}
