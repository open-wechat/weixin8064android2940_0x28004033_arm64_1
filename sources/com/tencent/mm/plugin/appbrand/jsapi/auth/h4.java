package com.tencent.mm.plugin.appbrand.jsapi.auth;

import com.tencent.mm.plugin.appbrand.jsapi.oe;

/* loaded from: classes8.dex */
public final class h4 implements w {

    /* renamed from: d */
    public final j4 f75105d;

    /* renamed from: e */
    public final oe f75106e;

    /* renamed from: f */
    public final o0 f75107f;

    /* renamed from: g */
    public String f75108g;

    /* renamed from: h */
    public String f75109h;

    /* renamed from: i */
    public int f75110i;

    public h4(j4 apiInstance, oe invokeContext, o0 profileContext) {
        kotlin.jvm.internal.o.g(apiInstance, "apiInstance");
        kotlin.jvm.internal.o.g(invokeContext, "invokeContext");
        kotlin.jvm.internal.o.g(profileContext, "profileContext");
        this.f75105d = apiInstance;
        this.f75106e = invokeContext;
        this.f75107f = profileContext;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final wq4.is3 a(boolean r8) {
        /*
            r7 = this;
            wq4.is3 r0 = new wq4.is3
            r0.<init>()
            com.tencent.mm.plugin.appbrand.jsapi.oe r1 = r7.f75106e
            com.tencent.mm.plugin.appbrand.jsapi.l r2 = r1.f77595b
            java.lang.String r2 = r2.getAppId()
            java.lang.String r3 = "getAppId(...)"
            kotlin.jvm.internal.o.f(r2, r3)
            r0.f401843d = r2
            java.lang.String r2 = r7.f75108g
            java.lang.String r3 = "cgiRequestJsData"
            r4 = 0
            if (r2 == 0) goto L86
            com.tencent.mm.protobuf.g r2 = com.tencent.mm.protobuf.g.c(r2)
            r0.f401844e = r2
            int r2 = r7.f75110i
            r0.f401847h = r2
            wq4.j17 r2 = new wq4.j17
            r2.<init>()
            com.tencent.mm.plugin.appbrand.jsapi.l r1 = r1.f77595b
            r7.f(r2, r1)
            r0.f401848i = r2
            java.lang.String r2 = "<this>"
            kotlin.jvm.internal.o.g(r1, r2)
            boolean r5 = r1 instanceof com.tencent.mm.plugin.appbrand.jsapi.c0
            if (r5 == 0) goto L57
            r5 = r1
            com.tencent.mm.plugin.appbrand.jsapi.c0 r5 = (com.tencent.mm.plugin.appbrand.jsapi.c0) r5
            com.tencent.mm.plugin.appbrand.AppBrandRuntime r6 = r5.getRuntime()
            boolean r6 = r6 instanceof ge.n
            if (r6 == 0) goto L57
            com.tencent.mm.plugin.appbrand.AppBrandRuntime r5 = r5.getRuntime()
            java.lang.String r6 = "null cannot be cast to non-null type com.tencent.luggage.sdk.runtime.AppBrandRuntimeLU"
            kotlin.jvm.internal.o.e(r5, r6)
            ge.n r5 = (ge.n) r5
            com.tencent.luggage.sdk.config.AppBrandInitConfigLU r5 = r5.a0()
            java.lang.String r5 = r5.f28806v
            goto L58
        L57:
            r5 = r4
        L58:
            r0.f401850n = r5
            if (r8 != 0) goto L85
            java.lang.String r8 = r7.f75108g
            if (r8 == 0) goto L81
            kotlin.jvm.internal.o.g(r1, r2)
            boolean r2 = r1 instanceof com.tencent.mm.plugin.appbrand.jsapi.c0
            if (r2 == 0) goto L7d
            com.tencent.mm.plugin.appbrand.jsapi.c0 r1 = (com.tencent.mm.plugin.appbrand.jsapi.c0) r1     // Catch: org.json.JSONException -> L7d
            com.tencent.mm.plugin.appbrand.AppBrandRuntime r1 = r1.getRuntime()     // Catch: org.json.JSONException -> L7d
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: org.json.JSONException -> L7d
            r2.<init>(r8)     // Catch: org.json.JSONException -> L7d
            java.lang.String r8 = "api_name"
            java.lang.String r8 = r2.optString(r8)     // Catch: org.json.JSONException -> L7d
            boolean r8 = r1.x0(r8)     // Catch: org.json.JSONException -> L7d
            goto L7e
        L7d:
            r8 = 0
        L7e:
            r0.f401853q = r8
            goto L85
        L81:
            kotlin.jvm.internal.o.o(r3)
            throw r4
        L85:
            return r0
        L86:
            kotlin.jvm.internal.o.o(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.jsapi.auth.h4.a(boolean):wq4.is3");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h4)) {
            return false;
        }
        h4 h4Var = (h4) obj;
        return kotlin.jvm.internal.o.b(this.f75105d, h4Var.f75105d) && kotlin.jvm.internal.o.b(this.f75106e, h4Var.f75106e) && kotlin.jvm.internal.o.b(this.f75107f, h4Var.f75107f);
    }

    public int hashCode() {
        return (((this.f75105d.hashCode() * 31) + this.f75106e.hashCode()) * 31) + this.f75107f.hashCode();
    }

    public String toString() {
        return "InvokeActionSharedContext(apiInstance=" + this.f75105d + ", invokeContext=" + this.f75106e + ", profileContext=" + this.f75107f + ')';
    }
}
