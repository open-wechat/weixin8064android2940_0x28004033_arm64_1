package com.tencent.mm.plugin.wallet_core.ui;

import android.os.Bundle;

/* loaded from: classes10.dex */
public class t3 implements z95.t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletCheckPwdUI f170590a;

    public t3(WalletCheckPwdUI walletCheckPwdUI) {
        this.f170590a = walletCheckPwdUI;
    }

    @Override // z95.t
    public void onInputValidChange(boolean z16) {
        Bundle bundle;
        if (z16) {
            WalletCheckPwdUI walletCheckPwdUI = this.f170590a;
            walletCheckPwdUI.f169957r = walletCheckPwdUI.f169947e.getText();
            com.tencent.mm.wallet_core.h hVarG = com.tencent.mm.wallet_core.a.g(walletCheckPwdUI);
            String strE = hVarG != null ? hVarG.e() : null;
            if (walletCheckPwdUI.f169954o && !"UnbindProcess".equals(strE)) {
                walletCheckPwdUI.doSceneProgress(new jf4.y(walletCheckPwdUI.f169957r, walletCheckPwdUI.f169956q));
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15021, 1);
            } else {
                if (walletCheckPwdUI.getNetController().d(walletCheckPwdUI.f169957r, walletCheckPwdUI.getPayReqKey())) {
                    return;
                }
                String string = "";
                if (hVarG != null && (bundle = hVarG.f200444c) != null) {
                    string = bundle.getString("bus_info", "");
                }
                if (com.tencent.mm.sdk.platformtools.x8.K0(string)) {
                    walletCheckPwdUI.doSceneProgress(new jf4.x(walletCheckPwdUI.f169957r, 1, walletCheckPwdUI.getPayReqKey()));
                } else {
                    walletCheckPwdUI.doSceneProgress(new jf4.x(walletCheckPwdUI.f169957r, 10, walletCheckPwdUI.getPayReqKey(), string));
                }
            }
        }
    }
}
