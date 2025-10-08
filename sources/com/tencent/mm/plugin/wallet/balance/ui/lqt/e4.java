package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import com.tencent.mm.wallet_core.ui.WalletBaseUI;

/* loaded from: classes10.dex */
public class e4 implements com.tencent.mm.wallet_core.ui.m {

    /* renamed from: a */
    public final /* synthetic */ WalletLqtPlanAddUI f168139a;

    public e4(WalletLqtPlanAddUI walletLqtPlanAddUI) {
        this.f168139a = walletLqtPlanAddUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.m
    public void onVisibleStateChange(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanAddUI", "onVisibleStateChange() visitable:%s", Boolean.valueOf(z16));
        WalletLqtPlanAddUI walletLqtPlanAddUI = this.f168139a;
        if (walletLqtPlanAddUI.f167975x.n()) {
            return;
        }
        ((WalletBaseUI) walletLqtPlanAddUI).mWcKeyboard.post(new d4(this, z16));
    }
}
