package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class p5 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletOrderInfoNewUI f170538d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p5(WalletOrderInfoNewUI walletOrderInfoNewUI) {
        super(false);
        this.f170538d = walletOrderInfoNewUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "click activity layout", null);
        WalletOrderInfoNewUI.T6(this.f170538d);
    }
}
