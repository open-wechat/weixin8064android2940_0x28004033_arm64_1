package com.tencent.mm.plugin.wallet.pay.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class v implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ WalletPayCustomUI f168797d;

    public v(WalletPayCustomUI walletPayCustomUI) {
        this.f168797d = walletPayCustomUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f168797d.finish();
    }
}
