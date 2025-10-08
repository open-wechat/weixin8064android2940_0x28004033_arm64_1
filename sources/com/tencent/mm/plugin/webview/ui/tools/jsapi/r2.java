package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class r2 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.webview.model.i1 f175244d;

    public r2(y0 y0Var, com.tencent.mm.plugin.webview.model.i1 i1Var) {
        this.f175244d = i1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f175244d);
    }
}
