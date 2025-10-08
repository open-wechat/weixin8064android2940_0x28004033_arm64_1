package com.tencent.mm.plugin.wallet.balance.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class w0 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBalanceManagerUI f168506d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(WalletBalanceManagerUI walletBalanceManagerUI) {
        super(false);
        this.f168506d = walletBalanceManagerUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        this.f168506d.N6();
        com.tencent.mm.wallet_core.ui.r1.s0(14, 1);
    }
}
