package com.tencent.mm.plugin.wallet_core.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class a5 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f170104d;

    /* renamed from: e */
    public final /* synthetic */ WalletMixOrderInfoUI f170105e;

    public a5(WalletMixOrderInfoUI walletMixOrderInfoUI, String str) {
        this.f170105e = walletMixOrderInfoUI;
        this.f170104d = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        int i17 = WalletMixOrderInfoUI.f169969w;
        this.f170105e.M6(this.f170104d);
    }
}
