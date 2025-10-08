package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.widget.LinearLayout;

/* loaded from: classes10.dex */
public class x5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f168420d;

    public x5(WalletLqtSaveFetchUI walletLqtSaveFetchUI, LinearLayout linearLayout) {
        this.f168420d = linearLayout;
    }

    @Override // java.lang.Runnable
    public void run() {
        LinearLayout linearLayout = this.f168420d;
        if (linearLayout != null) {
            linearLayout.sendAccessibilityEvent(8);
        }
    }
}
