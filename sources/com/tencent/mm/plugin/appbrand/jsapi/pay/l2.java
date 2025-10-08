package com.tencent.mm.plugin.appbrand.jsapi.pay;

/* loaded from: classes10.dex */
public final class l2 implements mq4.m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f77757a;

    public l2(com.tencent.mm.ipcinvoker.r rVar) {
        this.f77757a = rVar;
    }

    @Override // mq4.m
    public final void onSessionId(String str) {
        if (str == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiReportCrossPlatformPay", "onSessionId is null", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiReportCrossPlatformPay", "onSessionId: ".concat(str), null);
        com.tencent.mm.ipcinvoker.r rVar = this.f77757a;
        if (rVar != null) {
            rVar.a(new JsApiReportCrossPlatformPayResponse(str));
        }
    }
}
