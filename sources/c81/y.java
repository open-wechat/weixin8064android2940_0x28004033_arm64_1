package c81;

/* loaded from: classes6.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f20814d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f20815e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v0 f20816f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(String str, String str2, v0 v0Var) {
        super(0);
        this.f20814d = str;
        this.f20815e = str2;
        this.f20816f = v0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0058  */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() {
        /*
            r12 = this;
            java.lang.String r0 = r12.f20814d
            java.lang.String r1 = "#"
            r2 = 0
            r3 = 0
            r4 = 6
            r5 = 0
            int r0 = wk5.n0.I(r0, r1, r2, r3, r4, r5)
            if (r0 < 0) goto L58
            r0 = 0
            r1 = 1
            java.lang.String r2 = r12.f20815e
            if (r2 == 0) goto L1d
            int r3 = r2.length()
            if (r3 != 0) goto L1b
            goto L1d
        L1b:
            r3 = r0
            goto L1e
        L1d:
            r3 = r1
        L1e:
            if (r3 != 0) goto L58
            java.lang.String r3 = "#wechat_redirect"
            r4 = 2
            r5 = 0
            boolean r0 = wk5.i0.m(r2, r3, r0, r4, r5)
            if (r0 != 0) goto L58
            c81.v0 r0 = r12.f20816f
            com.tencent.mm.plugin.appbrand.jsapi.webview.o r0 = r0.S1
            if (r0 == 0) goto L52
            com.tencent.mm.ui.widget.MMWebView r0 = r0.getWebView()
            java.lang.String r2 = r12.f20814d
            java.lang.String r2 = com.tencent.mm.plugin.appbrand.utils.w2.a(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r2, r1)
            java.lang.String r2 = "window.location=\"%s\""
            java.lang.String r1 = java.lang.String.format(r2, r1)
            java.lang.String r2 = "format(...)"
            kotlin.jvm.internal.o.f(r1, r2)
            r0.evaluateJavascript(r1, r5)
            goto L63
        L52:
            java.lang.String r0 = "mView"
            kotlin.jvm.internal.o.o(r0)
            throw r5
        L58:
            c81.v0 r6 = r12.f20816f
            java.lang.String r7 = r12.f20814d
            r8 = 0
            r9 = 0
            r10 = 6
            r11 = 0
            yb0.m2.k(r6, r7, r8, r9, r10, r11)
        L63:
            oh5.f0 r0 = oh5.f0.f319900a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: c81.y.invoke():java.lang.Object");
    }
}
