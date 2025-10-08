package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class m4 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f175154d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f175155e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f175156f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175157g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ y0 f175158h;

    public m4(y0 y0Var, String str, String str2, String str3, gj4.y2 y2Var) {
        this.f175158h = y0Var;
        this.f175154d = str;
        this.f175155e = str2;
        this.f175156f = str3;
        this.f175157g = y2Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14217, this.f175154d, 6, this.f175155e, this.f175156f, 3);
        dialogInterface.dismiss();
        this.f175158h.j5(this.f175157g, "add_download_task_straight:fail_network_not_wifi", null);
    }
}
