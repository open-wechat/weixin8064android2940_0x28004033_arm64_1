package com.tencent.mm.plugin.appbrand.jsapi;

/* loaded from: classes.dex */
public final class a5 extends f {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "closeDirectGameCoverViewContainer";

    /* JADX WARN: Removed duplicated region for block: B:12:0x0016  */
    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l r5, org.json.JSONObject r6, int r7) throws org.json.JSONException {
        /*
            r4 = this;
            com.tencent.mm.plugin.appbrand.t8 r5 = (com.tencent.mm.plugin.appbrand.t8) r5
            if (r5 != 0) goto L5
            goto L5c
        L5:
            if (r6 != 0) goto L8
            goto L5c
        L8:
            com.tencent.mm.plugin.appbrand.AppBrandRuntime r6 = r5.getRuntime()
            if (r6 == 0) goto L16
            boolean r0 = r6.r0()
            r1 = 1
            if (r0 != r1) goto L16
            goto L17
        L16:
            r1 = 0
        L17:
            java.lang.String r0 = "JsApiCloseDirectGameCoverViewContainer"
            r2 = 0
            if (r1 != 0) goto L4f
            java.lang.String r6 = "invoke: not direct game"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r6, r2)
            boolean r6 = android.text.TextUtils.isEmpty(r2)
            if (r6 == 0) goto L29
            java.lang.String r2 = "fail:internal error"
        L29:
            if (r2 != 0) goto L2d
            java.lang.String r2 = ""
        L2d:
            java.lang.String r6 = com.tencent.mm.sdk.platformtools.z.f182616a
            org.json.JSONObject r6 = new org.json.JSONObject
            r6.<init>()
            java.lang.String r0 = "errno"
            r1 = 4
            r6.put(r0, r1)     // Catch: java.lang.Exception -> L3b
            goto L47
        L3b:
            r0 = move-exception
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "MicroMsg.AppBrandJsApi"
            java.lang.String r3 = "makeReturnJson with JSONObject, put errno, e=%s"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r3, r0)
        L47:
            java.lang.String r6 = r4.u(r2, r6)
            r5.a(r7, r6)
            goto L5c
        L4f:
            java.lang.String r1 = "invoke"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            com.tencent.mm.plugin.appbrand.jsapi.z4 r0 = new com.tencent.mm.plugin.appbrand.jsapi.z4
            r0.<init>(r6, r5, r7, r4)
            r6.g1(r0)
        L5c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.jsapi.a5.A(com.tencent.mm.plugin.appbrand.jsapi.l, org.json.JSONObject, int):void");
    }
}
