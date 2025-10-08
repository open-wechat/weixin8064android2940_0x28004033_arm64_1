package com.tencent.mm.plugin.wallet_core.ui;

import wq4.me6;

/* loaded from: classes10.dex */
public class u5 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletOrderInfoNewUI f170602a;

    public u5(WalletOrderInfoNewUI walletOrderInfoNewUI) {
        this.f170602a = walletOrderInfoNewUI;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "errType: %s, errCode: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        WalletOrderInfoNewUI walletOrderInfoNewUI = this.f170602a;
        walletOrderInfoNewUI.S1 = null;
        walletOrderInfoNewUI.A1.setVisibility(8);
        walletOrderInfoNewUI.f170016y1.setVisibility(0);
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "retCode: %s, retMsg: %s", Integer.valueOf(((me6) fVar.f66523d).f404873d), ((me6) fVar.f66523d).f404874e);
            if (((me6) fVar.f66523d).f404873d == 0) {
                walletOrderInfoNewUI.J1 = false;
                walletOrderInfoNewUI.U1 = 1;
                walletOrderInfoNewUI.b7();
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(17270, walletOrderInfoNewUI.f169997q, walletOrderInfoNewUI.G1.f231580r.f231591q, 2, 1, 2, Long.valueOf(System.currentTimeMillis()));
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(17270, walletOrderInfoNewUI.f169997q, walletOrderInfoNewUI.G1.f231580r.f231591q, 2, 2, 2, Long.valueOf(System.currentTimeMillis()));
            }
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(17270, walletOrderInfoNewUI.f169997q, walletOrderInfoNewUI.G1.f231580r.f231591q, 2, 2, 2, Long.valueOf(System.currentTimeMillis()));
        }
        return null;
    }
}
