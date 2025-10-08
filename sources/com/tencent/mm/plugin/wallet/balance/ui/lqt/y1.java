package com.tencent.mm.plugin.wallet.balance.ui.lqt;

/* loaded from: classes10.dex */
public class y1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletLqtDetailUI f168429d;

    public y1(WalletLqtDetailUI walletLqtDetailUI) {
        this.f168429d = walletLqtDetailUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        WalletLqtDetailUI walletLqtDetailUI = this.f168429d;
        walletLqtDetailUI.f167921J.setWidth(((walletLqtDetailUI.I.getWidth() - (walletLqtDetailUI.I.getPaddingLeft() * 2)) - walletLqtDetailUI.K.getWidth()) - is4.a.b(walletLqtDetailUI.getContext(), 16));
        walletLqtDetailUI.f167921J.setVisibility(0);
    }
}
