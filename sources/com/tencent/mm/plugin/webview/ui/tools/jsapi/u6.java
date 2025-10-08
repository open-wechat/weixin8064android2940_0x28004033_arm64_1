package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class u6 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.webview.model.n0 f175331d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f175332e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175333f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y0 f175334g;

    public u6(y0 y0Var, com.tencent.mm.plugin.webview.model.n0 n0Var, String str, gj4.y2 y2Var) {
        this.f175334g = y0Var;
        this.f175331d = n0Var;
        this.f175332e = str;
        this.f175333f = y2Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        com.tencent.mm.plugin.webview.modeltools.z.Ia().h(this.f175331d);
        com.tencent.mm.plugin.webview.modeltools.z.Ia().e(this.f175332e);
        this.f175334g.j5(this.f175333f, "uploadVoice:fail", null);
    }
}
