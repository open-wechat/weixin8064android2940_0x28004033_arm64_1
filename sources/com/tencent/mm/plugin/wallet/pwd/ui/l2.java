package com.tencent.mm.plugin.wallet.pwd.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class l2 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ v2 f169015d;

    /* renamed from: e */
    public final /* synthetic */ WalletSecuritySettingUI f169016e;

    public l2(WalletSecuritySettingUI walletSecuritySettingUI, v2 v2Var) {
        this.f169016e = walletSecuritySettingUI;
        this.f169015d = v2Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        v2 v2Var = this.f169015d;
        u2 u2Var = v2Var.f169082d;
        int i17 = u2Var.f169071b;
        if (i17 == 1) {
            com.tencent.mm.wallet_core.ui.r1.a0(this.f169016e.getContext(), v2Var.f169082d.f169072c, true);
        } else if (i17 == 2) {
            com.tencent.mm.wallet_core.ui.r1.d0(u2Var.f169073d, u2Var.f169074e, 0, 1000);
        } else {
            dialogInterface.dismiss();
        }
    }
}
