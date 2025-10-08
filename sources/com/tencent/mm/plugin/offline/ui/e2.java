package com.tencent.mm.plugin.offline.ui;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class e2 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletOfflineCoinPurseUI f143807d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(WalletOfflineCoinPurseUI walletOfflineCoinPurseUI) {
        super(false);
        this.f143807d = walletOfflineCoinPurseUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        WalletOfflineCoinPurseUI walletOfflineCoinPurseUI = this.f143807d;
        pd3.l.y(walletOfflineCoinPurseUI, "create", walletOfflineCoinPurseUI.getString(R.string.l1o), 0, walletOfflineCoinPurseUI.f143715i);
    }
}
