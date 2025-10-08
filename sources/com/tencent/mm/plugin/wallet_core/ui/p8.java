package com.tencent.mm.plugin.wallet_core.ui;

import android.content.DialogInterface;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;

/* loaded from: classes10.dex */
public class p8 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Bankcard f170541d;

    /* renamed from: e */
    public final /* synthetic */ r8 f170542e;

    public p8(r8 r8Var, Bankcard bankcard) {
        this.f170542e = r8Var;
        this.f170541d = bankcard;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        r8 r8Var = this.f170542e;
        r8Var.f170569d.getInput().putBoolean("key_balance_change_phone_need_confirm_phone", false);
        WalletSelectBankcardUI.L6(r8Var.f170569d, this.f170541d);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11977, 0, 0, 0, 0, 1, 0);
    }
}
