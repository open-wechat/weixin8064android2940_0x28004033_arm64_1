package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.app.Activity;
import android.content.DialogInterface;

/* loaded from: classes6.dex */
public final class e implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f177016d;

    /* renamed from: e */
    public final /* synthetic */ j f177017e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.xweb.z f177018f;

    public e(String str, j jVar, com.tencent.xweb.z zVar) {
        this.f177016d = str;
        this.f177017e = jVar;
        this.f177018f = zVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        j jVar = this.f177017e;
        g0Var.c(11683, this.f177016d, 1, Integer.valueOf(jVar.f177177d));
        this.f177018f.a();
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CommWebChromeClient", "onJsConfirm cancel and finish %d", Integer.valueOf(jVar.f177177d));
        Activity activityS = jVar.s();
        kotlin.jvm.internal.o.d(activityS);
        activityS.finish();
    }
}
