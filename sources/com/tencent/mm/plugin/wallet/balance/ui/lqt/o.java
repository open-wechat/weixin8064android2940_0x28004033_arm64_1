package com.tencent.mm.plugin.wallet.balance.ui.lqt;

/* loaded from: classes13.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletKnowLqtFullScreenVideoUI f168274d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(WalletKnowLqtFullScreenVideoUI walletKnowLqtFullScreenVideoUI) {
        super(0);
        this.f168274d = walletKnowLqtFullScreenVideoUI;
    }

    @Override // di5.a
    public Object invoke() {
        WalletKnowLqtFullScreenVideoUI walletKnowLqtFullScreenVideoUI = this.f168274d;
        l lVar = walletKnowLqtFullScreenVideoUI.f167891e;
        if (lVar != null) {
            lVar.getPlayer().a(false);
        }
        l lVar2 = walletKnowLqtFullScreenVideoUI.f167891e;
        if (lVar2 != null) {
            lVar2.setOnVideoComplete(new m(walletKnowLqtFullScreenVideoUI));
        }
        l lVar3 = walletKnowLqtFullScreenVideoUI.f167891e;
        if (lVar3 != null) {
            lVar3.setOnFirstFrameRendered(new n(walletKnowLqtFullScreenVideoUI));
        }
        return oh5.f0.f319900a;
    }
}
