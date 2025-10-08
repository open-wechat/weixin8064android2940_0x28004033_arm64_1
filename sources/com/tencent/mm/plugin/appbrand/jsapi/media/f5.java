package com.tencent.mm.plugin.appbrand.jsapi.media;

/* loaded from: classes4.dex */
public final class f5 implements e65.e {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f76955a;

    /* renamed from: b */
    public final /* synthetic */ int f76956b;

    /* renamed from: c */
    public final /* synthetic */ g5 f76957c;

    public f5(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, g5 g5Var) {
        this.f76955a = lVar;
        this.f76956b = i16;
        this.f76957c = g5Var;
    }

    @Override // e65.e
    public final void a(Object obj) {
        boolean z16 = obj instanceof Exception;
        g5 g5Var = this.f76957c;
        int i16 = this.f76956b;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f76955a;
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.JsApiChooseVideoNew", "choose pipeline onInterrupt(" + obj + ')', null);
            lVar.a(i16, g5Var.o("fail:internal error"));
            return;
        }
        String message = ((Exception) obj).getMessage();
        if (message == null) {
            message = "";
        }
        if (!wk5.i0.w(message, "fail", false)) {
            message = "fail ".concat(message);
        }
        lVar.a(i16, g5Var.o(message));
    }
}
