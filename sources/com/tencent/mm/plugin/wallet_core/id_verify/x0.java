package com.tencent.mm.plugin.wallet_core.id_verify;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class x0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletRealNameProcessProxyUI f169505d;

    public x0(WalletRealNameProcessProxyUI walletRealNameProcessProxyUI) {
        this.f169505d = walletRealNameProcessProxyUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        WalletRealNameProcessProxyUI walletRealNameProcessProxyUI = this.f169505d;
        walletRealNameProcessProxyUI.setResult(1);
        walletRealNameProcessProxyUI.finish();
    }
}
