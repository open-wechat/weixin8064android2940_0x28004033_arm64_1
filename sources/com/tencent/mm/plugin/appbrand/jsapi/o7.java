package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class o7 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.t8 f77586d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f77587e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u7 f77588f;

    public o7(u7 u7Var, com.tencent.mm.plugin.appbrand.t8 t8Var, int i16) {
        this.f77588f = u7Var;
        this.f77586d = t8Var;
        this.f77587e = i16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLaunchApplicationDirectly", "fail:user canceled install", null);
        u7 u7Var = this.f77588f;
        u7Var.getClass();
        com.tencent.mm.plugin.appbrand.t8 t8Var = this.f77586d;
        com.tencent.mm.sdk.platformtools.x3.h(new m7(u7Var, t8Var));
        t8Var.a(this.f77587e, u7Var.o("fail:user canceled install"));
    }
}
