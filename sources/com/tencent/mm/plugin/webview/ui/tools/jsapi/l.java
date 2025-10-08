package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.DialogInterface;

/* loaded from: classes8.dex */
public class l implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.webview.model.d1 f175115d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f175116e;

    public l(r rVar, com.tencent.mm.plugin.webview.model.d1 d1Var, int i16) {
        this.f175115d = d1Var;
        this.f175116e = i16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.webview.JSVerifyHelper", "showDlgForJSVerify click cancel", null);
        com.tencent.mm.plugin.webview.model.d1 d1Var = this.f175115d;
        d1Var.f172789f.b(m.RET_REJECT, "cancel", null, this.f175116e, d1Var.K().f398439d.f399330d);
    }
}
