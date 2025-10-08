package com.tencent.mm.plugin.wallet.pwd.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class k2 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ v2 f169007d;

    /* renamed from: e */
    public final /* synthetic */ WalletSecuritySettingUI f169008e;

    public k2(WalletSecuritySettingUI walletSecuritySettingUI, v2 v2Var) {
        this.f169008e = walletSecuritySettingUI;
        this.f169007d = v2Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        v2 v2Var = this.f169007d;
        u2 u2Var = v2Var.f169083e;
        int i17 = u2Var.f169071b;
        if (i17 == 1) {
            com.tencent.mm.wallet_core.ui.r1.a0(this.f169008e.getContext(), v2Var.f169083e.f169072c, true);
        } else if (i17 == 2) {
            com.tencent.mm.wallet_core.ui.r1.d0(u2Var.f169073d, u2Var.f169074e, 0, 1000);
        }
    }
}
