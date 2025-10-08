package com.tencent.mm.plugin.wallet.pwd.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class e implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBalancePrivacyUI f168974d;

    public e(WalletBalancePrivacyUI walletBalancePrivacyUI) {
        this.f168974d = walletBalancePrivacyUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f168974d.finish();
    }
}
