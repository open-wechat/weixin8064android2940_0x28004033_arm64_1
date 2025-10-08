package com.tencent.mm.plugin.wallet.pwd.ui;

import android.app.Dialog;
import wq4.eq4;

/* loaded from: classes8.dex */
public class k3 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ WalletUniversalPayOrderUI f169009a;

    public k3(WalletUniversalPayOrderUI walletUniversalPayOrderUI) {
        this.f169009a = walletUniversalPayOrderUI;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletUniversalPayOrderUI", "errType: %s, errCode: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        WalletUniversalPayOrderUI walletUniversalPayOrderUI = this.f169009a;
        Dialog dialog = walletUniversalPayOrderUI.f168952r;
        if (dialog != null) {
            dialog.dismiss();
        }
        if (fVar.f66520a != 0 || fVar.f66521b != 0) {
            com.tencent.mm.wallet_core.ui.r1.M(walletUniversalPayOrderUI.getContext(), "");
            walletUniversalPayOrderUI.f168949o.setCheck(false);
            return null;
        }
        eq4 eq4Var = (eq4) fVar.f66523d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletUniversalPayOrderUI", "retcode: %s, retmsg: %s", Integer.valueOf(eq4Var.f398399d), ((eq4) fVar.f66523d).f398400e);
        if (eq4Var.f398399d != 0) {
            com.tencent.mm.wallet_core.ui.r1.N(eq4Var.f398400e);
            walletUniversalPayOrderUI.f168949o.setCheck(false);
            return null;
        }
        o3 o3Var = walletUniversalPayOrderUI.f168943f;
        o3Var.f169031e = eq4Var.f398401f;
        o3Var.notifyDataSetChanged();
        walletUniversalPayOrderUI.setResult(-1);
        return null;
    }
}
