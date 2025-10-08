package com.tencent.mm.plugin.appbrand.profile;

/* loaded from: classes6.dex */
public final class h extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "takeScreenshotForProfile";

    /* renamed from: g, reason: collision with root package name */
    public static final f f82586g = new f(null);

    /* JADX WARN: Removed duplicated region for block: B:7:0x0028  */
    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l r6, org.json.JSONObject r7, int r8) throws org.json.JSONException {
        /*
            r5 = this;
            com.tencent.mm.plugin.appbrand.y r6 = (com.tencent.mm.plugin.appbrand.y) r6
            java.lang.String r0 = "env"
            kotlin.jvm.internal.o.g(r6, r0)
            java.lang.String r0 = "data"
            kotlin.jvm.internal.o.g(r7, r0)
            com.tencent.mm.plugin.appbrand.AppBrandRuntime r7 = r6.getRuntime()
            boolean r7 = r7 instanceof ge.n
            r0 = 0
            if (r7 == 0) goto L28
            com.tencent.mm.plugin.appbrand.AppBrandRuntime r7 = r6.getRuntime()
            java.lang.String r1 = "null cannot be cast to non-null type com.tencent.luggage.sdk.runtime.AppBrandRuntimeLU"
            kotlin.jvm.internal.o.e(r7, r1)
            ge.n r7 = (ge.n) r7
            boolean r7 = r7.N1()
            if (r7 == 0) goto L28
            r7 = 1
            goto L29
        L28:
            r7 = r0
        L29:
            r1 = 0
            if (r7 != 0) goto L33
            int r2 = jc1.l.f279089a
            if (r2 == 0) goto L33
            r3 = 3
            if (r2 != r3) goto L93
        L33:
            com.tencent.mm.plugin.appbrand.profile.g r2 = new com.tencent.mm.plugin.appbrand.profile.g     // Catch: java.lang.Exception -> L89
            r2.<init>(r6)     // Catch: java.lang.Exception -> L89
            java.lang.Thread r3 = java.lang.Thread.currentThread()     // Catch: java.lang.Exception -> L89
            android.os.Looper r4 = android.os.Looper.getMainLooper()     // Catch: java.lang.Exception -> L89
            java.lang.Thread r4 = r4.getThread()     // Catch: java.lang.Exception -> L89
            if (r3 != r4) goto L4b
            java.lang.Object r2 = r2.call()     // Catch: java.lang.Exception -> L89
            goto L57
        L4b:
            rd5.u0 r3 = rd5.t0.f344539d     // Catch: java.lang.Exception -> L89
            rd5.t0 r3 = (rd5.t0) r3     // Catch: java.lang.Exception -> L89
            de5.c r2 = r3.C(r2)     // Catch: java.lang.Exception -> L89
            java.lang.Object r2 = r2.get()     // Catch: java.lang.Exception -> L89
        L57:
            android.graphics.Bitmap r2 = (android.graphics.Bitmap) r2     // Catch: java.lang.Exception -> L89
            if (r2 == 0) goto L93
            int r3 = jc1.l.f279089a     // Catch: java.lang.Exception -> L89
            com.tencent.mm.plugin.appbrand.AppBrandRuntime r3 = r6.getRuntime()     // Catch: java.lang.Exception -> L89
            com.tencent.mm.plugin.appbrand.t8 r3 = r3.g0()     // Catch: java.lang.Exception -> L89
            int r3 = r3.hashCode()     // Catch: java.lang.Exception -> L89
            java.lang.String r3 = java.lang.String.valueOf(r3)     // Catch: java.lang.Exception -> L89
            com.tencent.mm.plugin.appbrand.profile.f r4 = com.tencent.mm.plugin.appbrand.profile.h.f82586g     // Catch: java.lang.Exception -> L89
            java.lang.String r7 = r4.a(r2, r7)     // Catch: java.lang.Exception -> L89
            boolean r2 = jc1.l.f279090b     // Catch: java.lang.Exception -> L89
            if (r2 == 0) goto L93
            java.util.HashMap r2 = jc1.l.f279091c     // Catch: java.lang.Exception -> L89
            java.lang.Object r2 = r2.get(r3)     // Catch: java.lang.Exception -> L89
            jc1.b r2 = (jc1.b) r2     // Catch: java.lang.Exception -> L89
            if (r2 == 0) goto L93
            double r3 = jc1.l.a()     // Catch: java.lang.Exception -> L89
            r2.b(r7, r3)     // Catch: java.lang.Exception -> L89
            goto L93
        L89:
            r7 = move-exception
            java.lang.String r7 = r7.toString()
            java.lang.String r2 = "MicroMsg.JsApiTakeScreenshotForProfile"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r7, r1)
        L93:
            boolean r7 = android.text.TextUtils.isEmpty(r1)
            if (r7 == 0) goto L9c
            java.lang.String r1 = "ok"
        L9c:
            if (r1 != 0) goto La0
            java.lang.String r1 = ""
        La0:
            java.lang.String r7 = com.tencent.mm.sdk.platformtools.z.f182616a
            org.json.JSONObject r7 = new org.json.JSONObject
            r7.<init>()
            java.lang.String r2 = "errno"
            r7.put(r2, r0)     // Catch: java.lang.Exception -> Lad
            goto Lb9
        Lad:
            r0 = move-exception
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r2 = "MicroMsg.AppBrandJsApi"
            java.lang.String r3 = "makeReturnJson with JSONObject, put errno, e=%s"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r3, r0)
        Lb9:
            java.lang.String r7 = r5.u(r1, r7)
            r6.a(r8, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.profile.h.A(com.tencent.mm.plugin.appbrand.jsapi.l, org.json.JSONObject, int):void");
    }
}
