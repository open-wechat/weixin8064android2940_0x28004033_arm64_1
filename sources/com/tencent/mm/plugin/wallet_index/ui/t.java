package com.tencent.mm.plugin.wallet_index.ui;

import com.tencent.mm.modelbase.n1;

/* loaded from: classes10.dex */
public class t extends r {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WalletBrandUI f171174b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(WalletBrandUI walletBrandUI) {
        super(walletBrandUI);
        this.f171174b = walletBrandUI;
    }

    @Override // com.tencent.mm.plugin.wallet_index.ui.r, com.tencent.mm.plugin.wallet_index.ui.o
    public n1 b() {
        mq4.p pVar = (mq4.p) bv4.n0.c(mq4.p.class);
        WalletBrandUI walletBrandUI = this.f171174b;
        pVar.startJsApiComponentUseCase(walletBrandUI.getContext(), walletBrandUI.f171049i, new s(this), walletBrandUI.f171050m);
        return null;
    }
}
