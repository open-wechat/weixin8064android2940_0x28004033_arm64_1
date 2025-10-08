package com.tencent.mm.plugin.wallet_core.ui;

import android.content.DialogInterface;
import com.tencent.mm.autogen.events.WalletPayResultEvent;
import dl.r10;

/* loaded from: classes10.dex */
public class b5 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletMixOrderInfoUI f170117d;

    public b5(WalletMixOrderInfoUI walletMixOrderInfoUI) {
        this.f170117d = walletMixOrderInfoUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        WalletPayResultEvent walletPayResultEvent = new WalletPayResultEvent();
        WalletMixOrderInfoUI walletMixOrderInfoUI = this.f170117d;
        String str = walletMixOrderInfoUI.f169974i;
        r10 r10Var = walletPayResultEvent.f52306g;
        r10Var.f213972d = str;
        r10Var.f213971c = 0;
        walletPayResultEvent.e();
        walletMixOrderInfoUI.finish();
    }
}
