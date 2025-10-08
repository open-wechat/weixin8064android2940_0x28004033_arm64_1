package com.tencent.mm.plugin.appbrand.jsapi;

/* loaded from: classes15.dex */
public class h7 implements s7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k7 f76501a;

    public h7(k7 k7Var) {
        this.f76501a = k7Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.s7
    public void a(boolean z16, boolean z17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLaunchApplicationDirectly", "onLaunchAppCallback(launchRet : %s, launchSuccess : %s)", Boolean.valueOf(z16), Boolean.valueOf(z17));
        k7 k7Var = this.f76501a;
        l7 l7Var = k7Var.f76561g;
        u7 u7Var = l7Var.f76587l;
        u7Var.getClass();
        com.tencent.mm.sdk.platformtools.x3.h(new m7(u7Var, l7Var.f76576a));
        l7 l7Var2 = k7Var.f76561g;
        if (z16) {
            l7Var2.f76576a.a(l7Var2.f76577b, l7Var2.f76587l.o("ok"));
        } else {
            l7Var2.f76576a.a(l7Var2.f76577b, l7Var2.f76587l.o("fail:scheme launch fail"));
        }
    }
}
