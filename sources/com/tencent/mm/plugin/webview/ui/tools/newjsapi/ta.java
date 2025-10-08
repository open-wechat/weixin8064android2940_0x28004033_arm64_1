package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

/* loaded from: classes.dex */
public final class ta extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final ta f176411d = new ta();

    /* JADX WARN: Removed duplicated region for block: B:25:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0076 A[Catch: Exception -> 0x007b, TRY_LEAVE, TryCatch #2 {Exception -> 0x007b, blocks: (B:19:0x005e, B:21:0x006a, B:27:0x0076), top: B:40:0x005e }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0095  */
    @Override // gj4.q2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(gj4.j r10, gj4.y2 r11) {
        /*
            r9 = this;
            java.lang.String r0 = "env"
            kotlin.jvm.internal.o.g(r10, r0)
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.o.g(r11, r0)
            java.lang.String r0 = "MicroMsg.JsApiSetPageTitle"
            android.os.Bundle r1 = new android.os.Bundle
            r2 = 2
            r1.<init>(r2)
            java.util.Map r2 = r11.f247333a
            java.lang.String r3 = "title"
            java.lang.Object r2 = r2.get(r3)
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r3 = "set_page_title_text"
            r1.putString(r3, r2)
            java.lang.String r2 = ""
            r3 = 0
            java.util.Map r4 = r11.f247333a     // Catch: java.lang.Exception -> L50
            java.lang.String r5 = "wxcolor"
            java.lang.Object r4 = r4.get(r5)     // Catch: java.lang.Exception -> L50
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Exception -> L50
            java.lang.String r4 = com.tencent.mm.pluginsdk.ui.tools.z8.e(r4)     // Catch: java.lang.Exception -> L50
            if (r4 != 0) goto L38
            r4 = r2
        L38:
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.K0(r4)     // Catch: java.lang.Exception -> L4e
            if (r5 == 0) goto L5b
            java.util.Map r5 = r11.f247333a     // Catch: java.lang.Exception -> L4e
            java.lang.String r6 = "color"
            java.lang.Object r5 = r5.get(r6)     // Catch: java.lang.Exception -> L4e
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Exception -> L4e
            if (r5 != 0) goto L4b
            goto L4c
        L4b:
            r2 = r5
        L4c:
            r4 = r2
            goto L5b
        L4e:
            r2 = move-exception
            goto L54
        L50:
            r4 = move-exception
            r8 = r4
            r4 = r2
            r2 = r8
        L54:
            java.lang.String r2 = r2.getMessage()
            com.tencent.mm.sdk.platformtools.m2.e(r0, r2, r3)
        L5b:
            r2 = 1
            r5 = 1065353216(0x3f800000, float:1.0)
            java.util.Map r6 = r11.f247333a     // Catch: java.lang.Exception -> L7b
            java.lang.String r7 = "alpha"
            java.lang.Object r6 = r6.get(r7)     // Catch: java.lang.Exception -> L7b
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Exception -> L7b
            if (r6 == 0) goto L73
            boolean r7 = wk5.n0.K(r6)     // Catch: java.lang.Exception -> L7b
            if (r7 == 0) goto L71
            goto L73
        L71:
            r7 = 0
            goto L74
        L73:
            r7 = r2
        L74:
            if (r7 != 0) goto L83
            float r5 = com.tencent.mm.sdk.platformtools.x8.K(r6, r5)     // Catch: java.lang.Exception -> L7b
            goto L83
        L7b:
            r6 = move-exception
            java.lang.String r6 = r6.getMessage()
            com.tencent.mm.sdk.platformtools.m2.e(r0, r6, r3)
        L83:
            java.lang.String r0 = "set_page_title_color"
            r1.putString(r0, r4)
            java.lang.String r0 = "set_page_title_alpha"
            r1.putFloat(r0, r5)
            com.tencent.mm.plugin.webview.stub.z0 r0 = r10.b()
            if (r0 == 0) goto L9a
            r4 = 43
            r0.f1(r4, r1)
        L9a:
            java.lang.String r11 = r11.f247558c
            java.lang.String r0 = "setPageTitle:ok"
            gj4.g r10 = r10.f247399d
            r10.c(r11, r0, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.newjsapi.ta.a(gj4.j, gj4.y2):boolean");
    }

    @Override // gj4.q2
    public int b() {
        return 113;
    }

    @Override // gj4.q2
    public String c() {
        return "setPageTitle";
    }
}
