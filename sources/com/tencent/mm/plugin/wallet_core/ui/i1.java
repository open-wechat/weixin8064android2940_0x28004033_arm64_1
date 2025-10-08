package com.tencent.mm.plugin.wallet_core.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class i1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletBankcardIdUI f170294d;

    public i1(WalletBankcardIdUI walletBankcardIdUI) {
        this.f170294d = walletBankcardIdUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        WalletBankcardIdUI walletBankcardIdUI = this.f170294d;
        ((com.tencent.mm.plugin.wallet_core.id_verify.a) walletBankcardIdUI.getProcess()).c(walletBankcardIdUI, 0);
        walletBankcardIdUI.finish();
    }
}
