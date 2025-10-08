package ik4;

/* loaded from: classes6.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f270672d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f270673e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f270674f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f270675g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f270676h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(String str, x xVar, int i16, int i17, String str2) {
        super(0);
        this.f270672d = str;
        this.f270673e = xVar;
        this.f270674f = i16;
        this.f270675g = i17;
        this.f270676h = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000e  */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() throws org.json.JSONException {
        /*
            r7 = this;
            r0 = 0
            java.lang.String r1 = r7.f270672d
            if (r1 == 0) goto Le
            boolean r2 = wk5.n0.K(r1)
            r3 = 1
            r2 = r2 ^ r3
            if (r2 != r3) goto Le
            goto Lf
        Le:
            r3 = r0
        Lf:
            ik4.x r2 = r7.f270673e
            if (r3 == 0) goto L1d
            org.json.JSONObject r3 = r2.g()
            java.lang.String r4 = "json"
            r3.put(r4, r1)
            goto L21
        L1d:
            org.json.JSONObject r3 = r2.f()
        L21:
            java.lang.String r1 = "requestType"
            int r4 = r7.f270674f
            r3.put(r1, r4)
            java.lang.String r1 = "isCacheData"
            int r4 = r7.f270675g
            r3.put(r1, r4)
            java.lang.String r1 = "requestId"
            java.lang.String r4 = r7.f270676h
            r3.put(r1, r4)
            vh4.c r1 = r2.f381850a
            if (r1 == 0) goto L7f
            com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView r1 = r1.getWebView()
            if (r1 == 0) goto L7f
            java.lang.String r2 = r3.toString()
            java.lang.String r3 = "toString(...)"
            kotlin.jvm.internal.o.f(r2, r3)
            java.lang.String r3 = "MicroMsg.WebSearch.WebSearchJSApiNotifier"
            java.lang.String r4 = "onTeachSearchDataReady"
            java.lang.String r5 = "notifyJsEvent %s %s"
            java.lang.Object[] r6 = new java.lang.Object[]{r4, r2}     // Catch: java.lang.Exception -> L77
            com.tencent.mm.sdk.platformtools.m2.j(r3, r5, r6)     // Catch: java.lang.Exception -> L77
            java.lang.String r5 = "javascript:window['%s'] && %s(%s)"
            java.lang.Object[] r2 = new java.lang.Object[]{r4, r4, r2}     // Catch: java.lang.Exception -> L77
            r4 = 3
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r4)     // Catch: java.lang.Exception -> L77
            java.lang.String r2 = java.lang.String.format(r5, r2)     // Catch: java.lang.Exception -> L77
            java.lang.String r4 = "format(...)"
            kotlin.jvm.internal.o.f(r2, r4)     // Catch: java.lang.Exception -> L77
            vh4.h0 r4 = new vh4.h0     // Catch: java.lang.Exception -> L77
            r4.<init>(r1, r2)     // Catch: java.lang.Exception -> L77
            ah0.v.V(r4)     // Catch: java.lang.Exception -> L77
            goto L7f
        L77:
            r1 = move-exception
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.String r2 = "notifyJsEvent"
            com.tencent.mm.sdk.platformtools.m2.n(r3, r1, r2, r0)
        L7f:
            oh5.f0 r0 = oh5.f0.f319900a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ik4.s.invoke():java.lang.Object");
    }
}
