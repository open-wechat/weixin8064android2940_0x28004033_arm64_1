package com.tencent.mm.plugin.wallet_core.ui;

/* loaded from: classes10.dex */
public class q3 implements z95.t {

    /* renamed from: a */
    public final /* synthetic */ WalletCheckPwdNewUI f170549a;

    public q3(WalletCheckPwdNewUI walletCheckPwdNewUI) {
        this.f170549a = walletCheckPwdNewUI;
    }

    @Override // z95.t
    public void onInputValidChange(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCheckPwdNewUI", "input isValid: %s", Boolean.valueOf(z16));
        if (z16) {
            WalletCheckPwdNewUI walletCheckPwdNewUI = this.f170549a;
            walletCheckPwdNewUI.f169943e.a(walletCheckPwdNewUI.f169946h.getText());
        }
    }
}
