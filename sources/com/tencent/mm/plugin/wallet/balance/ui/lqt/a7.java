package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.View;

/* loaded from: classes10.dex */
public class a7 implements com.tencent.mm.plugin.wallet_core.ui.c7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletLqtSaveFetchUI f168075a;

    public a7(WalletLqtSaveFetchUI walletLqtSaveFetchUI) {
        this.f168075a = walletLqtSaveFetchUI;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.c7
    public void a(View view) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchUI", "click balance limit wording", null);
        com.tencent.mm.wallet_core.ui.r1.Z(this.f168075a.getContext(), com.tencent.mm.plugin.wallet.balance.model.lqt.l0.f167643q.f167655j, true, 1);
    }
}
