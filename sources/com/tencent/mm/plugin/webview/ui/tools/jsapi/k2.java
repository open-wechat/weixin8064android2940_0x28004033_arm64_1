package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class k2 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f175104d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0 f175105e;

    public k2(y0 y0Var, String str) {
        this.f175105e = y0Var;
        this.f175104d = str;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        ((c30.i) ((d30.z) bv4.n0.c(d30.z.class))).Ba(this.f175104d);
        y0 y0Var = this.f175105e;
        y0Var.j5(y0Var.f175433e, "send_app_msg:cancel", null);
    }
}
