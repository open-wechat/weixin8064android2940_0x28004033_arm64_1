package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;

/* loaded from: classes.dex */
public class i4 extends s5 {
    @Override // zc.c
    public String b() {
        return "setScreenOrientation";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, q5 q5Var) {
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e(zc.b r5) {
        /*
            r4 = this;
            java.lang.String r0 = "MicroMsg.JsApiSetScreenOrientation"
            java.lang.String r1 = "invoke"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            vc.g r1 = r5.f443392b
            org.json.JSONObject r1 = r1.f380908c
            java.lang.String r3 = "orientation"
            java.lang.String r1 = r1.optString(r3)
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.K0(r1)
            if (r3 == 0) goto L23
            java.lang.String r1 = "data is null"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r1, r2)
            java.lang.String r0 = "invalid_data"
            r5.c(r0, r2)
            return
        L23:
            java.lang.String r0 = "horizontal"
            boolean r0 = r1.equals(r0)
            r2 = 0
            if (r0 == 0) goto L2d
            goto L58
        L2d:
            java.lang.String r0 = "vertical"
            boolean r0 = r1.equals(r0)
            r3 = 1
            if (r0 == 0) goto L39
        L37:
            r2 = r3
            goto L58
        L39:
            java.lang.String r0 = "sensor"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L44
            r2 = 4
            goto L58
        L44:
            java.lang.String r0 = "horizontal_unforced"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L4d
            goto L58
        L4d:
            java.lang.String r0 = "vertical_unforced"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L57
            goto L37
        L57:
            r2 = -1
        L58:
            zc.d r0 = r5.f443391a
            com.tencent.mm.plugin.webview.luggage.e0 r0 = (com.tencent.mm.plugin.webview.luggage.e0) r0
            android.os.Bundle r1 = r0.f443453n
            java.lang.String r3 = "screen_orientation"
            r1.putInt(r3, r2)
            r0.l()
            r5.a()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.luggage.jsapi.i4.e(zc.b):void");
    }
}
