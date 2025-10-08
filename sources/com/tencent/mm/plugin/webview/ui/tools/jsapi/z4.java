package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class z4 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gl.p3 f175505d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f175506e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f175507f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175508g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ y0 f175509h;

    public z4(y0 y0Var, gl.p3 p3Var, String str, String str2, gj4.y2 y2Var) {
        this.f175509h = y0Var;
        this.f175505d = p3Var;
        this.f175506e = str;
        this.f175507f = str2;
        this.f175508g = y2Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14217, this.f175505d.field_appId, 6, this.f175506e, this.f175507f, 3);
        dialogInterface.dismiss();
        this.f175509h.j5(this.f175508g, "doResumeDownloadTask:fail_network_not_wifi", null);
    }
}
