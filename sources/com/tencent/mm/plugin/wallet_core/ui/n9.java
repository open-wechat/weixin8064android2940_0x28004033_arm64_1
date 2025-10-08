package com.tencent.mm.plugin.wallet_core.ui;

import android.content.DialogInterface;
import android.os.Bundle;

/* loaded from: classes10.dex */
public class n9 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o9 f170510d;

    public n9(o9 o9Var) {
        this.f170510d = o9Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletVertifyCodeUI", "forwardProcess2 and finish to reset mobile num!", null);
        o9 o9Var = this.f170510d;
        Bundle input = o9Var.f170531e.getInput();
        input.putInt("key_err_code", 408);
        com.tencent.mm.wallet_core.a.d(o9Var.f170531e, input);
        o9Var.f170531e.finish();
    }
}
