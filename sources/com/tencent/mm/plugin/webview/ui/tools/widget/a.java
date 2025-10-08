package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.app.Activity;
import android.content.DialogInterface;

/* loaded from: classes6.dex */
public final class a implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f176922d;

    /* renamed from: e */
    public final /* synthetic */ j f176923e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.xweb.z f176924f;

    public a(String str, j jVar, com.tencent.xweb.z zVar) {
        this.f176922d = str;
        this.f176923e = jVar;
        this.f176924f = zVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CommWebChromeClient", "onJsAlert, onClose", null);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        j jVar = this.f176923e;
        g0Var.c(11683, this.f176922d, 1, Integer.valueOf(jVar.f177177d));
        this.f176924f.a();
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        Activity activityS = jVar.s();
        kotlin.jvm.internal.o.d(activityS);
        activityS.finish();
    }
}
