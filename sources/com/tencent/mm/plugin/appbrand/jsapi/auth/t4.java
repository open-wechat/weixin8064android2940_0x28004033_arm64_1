package com.tencent.mm.plugin.appbrand.jsapi.auth;

/* loaded from: classes8.dex */
public final class t4 implements e65.e {

    /* renamed from: a */
    public final /* synthetic */ o f75275a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f75276b;

    /* renamed from: c */
    public final /* synthetic */ int f75277c;

    /* renamed from: d */
    public final /* synthetic */ u4 f75278d;

    public t4(o oVar, com.tencent.mm.plugin.appbrand.y yVar, int i16, u4 u4Var) {
        this.f75275a = oVar;
        this.f75276b = yVar;
        this.f75277c = i16;
        this.f75278d = u4Var;
    }

    @Override // e65.e
    public final void a(Object obj) {
        o oVar = this.f75275a;
        if (oVar != null) {
            oVar.a();
        }
        StringBuilder sb6 = new StringBuilder("onInterrupt, appId[");
        com.tencent.mm.plugin.appbrand.y yVar = this.f75276b;
        sb6.append(yVar.getAppId());
        sb6.append("], callbackId[");
        int i16 = this.f75277c;
        sb6.append(i16);
        sb6.append("], e[");
        sb6.append(obj != null ? obj.toString() : null);
        sb6.append(']');
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.WXA.JsApiOperateWXDataLU", sb6.toString(), null);
        if (obj instanceof s) {
            return;
        }
        boolean z16 = obj instanceof p;
        u4 u4Var = this.f75278d;
        if (z16) {
            yVar.a(i16, u4Var.o("fail " + ((p) obj).getMessage()));
        } else if (obj instanceof Throwable) {
            yVar.a(i16, u4Var.o("fail " + ((Throwable) obj).getMessage()));
        } else {
            if (obj == null) {
                yVar.a(i16, u4Var.o("fail:internal error"));
                return;
            }
            yVar.a(i16, u4Var.o("fail " + obj));
        }
    }
}
