package com.tencent.mm.plugin.game.ui;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class f implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ boolean f132938d;

    /* renamed from: e */
    public final /* synthetic */ j f132939e;

    public f(j jVar, boolean z16) {
        this.f132939e = jVar;
        this.f132938d = z16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        j jVar = this.f132939e;
        g0Var.c(14217, jVar.f132987f.field_appId, 5, "", jVar.f132987f.f250658J, 2);
        jVar.a(this.f132938d);
        dialogInterface.dismiss();
    }
}
