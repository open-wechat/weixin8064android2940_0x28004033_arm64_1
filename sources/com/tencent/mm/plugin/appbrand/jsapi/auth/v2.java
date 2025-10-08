package com.tencent.mm.plugin.appbrand.jsapi.auth;

/* loaded from: classes8.dex */
public final class v2 implements e65.e {

    /* renamed from: a */
    public final /* synthetic */ o f75294a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f75295b;

    /* renamed from: c */
    public final /* synthetic */ int f75296c;

    /* renamed from: d */
    public final /* synthetic */ w2 f75297d;

    public v2(o oVar, com.tencent.mm.plugin.appbrand.y yVar, int i16, w2 w2Var) {
        this.f75294a = oVar;
        this.f75295b = yVar;
        this.f75296c = i16;
        this.f75297d = w2Var;
    }

    @Override // e65.e
    public final void a(Object obj) {
        o oVar = this.f75294a;
        if (oVar != null) {
            oVar.a();
        }
        StringBuilder sb6 = new StringBuilder("onInterrupt, appId[");
        com.tencent.mm.plugin.appbrand.y yVar = this.f75295b;
        sb6.append(yVar.getAppId());
        sb6.append("], callbackId[");
        int i16 = this.f75296c;
        sb6.append(i16);
        sb6.append("], e[");
        sb6.append(obj != null ? obj.toString() : null);
        sb6.append(']');
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.WXA.JsApiLoginLU", sb6.toString(), null);
        if (obj instanceof s) {
            return;
        }
        boolean z16 = obj instanceof p;
        w2 w2Var = this.f75297d;
        if (z16) {
            yVar.a(i16, w2Var.o("fail " + ((p) obj).getMessage()));
        } else if (obj instanceof Throwable) {
            yVar.a(i16, w2Var.o("fail " + ((Throwable) obj).getMessage()));
        } else {
            if (obj == null) {
                yVar.a(i16, w2Var.o("fail:internal error"));
                return;
            }
            yVar.a(i16, w2Var.o("fail " + obj));
        }
    }
}
