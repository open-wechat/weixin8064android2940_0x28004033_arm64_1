package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class f6 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.webview.model.n0 f174992d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f174993e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f174994f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f174995g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ y0 f174996h;

    public f6(y0 y0Var, com.tencent.mm.plugin.webview.model.n0 n0Var, String str, gj4.y2 y2Var, String str2) {
        this.f174996h = y0Var;
        this.f174992d = n0Var;
        this.f174993e = str;
        this.f174994f = y2Var;
        this.f174995g = str2;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        com.tencent.mm.plugin.webview.modeltools.z.Ia().h(this.f174992d);
        com.tencent.mm.plugin.webview.modeltools.z.Ia().e(this.f174993e);
        y0 y0Var = this.f174996h;
        y0.I3(y0Var);
        y0Var.j5(this.f174994f, this.f174995g + ":cancel", null);
    }
}
