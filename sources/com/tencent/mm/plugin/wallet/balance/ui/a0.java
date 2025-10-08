package com.tencent.mm.plugin.wallet.balance.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class a0 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBalanceFetchUI f167834d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(WalletBalanceFetchUI walletBalanceFetchUI) {
        super(false);
        this.f167834d = walletBalanceFetchUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        ye4.d dVar = this.f167834d.Q;
        if (dVar != null) {
            dVar.c();
        }
    }
}
