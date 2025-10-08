package com.tencent.mm.plugin.appbrand.jsapi.pay;

/* loaded from: classes8.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.c0 f77773d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f77774e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r0 f77775f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var, String str, r0 r0Var) {
        super(0);
        this.f77773d = c0Var;
        this.f77774e = str;
        this.f77775f = r0Var;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.plugin.appbrand.w0 w0VarD;
        com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var = this.f77773d;
        if (c0Var.getAppId() != null && ((w0VarD = com.tencent.mm.plugin.appbrand.x0.d(c0Var.getAppId())) == com.tencent.mm.plugin.appbrand.w0.CLOSE || w0VarD == com.tencent.mm.plugin.appbrand.w0.BACK)) {
            StringBuilder sb6 = new StringBuilder();
            String str = this.f77774e;
            sb6.append(str);
            sb6.append(" onBackground stopListen");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiReportCrossPlatformPay", sb6.toString(), null);
            r0.C(this.f77775f, c0Var, str);
        }
        return oh5.f0.f319900a;
    }
}
