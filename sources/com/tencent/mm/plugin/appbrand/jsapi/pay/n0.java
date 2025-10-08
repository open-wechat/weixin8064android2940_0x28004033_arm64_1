package com.tencent.mm.plugin.appbrand.jsapi.pay;

/* loaded from: classes8.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f77767d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r0 f77768e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.c0 f77769f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(String str, r0 r0Var, com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var) {
        super(0);
        this.f77767d = str;
        this.f77768e = r0Var;
        this.f77769f = c0Var;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder();
        String str = this.f77767d;
        sb6.append(str);
        sb6.append(" onDestroy stopListen");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiReportCrossPlatformPay", sb6.toString(), null);
        r0.C(this.f77768e, this.f77769f, str);
        return oh5.f0.f319900a;
    }
}
