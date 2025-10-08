package com.tencent.mm.plugin.webview.ui.tools;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public class ic implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f174793d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.xweb.z f174794e;

    /* renamed from: f */
    public final /* synthetic */ mc f174795f;

    public ic(mc mcVar, String str, com.tencent.xweb.z zVar) {
        this.f174795f = mcVar;
        this.f174793d = str;
        this.f174794e = zVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "onJsAlert, onClose", null);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        mc mcVar = this.f174795f;
        g0Var.c(11683, this.f174793d, 1, Integer.valueOf(mcVar.f175645c.U1));
        this.f174794e.a();
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        mcVar.f175645c.finish();
    }
}
