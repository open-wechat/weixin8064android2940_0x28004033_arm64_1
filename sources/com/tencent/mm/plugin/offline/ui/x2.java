package com.tencent.mm.plugin.offline.ui;

import com.tencent.mm.autogen.events.ConsumedCardByOfflinePayEvent;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes10.dex */
public class x2 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletOfflineCoinPurseUI f143955d;

    public x2(WalletOfflineCoinPurseUI walletOfflineCoinPurseUI) {
        this.f143955d = walletOfflineCoinPurseUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        WalletOfflineCoinPurseUI walletOfflineCoinPurseUI = this.f143955d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "onTimerExpired, send ConsumedCardByOfflinePay event: %s", Boolean.valueOf(walletOfflineCoinPurseUI.K1));
        if (walletOfflineCoinPurseUI.K1) {
            ConsumedCardByOfflinePayEvent consumedCardByOfflinePayEvent = new ConsumedCardByOfflinePayEvent();
            consumedCardByOfflinePayEvent.f51421g.getClass();
            consumedCardByOfflinePayEvent.e();
        }
        walletOfflineCoinPurseUI.finish();
        return false;
    }
}
