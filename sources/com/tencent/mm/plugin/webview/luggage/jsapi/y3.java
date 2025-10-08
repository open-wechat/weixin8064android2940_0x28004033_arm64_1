package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class y3 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f172490d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q5 f172491e;

    public y3(w3 w3Var, String str, q5 q5Var) {
        this.f172490d = str;
        this.f172491e = q5Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        ((c30.i) ((d30.z) bv4.n0.c(d30.z.class))).Ba(this.f172490d);
        this.f172491e.a("cancel", null);
    }
}
