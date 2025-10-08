package com.tencent.mm.plugin.game.luggage.jsapi;

import java.util.Map;

/* loaded from: classes6.dex */
public class b1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f131184d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Map f131185e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ zc.b f131186f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c1 f131187g;

    public b1(c1 c1Var, String str, Map map, zc.b bVar) {
        this.f131187g = c1Var;
        this.f131184d = str;
        this.f131185e = map;
        this.f131186f = bVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c2  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() throws org.json.JSONException {
        /*
            r13 = this;
            com.tencent.mm.plugin.game.luggage.jsapi.c1 r0 = r13.f131187g
            java.lang.String r1 = r13.f131184d
            java.util.Map r2 = r13.f131185e
            r0.getClass()
            com.tencent.mm.plugin.wepkg.model.WepkgVersion r0 = com.tencent.mm.plugin.wepkg.model.o0.e(r1)
            java.lang.String r1 = "data"
            r3 = 0
            java.lang.String r4 = "MicroMsg.JsApiGetWepkgFileInfo"
            if (r0 == 0) goto Lb1
            java.lang.String r5 = r0.f178161g
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.K0(r5)
            if (r5 == 0) goto L1e
            goto Lb1
        L1e:
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            java.lang.String r6 = "version"
            java.lang.String r7 = r0.f178160f     // Catch: org.json.JSONException -> La2
            r5.put(r6, r7)     // Catch: org.json.JSONException -> La2
            com.tencent.mm.vfs.r6 r6 = new com.tencent.mm.vfs.r6     // Catch: org.json.JSONException -> La2
            java.lang.String r0 = r0.f178161g     // Catch: org.json.JSONException -> La2
            r6.<init>(r0)     // Catch: org.json.JSONException -> La2
            boolean r0 = r6.m()     // Catch: org.json.JSONException -> La2
            if (r0 != 0) goto L3a
            goto Lb7
        L3a:
            com.tencent.mm.plugin.wepkg.model.o r0 = new com.tencent.mm.plugin.wepkg.model.o     // Catch: org.json.JSONException -> La2
            r0.<init>(r6)     // Catch: org.json.JSONException -> La2
            wq4.ru6 r6 = r0.f178234e     // Catch: org.json.JSONException -> La2
            if (r6 != 0) goto L44
            goto Lb7
        L44:
            java.util.LinkedList r7 = r6.f409310d     // Catch: org.json.JSONException -> La2
            if (r7 == 0) goto Lb8
            org.json.JSONArray r7 = new org.json.JSONArray     // Catch: org.json.JSONException -> La2
            r7.<init>()     // Catch: org.json.JSONException -> La2
            java.util.LinkedList r6 = r6.f409310d     // Catch: org.json.JSONException -> La2
            java.util.Iterator r6 = r6.iterator()     // Catch: org.json.JSONException -> La2
        L53:
            boolean r8 = r6.hasNext()     // Catch: org.json.JSONException -> La2
            if (r8 == 0) goto L9c
            java.lang.Object r8 = r6.next()     // Catch: org.json.JSONException -> La2
            wq4.zn0 r8 = (wq4.zn0) r8     // Catch: org.json.JSONException -> La2
            java.util.Set r9 = r2.keySet()     // Catch: org.json.JSONException -> La2
            java.lang.String r10 = r8.f416236d     // Catch: org.json.JSONException -> La2
            boolean r9 = r9.contains(r10)     // Catch: org.json.JSONException -> La2
            if (r9 == 0) goto L53
            java.lang.String r9 = r8.f416236d     // Catch: org.json.JSONException -> La2
            java.lang.Object r9 = r2.get(r9)     // Catch: org.json.JSONException -> La2
            java.lang.String r9 = (java.lang.String) r9     // Catch: org.json.JSONException -> La2
            org.json.JSONObject r10 = new org.json.JSONObject     // Catch: org.json.JSONException -> La2
            r10.<init>()     // Catch: org.json.JSONException -> La2
            java.lang.String r11 = "rid"
            java.lang.String r12 = r8.f416236d     // Catch: org.json.JSONException -> La2
            r10.put(r11, r12)     // Catch: org.json.JSONException -> La2
            java.lang.String r11 = "size"
            int r12 = r8.f416238f     // Catch: org.json.JSONException -> La2
            r10.put(r11, r12)     // Catch: org.json.JSONException -> La2
            java.lang.String r11 = "mimeType"
            java.lang.String r12 = r8.f416239g     // Catch: org.json.JSONException -> La2
            r10.put(r11, r12)     // Catch: org.json.JSONException -> La2
            java.lang.String r8 = r8.f416236d     // Catch: org.json.JSONException -> La2
            java.lang.String r8 = r0.d(r8, r9)     // Catch: org.json.JSONException -> La2
            r10.put(r1, r8)     // Catch: org.json.JSONException -> La2
            r7.put(r10)     // Catch: org.json.JSONException -> La2
            goto L53
        L9c:
            java.lang.String r0 = "fileList"
            r5.put(r0, r7)     // Catch: org.json.JSONException -> La2
            goto Lb8
        La2:
            r0 = move-exception
            java.lang.String r0 = r0.getMessage()
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r2 = "errMsg:%s"
            com.tencent.mm.sdk.platformtools.m2.e(r4, r2, r0)
            goto Lb8
        Lb1:
            java.lang.String r0 = "wepkgVersion not exists or pkgPath is empty"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r0, r3)
        Lb7:
            r5 = r3
        Lb8:
            if (r5 != 0) goto Lc2
            zc.b r0 = r13.f131186f
            java.lang.String r1 = "fail"
            r0.c(r1, r3)
            return
        Lc2:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            r0.put(r1, r5)     // Catch: org.json.JSONException -> Lca
        Lca:
            zc.b r1 = r13.f131186f
            r1.e(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.luggage.jsapi.b1.run():void");
    }
}
