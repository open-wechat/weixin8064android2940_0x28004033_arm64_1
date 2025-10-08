package com.tencent.mm.plugin.webview.ui.tools.jsapi;

/* loaded from: classes.dex */
public final class s0 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final s0 f175262d = new s0();

    /* JADX WARN: Removed duplicated region for block: B:24:0x0061  */
    @Override // gj4.q2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(gj4.j r9, gj4.y2 r10) {
        /*
            r8 = this;
            java.lang.String r0 = "env"
            kotlin.jvm.internal.o.g(r9, r0)
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.o.g(r10, r0)
            java.util.Map r0 = r10.f247333a
            java.lang.String r1 = "appId"
            java.lang.Object r0 = r0.get(r1)
            r1 = 0
            if (r0 == 0) goto L1a
            java.lang.String r0 = r0.toString()
            goto L1b
        L1a:
            r0 = r1
        L1b:
            yb0.m2 r2 = r9.a()
            if (r2 == 0) goto L26
            java.lang.String r2 = r2.i()
            goto L27
        L26:
            r2 = r1
        L27:
            java.lang.String r3 = ""
            if (r2 != 0) goto L2c
            r2 = r3
        L2c:
            r4 = 0
            r5 = 1
            if (r0 == 0) goto L39
            int r6 = r0.length()
            if (r6 != 0) goto L37
            goto L39
        L37:
            r6 = r4
            goto L3a
        L39:
            r6 = r5
        L3a:
            if (r6 != 0) goto L61
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "appid="
            r6.<init>(r7)
            r6.append(r0)
            java.lang.String r6 = r6.toString()
            boolean r4 = wk5.n0.y(r2, r6, r4)
            if (r4 == 0) goto L61
            java.lang.Class<com.tencent.mm.plugin.appbrand.service.q4> r1 = com.tencent.mm.plugin.appbrand.service.q4.class
            bv4.m r1 = bv4.n0.c(r1)
            com.tencent.mm.plugin.appbrand.service.q4 r1 = (com.tencent.mm.plugin.appbrand.service.q4) r1
            com.tencent.mm.plugin.webview.ui.tools.jsapi.r0 r2 = new com.tencent.mm.plugin.webview.ui.tools.jsapi.r0
            r2.<init>(r9, r10)
            r1.L9(r0, r2)
            goto La2
        L61:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r6 = "handleMsg with invalid params, rawUrl:"
            r4.<init>(r6)
            r4.append(r2)
            java.lang.String r2 = ", wxaAppId:"
            r4.append(r2)
            r4.append(r0)
            java.lang.String r2 = ", binderId:"
            r4.append(r2)
            yb0.m2 r2 = r9.a()
            if (r2 == 0) goto L85
            com.tencent.mm.plugin.webview.core.q0 r2 = (com.tencent.mm.plugin.webview.core.q0) r2
            int r2 = r2.V()
            goto L86
        L85:
            r2 = -1
        L86:
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            java.lang.String r4 = "MicroMsg.WebView.JsApiRebaseWxappPubLibAndRestart"
            com.tencent.mm.sdk.platformtools.m2.e(r4, r2, r1)
            java.lang.String r10 = r10.f247558c
            if (r0 != 0) goto L97
            r0 = r3
        L97:
            java.lang.String r2 = "rebaseWxappPubLibAndRestart:fail invalid appId:"
            java.lang.String r0 = r2.concat(r0)
            gj4.g r9 = r9.f247399d
            r9.c(r10, r0, r1)
        La2:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.s0.a(gj4.j, gj4.y2):boolean");
    }

    @Override // gj4.q2
    public int b() {
        return y71.i.CTRL_INDEX;
    }

    @Override // gj4.q2
    public String c() {
        return "rebaseWxappPubLibAndRestart";
    }
}
