package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class p0 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.webview.model.n0 f172394d;

    /* renamed from: e */
    public final /* synthetic */ String f172395e;

    /* renamed from: f */
    public final /* synthetic */ q5 f172396f;

    public p0(q0 q0Var, com.tencent.mm.plugin.webview.model.n0 n0Var, String str, q5 q5Var) {
        this.f172394d = n0Var;
        this.f172395e = str;
        this.f172396f = q5Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        com.tencent.mm.plugin.webview.modeltools.z.Ia().h(this.f172394d);
        com.tencent.mm.plugin.webview.modeltools.z.Ia().d(this.f172395e);
        this.f172396f.a("downloadImage:fail", null);
    }
}
