package com.tencent.mm.plugin.luckymoney.ui;

import com.tencent.mm.wallet_core.keyboard.WcPayKeyboard;

/* loaded from: classes10.dex */
public final class dc implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WcPayKeyboard f138182d;

    public dc(WcPayKeyboard wcPayKeyboard) {
        this.f138182d = wcPayKeyboard;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f138182d.i();
    }
}
