package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class j implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f172317d;

    /* renamed from: e */
    public final /* synthetic */ String f172318e;

    /* renamed from: f */
    public final /* synthetic */ String f172319f;

    /* renamed from: g */
    public final /* synthetic */ q5 f172320g;

    public j(l lVar, String str, String str2, String str3, q5 q5Var) {
        this.f172317d = str;
        this.f172318e = str2;
        this.f172319f = str3;
        this.f172320g = q5Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14217, this.f172317d, 6, this.f172318e, this.f172319f, 3);
        dialogInterface.dismiss();
        this.f172320g.a("network_not_wifi", null);
    }
}
