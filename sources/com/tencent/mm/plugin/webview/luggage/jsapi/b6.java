package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.DialogInterface;

/* loaded from: classes12.dex */
public class b6 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.webview.model.n0 f172243d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f172244e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f6 f172245f;

    public b6(com.tencent.mm.plugin.webview.model.n0 n0Var, String str, f6 f6Var) {
        this.f172243d = n0Var;
        this.f172244e = str;
        this.f172245f = f6Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        com.tencent.mm.plugin.webview.modeltools.z.Ia().h(this.f172243d);
        com.tencent.mm.plugin.webview.modeltools.z.Ia().e(this.f172244e);
        this.f172245f.a(false, "", "");
    }
}
