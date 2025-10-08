package com.tencent.mm.plugin.wallet.pay.ui;

import com.tencent.mm.autogen.events.WalletRealNameResultNotifyEvent;
import com.tencent.mm.plugin.wallet.pay.ui.WalletChangeBankcardUI;

/* loaded from: classes10.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletRealNameResultNotifyEvent f168742d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletChangeBankcardUI.AnonymousClass1 f168743e;

    public e(WalletChangeBankcardUI.AnonymousClass1 anonymousClass1, WalletRealNameResultNotifyEvent walletRealNameResultNotifyEvent) {
        this.f168743e = anonymousClass1;
        this.f168742d = walletRealNameResultNotifyEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (-1 == this.f168742d.f52314g.f214693a) {
            WalletChangeBankcardUI walletChangeBankcardUI = WalletChangeBankcardUI.this;
            int i16 = WalletChangeBankcardUI.A;
            walletChangeBankcardUI.R6(-1);
        }
    }
}
