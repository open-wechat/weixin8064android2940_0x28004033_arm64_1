package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.View;

/* loaded from: classes10.dex */
public class x3 implements com.tencent.mm.wallet_core.ui.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletLqtPlanAddUI f168417a;

    public x3(WalletLqtPlanAddUI walletLqtPlanAddUI) {
        this.f168417a = walletLqtPlanAddUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z
    public void onClick(View view) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanAddUI", "click protocal ", null);
        WalletLqtPlanAddUI walletLqtPlanAddUI = this.f168417a;
        com.tencent.mm.wallet_core.ui.r1.Y(walletLqtPlanAddUI.getContext(), walletLqtPlanAddUI.I.f397862e, true);
    }
}
