package com.tencent.mm.plugin.wallet.pwd.ui;

import android.app.Dialog;
import wq4.uf6;

/* loaded from: classes8.dex */
public class y2 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f169107a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f169108b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ WalletUniversalPayOrderUI f169109c;

    public y2(WalletUniversalPayOrderUI walletUniversalPayOrderUI, int i16, int i17) {
        this.f169109c = walletUniversalPayOrderUI;
        this.f169107a = i16;
        this.f169108b = i17;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletUniversalPayOrderUI", "errType: %s, errCode: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        WalletUniversalPayOrderUI walletUniversalPayOrderUI = this.f169109c;
        Dialog dialog = walletUniversalPayOrderUI.f168952r;
        if (dialog != null) {
            dialog.dismiss();
        }
        int i16 = fVar.f66520a;
        int i17 = this.f169108b;
        int i18 = this.f169107a;
        if (i16 != 0 || fVar.f66521b != 0) {
            com.tencent.mm.wallet_core.ui.r1.M(walletUniversalPayOrderUI.getContext(), "");
            walletUniversalPayOrderUI.f168943f.a(i18, i17);
            walletUniversalPayOrderUI.f168943f.notifyDataSetChanged();
            return null;
        }
        uf6 uf6Var = (uf6) fVar.f66523d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletUniversalPayOrderUI", "retcode: %s, retmsg: %s", Integer.valueOf(uf6Var.f411582d), ((uf6) fVar.f66523d).f411583e);
        if (uf6Var.f411582d == 0) {
            walletUniversalPayOrderUI.setResult(-1);
            return null;
        }
        com.tencent.mm.wallet_core.ui.r1.N(uf6Var.f411583e);
        walletUniversalPayOrderUI.f168943f.a(i18, i17);
        walletUniversalPayOrderUI.f168943f.notifyDataSetChanged();
        return null;
    }
}
