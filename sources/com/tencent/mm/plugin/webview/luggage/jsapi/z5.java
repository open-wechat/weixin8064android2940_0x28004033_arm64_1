package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.DialogInterface;

/* loaded from: classes12.dex */
public class z5 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.webview.model.n0 f172510d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f172511e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f6 f172512f;

    public z5(com.tencent.mm.plugin.webview.model.n0 n0Var, String str, f6 f6Var) {
        this.f172510d = n0Var;
        this.f172511e = str;
        this.f172512f = f6Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        com.tencent.mm.plugin.webview.modeltools.z.Ia().h(this.f172510d);
        com.tencent.mm.plugin.webview.modeltools.z.Ia().e(this.f172511e);
        this.f172512f.a(false, "", "");
    }
}
