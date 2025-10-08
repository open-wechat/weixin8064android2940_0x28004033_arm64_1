package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class g1 extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.plugin.wepkg.event.c f131234e;

    @Override // zc.c
    public String b() {
        return "getWepkgFileList";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetWepkgFileList", "invokeInMM", null);
        JSONObject jSONObjectE = com.tencent.mm.plugin.webview.luggage.util.g.e(str);
        if (jSONObjectE == null) {
            q5Var.a("invalid_params", null);
            return;
        }
        String strOptString = jSONObjectE.optString("wepkgId");
        int iOptInt = jSONObjectE.optInt("loadType", 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetWepkgFileList", "wepkgId:[%s] loadType:[%d]", strOptString, Integer.valueOf(iOptInt));
        if (x8.K0(strOptString)) {
            q5Var.a("null_data", null);
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).g(new d1(this, strOptString, iOptInt, q5Var));
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0096 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final org.json.JSONObject f(java.lang.String r10) {
        /*
            r9 = this;
            java.lang.String r0 = "size"
            com.tencent.mm.plugin.wepkg.model.WepkgVersion r10 = com.tencent.mm.plugin.wepkg.model.o0.e(r10)
            r1 = 0
            java.lang.String r2 = "MicroMsg.JsApiGetWepkgFileList"
            if (r10 == 0) goto L8d
            java.lang.String r3 = r10.f178161g
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.K0(r3)
            if (r3 == 0) goto L16
            goto L8d
        L16:
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            java.lang.String r4 = "version"
            java.lang.String r5 = r10.f178160f     // Catch: java.lang.Exception -> L7e
            r3.put(r4, r5)     // Catch: java.lang.Exception -> L7e
            int r4 = r10.f178169r     // Catch: java.lang.Exception -> L7e
            r3.put(r0, r4)     // Catch: java.lang.Exception -> L7e
            com.tencent.mm.vfs.r6 r4 = new com.tencent.mm.vfs.r6     // Catch: java.lang.Exception -> L7e
            java.lang.String r10 = r10.f178161g     // Catch: java.lang.Exception -> L7e
            r4.<init>(r10)     // Catch: java.lang.Exception -> L7e
            boolean r10 = r4.m()     // Catch: java.lang.Exception -> L7e
            if (r10 != 0) goto L36
        L35:
            goto L93
        L36:
            com.tencent.mm.plugin.wepkg.model.o r10 = new com.tencent.mm.plugin.wepkg.model.o     // Catch: java.lang.Exception -> L7e
            r10.<init>(r4)     // Catch: java.lang.Exception -> L7e
            wq4.ru6 r10 = r10.f178234e     // Catch: java.lang.Exception -> L7e
            if (r10 != 0) goto L40
            goto L35
        L40:
            java.util.LinkedList r4 = r10.f409310d     // Catch: java.lang.Exception -> L7e
            if (r4 == 0) goto L94
            org.json.JSONArray r4 = new org.json.JSONArray     // Catch: java.lang.Exception -> L7e
            r4.<init>()     // Catch: java.lang.Exception -> L7e
            java.util.LinkedList r10 = r10.f409310d     // Catch: java.lang.Exception -> L7e
            java.util.Iterator r10 = r10.iterator()     // Catch: java.lang.Exception -> L7e
        L4f:
            boolean r5 = r10.hasNext()     // Catch: java.lang.Exception -> L7e
            if (r5 == 0) goto L78
            java.lang.Object r5 = r10.next()     // Catch: java.lang.Exception -> L7e
            wq4.zn0 r5 = (wq4.zn0) r5     // Catch: java.lang.Exception -> L7e
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: java.lang.Exception -> L7e
            r6.<init>()     // Catch: java.lang.Exception -> L7e
            java.lang.String r7 = "rid"
            java.lang.String r8 = r5.f416236d     // Catch: java.lang.Exception -> L7e
            r6.put(r7, r8)     // Catch: java.lang.Exception -> L7e
            int r7 = r5.f416238f     // Catch: java.lang.Exception -> L7e
            r6.put(r0, r7)     // Catch: java.lang.Exception -> L7e
            java.lang.String r7 = "mimeType"
            java.lang.String r5 = r5.f416239g     // Catch: java.lang.Exception -> L7e
            r6.put(r7, r5)     // Catch: java.lang.Exception -> L7e
            r4.put(r6)     // Catch: java.lang.Exception -> L7e
            goto L4f
        L78:
            java.lang.String r10 = "fileList"
            r3.put(r10, r4)     // Catch: java.lang.Exception -> L7e
            goto L94
        L7e:
            r10 = move-exception
            java.lang.String r10 = r10.getMessage()
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            java.lang.String r0 = "errMsg:%s"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r0, r10)
            goto L93
        L8d:
            java.lang.String r10 = "wepkgVersion not exists or pkgPath is empty"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r10, r1)
        L93:
            r3 = r1
        L94:
            if (r3 != 0) goto L97
            return r1
        L97:
            org.json.JSONObject r10 = new org.json.JSONObject
            r10.<init>()
            java.lang.String r0 = "data"
            r10.put(r0, r3)     // Catch: org.json.JSONException -> La1
        La1:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.luggage.jsapi.g1.f(java.lang.String):org.json.JSONObject");
    }
}
