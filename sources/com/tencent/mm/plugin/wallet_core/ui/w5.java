package com.tencent.mm.plugin.wallet_core.ui;

import com.tencent.mm.plugin.wallet_core.ui.WalletOrderInfoNewUI;

/* loaded from: classes10.dex */
public class w5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletOrderInfoNewUI.AnonymousClass3 f170729d;

    public w5(WalletOrderInfoNewUI.AnonymousClass3 anonymousClass3) {
        this.f170729d = anonymousClass3;
    }

    @Override // java.lang.Runnable
    public void run() {
        WalletOrderInfoNewUI.this.finish();
    }
}
