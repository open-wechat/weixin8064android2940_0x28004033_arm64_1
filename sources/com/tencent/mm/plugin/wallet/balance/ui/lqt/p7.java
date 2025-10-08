package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class p7 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletLqtSaveFetchUI f168310d;

    public p7(WalletLqtSaveFetchUI walletLqtSaveFetchUI) {
        this.f168310d = walletLqtSaveFetchUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f168310d.finish();
    }
}
