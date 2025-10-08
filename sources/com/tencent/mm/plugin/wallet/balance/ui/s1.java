package com.tencent.mm.plugin.wallet.balance.ui;

import android.widget.TextView;

/* loaded from: classes10.dex */
public class s1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f168485d;

    public s1(WalletBalanceSaveUI walletBalanceSaveUI, TextView textView) {
        this.f168485d = textView;
    }

    @Override // java.lang.Runnable
    public void run() {
        TextView textView = this.f168485d;
        if (textView != null) {
            textView.sendAccessibilityEvent(8);
        }
    }
}
