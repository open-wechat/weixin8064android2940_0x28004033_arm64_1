package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class a6 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.webview.model.n0 f174858d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f174859e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f174860f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f174861g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ y0 f174862h;

    public a6(y0 y0Var, com.tencent.mm.plugin.webview.model.n0 n0Var, String str, gj4.y2 y2Var, String str2) {
        this.f174862h = y0Var;
        this.f174858d = n0Var;
        this.f174859e = str;
        this.f174860f = y2Var;
        this.f174861g = str2;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        com.tencent.mm.plugin.webview.modeltools.z.Ia().h(this.f174858d);
        com.tencent.mm.plugin.webview.modeltools.z.Ia().e(this.f174859e);
        this.f174862h.j5(this.f174860f, this.f174861g + ":fail", null);
    }
}
