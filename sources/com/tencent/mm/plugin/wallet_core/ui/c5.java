package com.tencent.mm.plugin.wallet_core.ui;

import android.content.DialogInterface;
import com.tencent.mm.autogen.events.WalletPayResultEvent;
import com.tencent.mm.autogen.events.WebViewWillCloseWindowEvent;
import dl.r10;

/* loaded from: classes10.dex */
public class c5 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ int f170141d;

    /* renamed from: e */
    public final /* synthetic */ WalletMixOrderInfoUI f170142e;

    public c5(WalletMixOrderInfoUI walletMixOrderInfoUI, int i16) {
        this.f170142e = walletMixOrderInfoUI;
        this.f170141d = i16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        WalletMixOrderInfoUI walletMixOrderInfoUI = this.f170142e;
        boolean z16 = walletMixOrderInfoUI.f169970e;
        int i17 = this.f170141d;
        if (z16) {
            WebViewWillCloseWindowEvent webViewWillCloseWindowEvent = new WebViewWillCloseWindowEvent();
            webViewWillCloseWindowEvent.f52335g.f214203a = i17;
            webViewWillCloseWindowEvent.e();
        }
        WalletPayResultEvent walletPayResultEvent = new WalletPayResultEvent();
        String str = walletMixOrderInfoUI.f169974i;
        r10 r10Var = walletPayResultEvent.f52306g;
        r10Var.f213972d = str;
        r10Var.f213971c = i17;
        walletPayResultEvent.e();
        walletMixOrderInfoUI.setResult(i17);
        walletMixOrderInfoUI.finish();
    }
}
