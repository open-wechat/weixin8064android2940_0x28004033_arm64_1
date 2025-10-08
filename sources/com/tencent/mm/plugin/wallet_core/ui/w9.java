package com.tencent.mm.plugin.wallet_core.ui;

/* loaded from: classes10.dex */
public class w9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f170739d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x9 f170740e;

    public w9(x9 x9Var, boolean z16) {
        this.f170740e = x9Var;
        this.f170739d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f170739d) {
            x9 x9Var = this.f170740e;
            WalletVerifyIdCardUI walletVerifyIdCardUI = x9Var.f170766a;
            com.tencent.mm.wallet_core.model.s0 s0Var = walletVerifyIdCardUI.f170098i;
            boolean z16 = false;
            if (walletVerifyIdCardUI.f170097h) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletVerifyIdCardUI", "isCertInstalled passed", null);
            } else {
                String string = walletVerifyIdCardUI.getInput().getString("key_cre_type");
                String text = walletVerifyIdCardUI.f170095f.getText();
                rf4.t tVar = walletVerifyIdCardUI.f170096g;
                int i16 = tVar.f345133a;
                if ((i16 == 1) && tVar.f345136d == 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletVerifyIdCardUI", "tryToinstallCert isBlockInstall %s", s0Var);
                    if (com.tencent.mm.sdk.platformtools.x8.K0(text)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletVerifyIdCardUI", "tryToinstallCert isBlockInstall sms error %s", s0Var);
                    } else {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13731, 6);
                        walletVerifyIdCardUI.doSceneProgress(new com.tencent.mm.wallet_core.model.t0(string, text, walletVerifyIdCardUI.getPayReqKey(), s0Var, true));
                        z16 = true;
                    }
                } else {
                    if (i16 == 1) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletVerifyIdCardUI", "tryToinstallCert isNeedInstall %s", s0Var);
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13731, 6);
                        walletVerifyIdCardUI.doSceneProgress(new com.tencent.mm.wallet_core.model.t0(string, text, walletVerifyIdCardUI.getPayReqKey(), s0Var, false));
                        z16 = true;
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletVerifyIdCardUI", "no need installcert", null);
                    }
                }
            }
            if (z16) {
                return;
            }
            WalletVerifyIdCardUI.L6(x9Var.f170766a);
        }
    }
}
