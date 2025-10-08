package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;

/* loaded from: classes3.dex */
public class d5 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f170204d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletOrderInfoNewUI f170205e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d5(WalletOrderInfoNewUI walletOrderInfoNewUI, String str) {
        super(false);
        this.f170205e = walletOrderInfoNewUI;
        this.f170204d = str;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        WalletOrderInfoNewUI walletOrderInfoNewUI = this.f170205e;
        g0Var.c(22110, 1, walletOrderInfoNewUI.f169997q);
        com.tencent.mm.wallet_core.ui.r1.a0(walletOrderInfoNewUI, this.f170204d, true);
    }
}
