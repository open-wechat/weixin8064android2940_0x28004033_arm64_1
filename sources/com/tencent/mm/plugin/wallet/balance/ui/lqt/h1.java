package com.tencent.mm.plugin.wallet.balance.ui.lqt;

/* loaded from: classes10.dex */
public class h1 implements com.tencent.mm.ui.widget.dialog.m3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletLqtDetailUI f168173a;

    public h1(WalletLqtDetailUI walletLqtDetailUI) {
        this.f168173a = walletLqtDetailUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.m3
    public void dismiss() {
        if (this.f168173a.I1) {
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16807, 6);
    }
}
