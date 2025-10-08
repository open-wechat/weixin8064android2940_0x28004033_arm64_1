package com.tencent.mm.plugin.wallet.pwd.ui;

import android.content.DialogInterface;

/* loaded from: classes8.dex */
public class b3 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d3 f168962d;

    public b3(d3 d3Var) {
        this.f168962d = d3Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f168962d.f168973b.f168949o.setCheck(true);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16343, 8);
    }
}
