package com.tencent.mm.plugin.wallet.bind.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class n implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ int f168619d;

    /* renamed from: e */
    public final /* synthetic */ WalletBankcardDetailUI f168620e;

    public n(WalletBankcardDetailUI walletBankcardDetailUI, int i16) {
        this.f168620e = walletBankcardDetailUI;
        this.f168619d = i16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        if (this.f168619d == 2) {
            int i17 = WalletBankcardDetailUI.f168522o;
            this.f168620e.L6(true);
        }
        dialogInterface.dismiss();
    }
}
