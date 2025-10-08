package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public class v7 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f168395d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletLqtSaveFetchUI f168396e;

    public v7(WalletLqtSaveFetchUI walletLqtSaveFetchUI, String str) {
        this.f168396e = walletLqtSaveFetchUI;
        this.f168395d = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.wallet_core.ui.r1.Y(this.f168396e.getContext(), this.f168395d, false);
    }
}
