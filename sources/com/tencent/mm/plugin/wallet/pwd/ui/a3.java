package com.tencent.mm.plugin.wallet.pwd.ui;

import android.content.DialogInterface;

/* loaded from: classes8.dex */
public class a3 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d3 f168959d;

    public a3(d3 d3Var) {
        this.f168959d = d3Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        WalletUniversalPayOrderUI.L6(this.f168959d.f168973b);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16343, 5);
    }
}
