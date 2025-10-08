package com.tencent.mm.plugin.offline.ui;

import android.view.MenuItem;
import com.tencent.mm.autogen.events.OfflinePayResultNewEvent;

/* loaded from: classes10.dex */
public class y2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletOfflineCoinPurseUI f143959d;

    public y2(WalletOfflineCoinPurseUI walletOfflineCoinPurseUI) {
        this.f143959d = walletOfflineCoinPurseUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        OfflinePayResultNewEvent offlinePayResultNewEvent = new OfflinePayResultNewEvent();
        offlinePayResultNewEvent.f51903g.f212503a = "ok";
        offlinePayResultNewEvent.e();
        WalletOfflineCoinPurseUI walletOfflineCoinPurseUI = this.f143959d;
        if (walletOfflineCoinPurseUI.f143744u1 == 8) {
            pd3.l.h(walletOfflineCoinPurseUI.getIntent().getStringExtra("key_appid"));
        }
        walletOfflineCoinPurseUI.finish();
        return false;
    }
}
