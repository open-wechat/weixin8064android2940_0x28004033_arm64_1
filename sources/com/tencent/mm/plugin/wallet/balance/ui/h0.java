package com.tencent.mm.plugin.wallet.balance.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class h0 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBalanceFetchUI f167868d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(WalletBalanceFetchUI walletBalanceFetchUI) {
        super(false);
        this.f167868d = walletBalanceFetchUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) throws Throwable {
        WalletBalanceFetchUI.O6(this.f167868d);
    }
}
