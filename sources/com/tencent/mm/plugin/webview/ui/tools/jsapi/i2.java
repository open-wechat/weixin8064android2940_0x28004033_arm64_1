package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class i2 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f175068d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175069e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y0 f175070f;

    public i2(y0 y0Var, String str, gj4.y2 y2Var) {
        this.f175070f = y0Var;
        this.f175068d = str;
        this.f175069e = y2Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        ((c30.i) ((d30.z) bv4.n0.c(d30.z.class))).Ba(this.f175068d);
        this.f175070f.j5(this.f175069e, "send_service_app_msg:fail", null);
    }
}
