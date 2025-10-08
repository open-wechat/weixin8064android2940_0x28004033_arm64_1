package com.tencent.mm.plugin.wallet.pwd.ui;

import com.tencent.mm.plugin.wallet.pwd.ui.WalletPasswordSettingUI;

/* loaded from: classes10.dex */
public class z1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletPasswordSettingUI.AnonymousClass3 f169111d;

    public z1(WalletPasswordSettingUI.AnonymousClass3 anonymousClass3) {
        this.f169111d = anonymousClass3;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", "update after soter init", null);
        WalletPasswordSettingUI walletPasswordSettingUI = WalletPasswordSettingUI.this;
        int i16 = WalletPasswordSettingUI.H;
        walletPasswordSettingUI.W6();
    }
}
