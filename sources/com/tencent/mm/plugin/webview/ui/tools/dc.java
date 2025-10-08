package com.tencent.mm.plugin.webview.ui.tools;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public class dc implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f174043d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.xweb.z f174044e;

    /* renamed from: f */
    public final /* synthetic */ mc f174045f;

    public dc(mc mcVar, String str, com.tencent.xweb.z zVar) {
        this.f174045f = mcVar;
        this.f174043d = str;
        this.f174044e = zVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        mc mcVar = this.f174045f;
        g0Var.c(11683, this.f174043d, 1, Integer.valueOf(mcVar.f175645c.U1));
        this.f174044e.a();
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "onJsConfirm cancel and finish %d", Integer.valueOf(mcVar.f175645c.U1));
        mcVar.f175645c.finish();
    }
}
