package com.tencent.mm.plugin.game.ui;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class g implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ j f132949d;

    public g(j jVar) {
        this.f132949d = jVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        j jVar = this.f132949d;
        g0Var.c(14217, jVar.f132987f.field_appId, 6, "", jVar.f132987f.f250658J, 2);
        dialogInterface.dismiss();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CommonGameClickLinstener", "addDownloadTask not wifi, user cancel", null);
    }
}
