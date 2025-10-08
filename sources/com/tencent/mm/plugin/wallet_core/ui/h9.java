package com.tencent.mm.plugin.wallet_core.ui;

import android.content.DialogInterface;
import android.os.Bundle;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;

/* loaded from: classes10.dex */
public class h9 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f170289d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k9 f170290e;

    public h9(k9 k9Var, int i16) {
        this.f170290e = k9Var;
        this.f170289d = i16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        k9 k9Var = this.f170290e;
        Bundle input = k9Var.f170350e.getInput();
        input.putInt("key_err_code", 417);
        boolean z16 = true;
        input.putBoolean("key_need_show_switch_phone", true);
        Bankcard bankcard = k9Var.f170349d;
        if (bankcard != null && !bankcard.E0()) {
            z16 = false;
        }
        input.putBoolean("key_isbalance", z16);
        com.tencent.mm.wallet_core.a.d(k9Var.f170350e, input);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15443, 2, 2, Integer.valueOf(this.f170289d));
    }
}
