package com.tencent.mm.plugin.wallet_index.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class b0 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ WalletOpenFingerprintPayRedirectUI f171100d;

    public b0(WalletOpenFingerprintPayRedirectUI walletOpenFingerprintPayRedirectUI) {
        this.f171100d = walletOpenFingerprintPayRedirectUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        WalletOpenFingerprintPayRedirectUI walletOpenFingerprintPayRedirectUI = this.f171100d;
        walletOpenFingerprintPayRedirectUI.f171079f = true;
        walletOpenFingerprintPayRedirectUI.O6(4, false, "");
    }
}
