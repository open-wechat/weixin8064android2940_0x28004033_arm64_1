package com.tencent.mm.plugin.wallet.balance.ui;

import android.widget.LinearLayout;

/* loaded from: classes7.dex */
public class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f167837d;

    public b0(WalletBalanceFetchUI walletBalanceFetchUI, LinearLayout linearLayout) {
        this.f167837d = linearLayout;
    }

    @Override // java.lang.Runnable
    public void run() {
        LinearLayout linearLayout = this.f167837d;
        if (linearLayout != null) {
            linearLayout.sendAccessibilityEvent(8);
        }
    }
}
