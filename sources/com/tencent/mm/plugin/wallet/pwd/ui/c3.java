package com.tencent.mm.plugin.wallet.pwd.ui;

import android.content.DialogInterface;

/* loaded from: classes8.dex */
public class c3 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d3 f168967d;

    public c3(d3 d3Var) {
        this.f168967d = d3Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        WalletUniversalPayOrderUI.M6(this.f168967d.f168973b);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16343, 9);
    }
}
