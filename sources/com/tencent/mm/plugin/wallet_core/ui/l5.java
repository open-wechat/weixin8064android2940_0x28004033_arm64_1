package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class l5 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletOrderInfoNewUI f170375d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l5(WalletOrderInfoNewUI walletOrderInfoNewUI) {
        super(false);
        this.f170375d = walletOrderInfoNewUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        WalletOrderInfoNewUI walletOrderInfoNewUI = this.f170375d;
        if (com.tencent.mm.sdk.platformtools.x8.K0(walletOrderInfoNewUI.f170007v)) {
            return;
        }
        if (walletOrderInfoNewUI.f169991m.contains(walletOrderInfoNewUI.f170007v)) {
            walletOrderInfoNewUI.f169991m.remove(walletOrderInfoNewUI.f170007v);
            walletOrderInfoNewUI.f170010w1.setChecked(false);
        } else {
            walletOrderInfoNewUI.f169991m.add(walletOrderInfoNewUI.f170007v);
            walletOrderInfoNewUI.f170010w1.setChecked(true);
        }
    }
}
