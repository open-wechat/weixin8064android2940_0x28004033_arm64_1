package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import com.tencent.mm.autogen.events.OfflineUpdateCardListEvent;
import dl.dm;

/* loaded from: classes4.dex */
public class x1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletLqtDetailUI f168414a;

    public x1(WalletLqtDetailUI walletLqtDetailUI) {
        this.f168414a = walletLqtDetailUI;
    }

    @Override // a65.a
    public Object call(Object obj) {
        this.f168414a.f167948x0.postDelayed(new w1(this), 1000L);
        OfflineUpdateCardListEvent offlineUpdateCardListEvent = new OfflineUpdateCardListEvent();
        dm dmVar = offlineUpdateCardListEvent.f51904g;
        dmVar.f212611a = 2;
        dmVar.f212612b = "LQT";
        offlineUpdateCardListEvent.e();
        return null;
    }
}
