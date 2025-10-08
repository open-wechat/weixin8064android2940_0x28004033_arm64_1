package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.View;

/* loaded from: classes10.dex */
public class v5 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ye4.d f168393d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v5(WalletLqtSaveFetchUI walletLqtSaveFetchUI, ye4.d dVar) {
        super(false);
        this.f168393d = dVar;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        ye4.d dVar = this.f168393d;
        if (dVar != null) {
            dVar.c();
        }
    }
}
