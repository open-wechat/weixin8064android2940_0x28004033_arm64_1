package com.tencent.mm.plugin.appbrand.jsapi.appdownload;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes15.dex */
public class w0 implements d1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z0 f74513a;

    public w0(z0 z0Var) {
        this.f74513a = z0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.appdownload.d1
    public void a(boolean z16, boolean z17) {
        m2.j("MicroMsg.JsApiLaunchApplicationForNative", "onLaunchAppCallback(launchRet : %s, launchSuccess : %s)", Boolean.valueOf(z16), Boolean.valueOf(z17));
        z0 z0Var = this.f74513a;
        if (z16) {
            a1 a1Var = z0Var.f74523g;
            a1Var.f74469a.a(a1Var.f74470b, a1Var.f74478j.o("ok"));
        } else {
            a1 a1Var2 = z0Var.f74523g;
            a1Var2.f74469a.a(a1Var2.f74470b, a1Var2.f74478j.o("fail:scheme launch fail"));
        }
    }
}
