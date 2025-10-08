package com.tencent.mm.plugin.wallet.balance.ui.lqt;

/* loaded from: classes10.dex */
public class c8 implements z95.t {

    /* renamed from: a */
    public final /* synthetic */ WalletLqtSimpleCheckPwdUI f168108a;

    public c8(WalletLqtSimpleCheckPwdUI walletLqtSimpleCheckPwdUI) {
        this.f168108a = walletLqtSimpleCheckPwdUI;
    }

    @Override // z95.t
    public void onInputValidChange(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSimpleCheckPwdUI", "input isValid: %s", Boolean.valueOf(z16));
        if (z16) {
            WalletLqtSimpleCheckPwdUI walletLqtSimpleCheckPwdUI = this.f168108a;
            walletLqtSimpleCheckPwdUI.f168068h = new jf4.x(walletLqtSimpleCheckPwdUI.f168067g.getText(), 7, walletLqtSimpleCheckPwdUI.getPayReqKey());
            walletLqtSimpleCheckPwdUI.doSceneForceProgress(walletLqtSimpleCheckPwdUI.f168068h);
        }
    }
}
