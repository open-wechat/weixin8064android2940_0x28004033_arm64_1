package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;

/* loaded from: classes3.dex */
public class o1 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ WalletBindCardResultUI f170513d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(WalletBindCardResultUI walletBindCardResultUI) {
        super(false);
        this.f170513d = walletBindCardResultUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletBindCardResultUI", "click activity button", null);
        WalletBindCardResultUI.L6(this.f170513d);
    }
}
