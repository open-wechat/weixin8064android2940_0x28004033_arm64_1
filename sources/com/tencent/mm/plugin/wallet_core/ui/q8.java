package com.tencent.mm.plugin.wallet_core.ui;

import android.content.DialogInterface;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;

/* loaded from: classes10.dex */
public class q8 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Bankcard f170556d;

    /* renamed from: e */
    public final /* synthetic */ r8 f170557e;

    public q8(r8 r8Var, Bankcard bankcard) {
        this.f170557e = r8Var;
        this.f170556d = bankcard;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        r8 r8Var = this.f170557e;
        r8Var.f170569d.getInput().putBoolean("key_balance_change_phone_need_confirm_phone", true);
        WalletSelectBankcardUI.L6(r8Var.f170569d, this.f170556d);
    }
}
