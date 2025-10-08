package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.content.DialogInterface;

/* loaded from: classes8.dex */
public class m2 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n2 f77082d;

    public m2(n2 n2Var) {
        this.f77082d = n2Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseImage", "cancel when select source from", null);
        com.tencent.mm.plugin.appbrand.i6.a(this.f77082d.f77093d.getAppId()).f73910f = false;
        n2 n2Var = this.f77082d;
        n2Var.f77093d.a(n2Var.f77095f, n2Var.f77097h.o("cancel"));
    }
}
