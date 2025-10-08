package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class x7 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.webview.model.z0 f175418d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.u0 f175419e;

    public x7(y0 y0Var, com.tencent.mm.plugin.webview.model.z0 z0Var, com.tencent.mm.modelbase.u0 u0Var) {
        this.f175418d = z0Var;
        this.f175419e = u0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f175418d);
        rg0.j1.d().s(1393, this.f175419e);
    }
}
