package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

/* loaded from: classes.dex */
public final class f7 implements pp2.m4 {

    /* renamed from: a */
    public final /* synthetic */ g7 f175970a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f175971b;

    public f7(g7 g7Var, com.tencent.mm.ipcinvoker.r rVar) {
        this.f175970a = g7Var;
        this.f175971b = rVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0063  */
    @Override // pp2.m4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(java.lang.Object r7) throws org.json.JSONException {
        /*
            r6 = this;
            java.lang.String r0 = "MicroMsg.JsApiOpenFinderView"
            java.lang.String r1 = "onCallback callbackReportReadInfo"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            com.tencent.mm.plugin.webview.ui.tools.newjsapi.g7 r1 = r6.f175970a
            r1.getClass()
            boolean r1 = r7 instanceof oh5.l
            if (r1 == 0) goto L14
            oh5.l r7 = (oh5.l) r7
            goto L15
        L14:
            r7 = r2
        L15:
            if (r7 == 0) goto L63
            java.lang.Object r1 = r7.f319907d
            boolean r3 = r1 instanceof java.lang.Integer
            if (r3 == 0) goto L20
            java.lang.Integer r1 = (java.lang.Integer) r1
            goto L21
        L20:
            r1 = r2
        L21:
            r3 = 0
            if (r1 == 0) goto L29
            int r1 = r1.intValue()
            goto L2a
        L29:
            r1 = r3
        L2a:
            java.lang.Object r7 = r7.f319908e
            boolean r4 = r7 instanceof java.lang.String
            if (r4 == 0) goto L33
            java.lang.String r7 = (java.lang.String) r7
            goto L34
        L33:
            r7 = r2
        L34:
            if (r7 != 0) goto L38
            java.lang.String r7 = ""
        L38:
            org.json.JSONObject r4 = new org.json.JSONObject
            r4.<init>()
            java.lang.String r5 = "retCode"
            r4.put(r5, r1)     // Catch: java.lang.Exception -> L48
            java.lang.String r1 = "feed_read_info"
            r4.put(r1, r7)     // Catch: java.lang.Exception -> L48
            goto L50
        L48:
            r7 = move-exception
            java.lang.String r1 = "openFinderView exception"
            java.lang.Object[] r3 = new java.lang.Object[r3]
            com.tencent.mm.sdk.platformtools.m2.n(r0, r7, r1, r3)
        L50:
            com.tencent.mm.ipcinvoker.r r7 = r6.f175971b
            if (r7 == 0) goto L63
            com.tencent.mm.ipcinvoker.type.IPCString r1 = new com.tencent.mm.ipcinvoker.type.IPCString
            java.lang.String r3 = r4.toString()
            r1.<init>(r3)
            r7.a(r1)
            oh5.f0 r7 = oh5.f0.f319900a
            goto L64
        L63:
            r7 = r2
        L64:
            if (r7 != 0) goto L6b
            java.lang.String r7 = "callbackReportReadInfo null"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r7, r2)
        L6b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.newjsapi.f7.a(java.lang.Object):void");
    }
}
