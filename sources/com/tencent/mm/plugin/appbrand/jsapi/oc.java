package com.tencent.mm.plugin.appbrand.jsapi;

/* loaded from: classes.dex */
public final class oc extends f {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "setReportGameExtraInfo";

    /* JADX WARN: Removed duplicated region for block: B:20:0x0023  */
    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l r7, org.json.JSONObject r8, int r9) throws org.json.JSONException {
        /*
            r6 = this;
            com.tencent.mm.plugin.appbrand.t8 r7 = (com.tencent.mm.plugin.appbrand.t8) r7
            r0 = 1
            r1 = 0
            if (r7 != 0) goto L8
            r2 = r0
            goto L9
        L8:
            r2 = r1
        L9:
            r3 = 0
            if (r2 != 0) goto L67
            if (r8 != 0) goto L10
            r2 = r0
            goto L11
        L10:
            r2 = r1
        L11:
            if (r2 == 0) goto L14
            goto L67
        L14:
            java.lang.String r2 = ""
            java.lang.String r4 = "platformInfo"
            if (r8 == 0) goto L23
            boolean r5 = r8.has(r4)     // Catch: java.lang.Exception -> L21
            if (r5 != r0) goto L23
            goto L24
        L21:
            r8 = move-exception
            goto L2b
        L23:
            r0 = r1
        L24:
            if (r0 == 0) goto L34
            java.lang.String r3 = r8.getString(r4)     // Catch: java.lang.Exception -> L21
            goto L34
        L2b:
            java.lang.String r0 = "safeGetString"
            java.lang.Object[] r8 = new java.lang.Object[]{r8}
            com.tencent.mm.sdk.platformtools.m2.m(r0, r2, r8)
        L34:
            if (r3 != 0) goto L37
            goto L38
        L37:
            r2 = r3
        L38:
            com.tencent.mm.plugin.appbrand.AppBrandRuntime r8 = r7.getRuntime()
            if (r8 == 0) goto L5d
            com.tencent.mm.plugin.appbrand.AppBrandRuntime r8 = r7.getRuntime()
            boolean r8 = r8 instanceof com.tencent.mm.plugin.appbrand.k6
            if (r8 == 0) goto L5d
            com.tencent.mm.plugin.appbrand.AppBrandRuntime r8 = r7.getRuntime()
            java.lang.String r0 = "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.AppBrandRuntimeWC"
            kotlin.jvm.internal.o.e(r8, r0)
            com.tencent.mm.plugin.appbrand.k6 r8 = (com.tencent.mm.plugin.appbrand.k6) r8
            r8.f79153a2 = r2
            java.lang.String r8 = "ok"
            java.lang.String r8 = r6.o(r8)
            r7.a(r9, r8)
            goto L6e
        L5d:
            java.lang.String r8 = "fail: no right service"
            java.lang.String r8 = r6.o(r8)
            r7.a(r9, r8)
            goto L6e
        L67:
            java.lang.String r7 = "MicroMsg.AppBrand.JsApiSetReportGameExtraInfo"
            java.lang.String r8 = "service or data null"
            com.tencent.mm.sdk.platformtools.m2.e(r7, r8, r3)
        L6e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.jsapi.oc.A(com.tencent.mm.plugin.appbrand.jsapi.l, org.json.JSONObject, int):void");
    }
}
