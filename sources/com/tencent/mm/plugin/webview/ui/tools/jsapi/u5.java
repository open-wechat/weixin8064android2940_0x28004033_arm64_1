package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class u5 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.webview.model.n0 f175327d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f175328e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175329f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y0 f175330g;

    public u5(y0 y0Var, com.tencent.mm.plugin.webview.model.n0 n0Var, String str, gj4.y2 y2Var) {
        this.f175330g = y0Var;
        this.f175327d = n0Var;
        this.f175328e = str;
        this.f175329f = y2Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        com.tencent.mm.plugin.webview.modeltools.z.Ia().h(this.f175327d);
        com.tencent.mm.plugin.webview.modeltools.z.Ia().d(this.f175328e);
        this.f175330g.j5(this.f175329f, "downloadImage:fail", null);
    }
}
