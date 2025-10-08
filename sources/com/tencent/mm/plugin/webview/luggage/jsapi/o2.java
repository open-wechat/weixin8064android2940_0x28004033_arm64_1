package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;

/* loaded from: classes.dex */
public class o2 extends s5 {
    @Override // zc.c
    public String b() {
        return "openCustomWebview";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, q5 q5Var) {
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004f  */
    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e(zc.b r11) {
        /*
            r10 = this;
            java.lang.String r0 = "MicroMsg.JsApiOpenCustomWebView"
            java.lang.String r1 = "invokeInOwn"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            vc.g r1 = r11.f443392b
            org.json.JSONObject r1 = r1.f380908c
            java.lang.String r3 = "url"
            java.lang.String r8 = r1.optString(r3)
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r8)
            if (r1 == 0) goto L1f
            java.lang.String r0 = "invalid_url"
            r11.c(r0, r2)
            return
        L1f:
            java.lang.String r1 = "url: %s"
            java.lang.Object[] r2 = new java.lang.Object[]{r8}
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            vc.g r0 = r11.f443392b
            org.json.JSONObject r0 = r0.f380908c
            java.lang.String r1 = "orientation"
            java.lang.String r0 = r0.optString(r1)
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            r2 = 0
            if (r1 != 0) goto L4f
            java.lang.String r1 = "horizontal"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L44
            r0 = r2
            goto L50
        L44:
            java.lang.String r1 = "vertical"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L4f
            r0 = 1
            goto L50
        L4f:
            r0 = -1
        L50:
            vc.g r1 = r11.f443392b
            org.json.JSONObject r1 = r1.f380908c
            java.lang.String r3 = "fullscreen"
            boolean r1 = r1.optBoolean(r3)
            vc.g r3 = r11.f443392b
            org.json.JSONObject r3 = r3.f380908c
            java.lang.String r4 = "finish_recent_webview"
            java.lang.String r3 = r3.optString(r4)
            java.lang.String r4 = "1"
            boolean r6 = r3.equals(r4)
            vc.g r3 = r11.f443392b
            org.json.JSONObject r3 = r3.f380908c
            java.lang.String r5 = "disable_swipe_back"
            java.lang.String r3 = r3.optString(r5)
            boolean r3 = r3.equals(r4)
            vc.g r4 = r11.f443392b
            org.json.JSONObject r4 = r4.f380908c
            java.lang.String r7 = "username"
            java.lang.String r4 = r4.optString(r7)
            android.os.Bundle r9 = new android.os.Bundle
            r9.<init>()
            java.lang.String r7 = "rawUrl"
            r9.putString(r7, r8)
            java.lang.String r7 = "screen_orientation"
            r9.putInt(r7, r0)
            java.lang.String r0 = "show_full_screen"
            r9.putBoolean(r0, r1)
            r9.putBoolean(r5, r3)
            java.lang.String r0 = "shortcut_user_name"
            r9.putString(r0, r4)
            vc.g r0 = r11.f443392b
            org.json.JSONObject r0 = r0.f380908c
            java.lang.String r1 = "gameAppid"
            java.lang.String r0 = r0.optString(r1)
            if (r0 != 0) goto Laf
            java.lang.String r0 = ""
        Laf:
            java.lang.String r1 = "game_hv_menu_appid"
            r9.putString(r1, r0)
            zc.d r0 = r11.f443391a
            com.tencent.mm.plugin.webview.luggage.e0 r0 = (com.tencent.mm.plugin.webview.luggage.e0) r0
            android.os.Bundle r0 = r0.f443453n
            java.lang.String r1 = "from_find_more_friend"
            boolean r0 = r0.getBoolean(r1, r2)
            r9.putBoolean(r1, r0)
            com.tencent.mm.plugin.webview.luggage.jsapi.n2 r0 = new com.tencent.mm.plugin.webview.luggage.jsapi.n2
            r4 = r0
            r5 = r10
            r7 = r11
            r4.<init>(r5, r6, r7, r8, r9)
            com.tencent.mm.sdk.platformtools.x3.h(r0)
            r11.a()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.luggage.jsapi.o2.e(zc.b):void");
    }
}
