package com.tencent.mm.plugin.appbrand.jsapi.emoji;

import com.tencent.mm.plugin.appbrand.ipc.v;

/* loaded from: classes8.dex */
class e extends v {
    private e() {
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0086  */
    @Override // com.tencent.mm.plugin.appbrand.ipc.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void handleRequest(com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest r11) {
        /*
            r10 = this;
            java.lang.String r0 = ""
            com.tencent.mm.plugin.appbrand.jsapi.emoji.JsApiOpenSingleStickerView$OpenEmojiSinglePageResult r3 = new com.tencent.mm.plugin.appbrand.jsapi.emoji.JsApiOpenSingleStickerView$OpenEmojiSinglePageResult
            r3.<init>()
            boolean r1 = r11 instanceof com.tencent.mm.plugin.appbrand.jsapi.emoji.JsApiOpenSingleStickerView$OpenEmojiSinglePageRequest
            r2 = 0
            java.lang.String r4 = "MicroMsg.JsApiOpenSingleStickerView"
            r5 = 0
            if (r1 != 0) goto L1a
            java.lang.String r11 = "handleRequest, request not instance of OpenEmojiSinglePageRequest, finishProcess"
            com.tencent.mm.sdk.platformtools.m2.s(r4, r11, r2)
            r3.f76081d = r5
            r10.finishProcess(r3)
            return
        L1a:
            rg0.m r1 = rg0.j1.b()
            boolean r1 = r1.n()
            if (r1 != 0) goto L2f
            java.lang.String r11 = "handleRequest, MMKernel.account().hasLogin() is false, finishProcess"
            com.tencent.mm.sdk.platformtools.m2.e(r4, r11, r2)
            r3.f76081d = r5
            r10.finishProcess(r3)
            return
        L2f:
            com.tencent.mm.plugin.appbrand.jsapi.emoji.JsApiOpenSingleStickerView$OpenEmojiSinglePageRequest r11 = (com.tencent.mm.plugin.appbrand.jsapi.emoji.JsApiOpenSingleStickerView$OpenEmojiSinglePageRequest) r11
            java.lang.String r11 = r11.f76080d
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L51
            r1.<init>(r11)     // Catch: org.json.JSONException -> L51
            java.lang.String r11 = "md5"
            java.lang.String r11 = r1.optString(r11)     // Catch: org.json.JSONException -> L51
            java.lang.String r6 = "emojiInfoBuf"
            java.lang.String r6 = r1.optString(r6)     // Catch: org.json.JSONException -> L4e
            java.lang.String r7 = "showEntry"
            boolean r0 = r1.optBoolean(r7)     // Catch: org.json.JSONException -> L4c
            r8 = r0
            goto L5a
        L4c:
            r1 = move-exception
            goto L54
        L4e:
            r1 = move-exception
            r6 = r0
            goto L54
        L51:
            r1 = move-exception
            r11 = r0
            r6 = r11
        L54:
            java.lang.Object[] r7 = new java.lang.Object[r5]
            com.tencent.mm.sdk.platformtools.m2.n(r4, r1, r0, r7)
            r8 = r5
        L5a:
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r11)
            if (r0 == 0) goto L71
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r6)
            if (r0 == 0) goto L71
            java.lang.String r11 = "md5 or emojiInfoBuf is empty, finishProcess"
            com.tencent.mm.sdk.platformtools.m2.e(r4, r11, r2)
            r3.f76081d = r5
            r10.finishProcess(r3)
            return
        L71:
            java.lang.Class<com.tencent.mm.feature.emoji.api.o6> r0 = com.tencent.mm.feature.emoji.api.o6.class
            bv4.m r0 = bv4.n0.c(r0)
            com.tencent.mm.feature.emoji.api.o6 r0 = (com.tencent.mm.feature.emoji.api.o6) r0
            if (r0 != 0) goto L86
            java.lang.String r11 = "service is empty, finishProcess"
            com.tencent.mm.sdk.platformtools.m2.e(r4, r11, r2)
            r3.f76081d = r5
            r10.finishProcess(r3)
            return
        L86:
            r7 = 1000042(0xf426a, float:1.401357E-39)
            com.tencent.mm.plugin.appbrand.jsapi.emoji.d r9 = new com.tencent.mm.plugin.appbrand.jsapi.emoji.d
            r1 = r9
            r2 = r10
            r4 = r0
            r5 = r11
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            com.tencent.mm.sdk.platformtools.x3.h(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.jsapi.emoji.e.handleRequest(com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest):void");
    }
}
