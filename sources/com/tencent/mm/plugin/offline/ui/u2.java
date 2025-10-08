package com.tencent.mm.plugin.offline.ui;

import android.widget.LinearLayout;

/* loaded from: classes10.dex */
public class u2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f143933d;

    public u2(WalletOfflineCoinPurseUI walletOfflineCoinPurseUI, LinearLayout linearLayout) {
        this.f143933d = linearLayout;
    }

    @Override // java.lang.Runnable
    public void run() {
        LinearLayout linearLayout = this.f143933d;
        if (linearLayout != null) {
            linearLayout.sendAccessibilityEvent(8);
        }
    }
}
