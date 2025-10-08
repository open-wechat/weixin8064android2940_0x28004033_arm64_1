package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class v6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletLqtSaveFetchUI f168394d;

    public v6(WalletLqtSaveFetchUI walletLqtSaveFetchUI) {
        this.f168394d = walletLqtSaveFetchUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        WalletLqtSaveFetchUI walletLqtSaveFetchUI = this.f168394d;
        walletLqtSaveFetchUI.findViewById(R.id.ixo).getLocationInWindow(iArr);
        walletLqtSaveFetchUI.I.getLocationInWindow(iArr2);
        walletLqtSaveFetchUI.I.scrollBy(0, iArr[1] - iArr2[1]);
    }
}
