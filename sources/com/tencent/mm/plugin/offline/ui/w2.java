package com.tencent.mm.plugin.offline.ui;

import android.app.Dialog;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes10.dex */
public class w2 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletOfflineCoinPurseUI f143946d;

    public w2(WalletOfflineCoinPurseUI walletOfflineCoinPurseUI) {
        this.f143946d = walletOfflineCoinPurseUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        WalletOfflineCoinPurseUI walletOfflineCoinPurseUI = this.f143946d;
        walletOfflineCoinPurseUI.f143738s1 = false;
        Dialog dialog = walletOfflineCoinPurseUI.f143719l1;
        if (dialog != null && dialog.isShowing()) {
            walletOfflineCoinPurseUI.f143719l1.dismiss();
        }
        com.tencent.mm.plugin.offline.q.e();
        Dialog dialog2 = walletOfflineCoinPurseUI.f143719l1;
        if (dialog2 != null && dialog2.isShowing()) {
            walletOfflineCoinPurseUI.f143719l1.dismiss();
        }
        walletOfflineCoinPurseUI.j7();
        return false;
    }
}
