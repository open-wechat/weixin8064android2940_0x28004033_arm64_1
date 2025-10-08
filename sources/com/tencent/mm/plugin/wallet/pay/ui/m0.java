package com.tencent.mm.plugin.wallet.pay.ui;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class m0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WalletPayUI f168771d;

    public m0(WalletPayUI walletPayUI) {
        this.f168771d = walletPayUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j(this.f168771d.f168695e, "auto reset create flag", null);
        WalletPayUI.f168692w1 = false;
    }
}
