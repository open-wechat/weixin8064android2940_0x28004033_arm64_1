package com.tencent.mm.plugin.webview.ui.tools;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class f4 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g4 f174112d;

    public f4(g4 g4Var) {
        this.f174112d = g4Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g4 g4Var = this.f174112d;
        g0Var.c(14217, g4Var.f174696g, 6, g4Var.f174698i, g4Var.f174693d, Integer.valueOf(g4Var.f174701o.E));
        dialogInterface.dismiss();
    }
}
