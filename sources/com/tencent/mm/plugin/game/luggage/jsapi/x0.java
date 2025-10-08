package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;

/* loaded from: classes6.dex */
public class x0 extends com.tencent.mm.plugin.webview.luggage.jsapi.s5 {
    @Override // zc.c
    public String b() {
        return "getWePkgAuthResult";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0066  */
    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e(zc.b r12) {
        /*
            r11 = this;
            java.lang.String r0 = "MicroMsg.JsApiGetWePkgAuthResult"
            java.lang.String r1 = "invoke"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            zc.d r1 = r12.f443391a
            r3 = r1
            com.tencent.mm.plugin.game.luggage.page.x0 r3 = (com.tencent.mm.plugin.game.luggage.page.x0) r3
            boolean r3 = r3.Q
            if (r3 == 0) goto L1c
            java.lang.String r1 = "gettingA8Key"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            java.lang.String r0 = "auth_result_not_return"
            r12.c(r0, r2)
            return
        L1c:
            r0 = r1
            com.tencent.mm.plugin.game.luggage.page.x0 r0 = (com.tencent.mm.plugin.game.luggage.page.x0) r0
            java.lang.String r0 = r0.P
            com.tencent.mm.plugin.game.luggage.page.x0 r1 = (com.tencent.mm.plugin.game.luggage.page.x0) r1
            boolean r1 = r1.C1
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            r4 = 0
            r5 = 1
            if (r3 == 0) goto L66
            java.lang.String r3 = com.tencent.mm.plugin.game.luggage.h0.f131149a
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.K0(r3)
            java.lang.String r6 = "MicroMsg.LuggageGameUinKeyHolder"
            if (r3 == 0) goto L3e
            java.lang.String r3 = "fullUrl is null"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r3, r2)
        L3c:
            r3 = r4
            goto L60
        L3e:
            int r3 = com.tencent.mm.plugin.game.commlib.i.q()
            if (r3 > 0) goto L45
            goto L3c
        L45:
            long r7 = java.lang.System.currentTimeMillis()
            r9 = 1000(0x3e8, double:4.94E-321)
            long r7 = r7 / r9
            long r9 = com.tencent.mm.plugin.game.luggage.h0.f131150b
            long r7 = r7 - r9
            int r3 = com.tencent.mm.plugin.game.commlib.i.q()
            long r9 = (long) r3
            int r3 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r3 <= 0) goto L5f
            java.lang.String r3 = "updateTime bigger that one hour"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r3, r2)
            goto L3c
        L5f:
            r3 = r5
        L60:
            if (r3 == 0) goto L66
            java.lang.String r0 = com.tencent.mm.plugin.game.luggage.h0.f131149a
            r3 = r5
            goto L67
        L66:
            r3 = r4
        L67:
            boolean r6 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r6 == 0) goto L73
            java.lang.String r0 = "full_url_empty"
            r12.c(r0, r2)
            goto La0
        L73:
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            java.lang.String r6 = "set_cookie"
            if (r1 == 0) goto L85
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            r2.put(r6, r1)
            goto L8c
        L85:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            r2.put(r6, r1)
        L8c:
            if (r3 == 0) goto L98
            java.lang.String r1 = "used_cache_uinkey"
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)
            r2.put(r1, r3)
        L98:
            java.lang.String r1 = "full_url"
            r2.put(r1, r0)
            r12.d(r2)
        La0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.luggage.jsapi.x0.e(zc.b):void");
    }
}
