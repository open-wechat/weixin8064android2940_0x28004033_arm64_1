package com.tencent.mm.plugin.offline.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class x1 implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DialogInterface.OnDismissListener f143953d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletOfflineCoinPurseUI f143954e;

    public x1(WalletOfflineCoinPurseUI walletOfflineCoinPurseUI, DialogInterface.OnDismissListener onDismissListener) {
        this.f143954e = walletOfflineCoinPurseUI;
        this.f143953d = onDismissListener;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        DialogInterface.OnDismissListener onDismissListener = this.f143953d;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
        WalletOfflineCoinPurseUI walletOfflineCoinPurseUI = this.f143954e;
        if (walletOfflineCoinPurseUI.f143749w1) {
            walletOfflineCoinPurseUI.f143738s1 = false;
            walletOfflineCoinPurseUI.f143749w1 = false;
            walletOfflineCoinPurseUI.i7(0, false);
            walletOfflineCoinPurseUI.Q6(true);
        }
    }
}
