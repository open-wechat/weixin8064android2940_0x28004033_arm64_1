package com.tencent.mm.plugin.wallet_core.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class f6 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletOrderInfoNewUI f170240d;

    public f6(WalletOrderInfoNewUI walletOrderInfoNewUI) {
        this.f170240d = walletOrderInfoNewUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f170240d.V6();
    }
}
