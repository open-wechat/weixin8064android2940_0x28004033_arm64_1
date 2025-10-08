package com.tencent.mm.plugin.wallet_index.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class c0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletOpenFingerprintPayRedirectUI f171114d;

    public c0(WalletOpenFingerprintPayRedirectUI walletOpenFingerprintPayRedirectUI) {
        this.f171114d = walletOpenFingerprintPayRedirectUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f171114d.finish();
    }
}
