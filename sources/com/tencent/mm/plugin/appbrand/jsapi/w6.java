package com.tencent.mm.plugin.appbrand.jsapi;

/* loaded from: classes15.dex */
public class w6 implements d7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z6 f78786a;

    public w6(z6 z6Var) {
        this.f78786a = z6Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.d7
    public void a(boolean z16, boolean z17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLaunchApplication", "onLaunchAppCallback(launchRet : %s, launchSuccess : %s)", Boolean.valueOf(z16), Boolean.valueOf(z17));
        z6 z6Var = this.f78786a;
        if (z16) {
            a7 a7Var = z6Var.f79033g;
            a7Var.f74276a.a(a7Var.f74277b, a7Var.f74285j.o("ok"));
        } else {
            a7 a7Var2 = z6Var.f79033g;
            a7Var2.f74276a.a(a7Var2.f74277b, a7Var2.f74285j.o("fail:scheme launch fail"));
        }
    }
}
