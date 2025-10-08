package com.tencent.mm.plugin.wallet.pwd.ui;

import android.app.Dialog;
import java.util.List;
import wq4.y10;

/* loaded from: classes8.dex */
public class m3 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ WalletUniversalPayOrderUI f169021a;

    public m3(WalletUniversalPayOrderUI walletUniversalPayOrderUI) {
        this.f169021a = walletUniversalPayOrderUI;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletUniversalPayOrderUI", "errType: %s, errCode: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        WalletUniversalPayOrderUI walletUniversalPayOrderUI = this.f169021a;
        Dialog dialog = walletUniversalPayOrderUI.f168952r;
        if (dialog != null) {
            dialog.dismiss();
        }
        if (fVar.f66520a != 0 || fVar.f66521b != 0) {
            com.tencent.mm.wallet_core.ui.r1.M(walletUniversalPayOrderUI.getContext(), "");
            walletUniversalPayOrderUI.f168949o.setCheck(true);
            return null;
        }
        y10 y10Var = (y10) fVar.f66523d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletUniversalPayOrderUI", "retcode: %s, retmsg: %s", Integer.valueOf(y10Var.f414825d), ((y10) fVar.f66523d).f414826e);
        if (y10Var.f414825d != 0) {
            com.tencent.mm.wallet_core.ui.r1.N(y10Var.f414826e);
            walletUniversalPayOrderUI.f168949o.setCheck(true);
            return null;
        }
        List list = walletUniversalPayOrderUI.f168943f.f169031e;
        if (list != null) {
            list.clear();
        }
        walletUniversalPayOrderUI.f168943f.notifyDataSetChanged();
        walletUniversalPayOrderUI.setResult(-1);
        return null;
    }
}
