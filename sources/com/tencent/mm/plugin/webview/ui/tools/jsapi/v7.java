package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class v7 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.webview.model.z0 f175375d;

    public v7(y0 y0Var, com.tencent.mm.plugin.webview.model.z0 z0Var) {
        this.f175375d = z0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f175375d);
    }
}
