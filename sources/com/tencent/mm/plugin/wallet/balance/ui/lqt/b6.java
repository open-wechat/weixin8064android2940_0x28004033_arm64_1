package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.View;

/* loaded from: classes10.dex */
public class b6 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletLqtSaveFetchUI f168089d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6(WalletLqtSaveFetchUI walletLqtSaveFetchUI) {
        super(false);
        this.f168089d = walletLqtSaveFetchUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        this.f168089d.f168048u.setChecked(!r2.f168048u.isChecked());
    }
}
