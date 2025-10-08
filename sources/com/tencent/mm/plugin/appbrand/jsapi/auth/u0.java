package com.tencent.mm.plugin.appbrand.jsapi.auth;

/* loaded from: classes8.dex */
public class u0 implements b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v0 f75280a;

    public u0(v0 v0Var) {
        this.f75280a = v0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.b0
    public void a(String str) {
        v0 v0Var = this.f75280a;
        v0Var.f75293a.C = str;
        StringBuilder sb6 = new StringBuilder(" userHeadIconPath=");
        String str2 = v0Var.f75293a.C;
        if (str2 == null) {
            str2 = "";
        }
        sb6.append(str2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiAuthorize", sb6.toString(), null);
        v0Var.f75293a.c();
    }
}
