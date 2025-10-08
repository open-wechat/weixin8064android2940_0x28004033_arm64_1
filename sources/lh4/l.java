package lh4;

/* loaded from: classes6.dex */
public final class l extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f298208d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y f298209e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(String str, y yVar) {
        super(3);
        this.f298208d = str;
        this.f298209e = yVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0094  */
    @Override // di5.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r13, java.lang.Object r14, java.lang.Object r15) {
        /*
            r12 = this;
            java.lang.Number r13 = (java.lang.Number) r13
            int r13 = r13.intValue()
            java.lang.Number r14 = (java.lang.Number) r14
            int r14 = r14.intValue()
            com.tencent.mm.plugin.appbrand.appcache.u3 r15 = (com.tencent.mm.plugin.appbrand.appcache.u3) r15
            java.lang.String r0 = "resPkg"
            kotlin.jvm.internal.o.g(r15, r0)
            r0 = 0
            if (r14 <= r13) goto L95
            ih4.i r13 = ih4.i.f270105a
            lh4.y r13 = r12.f298209e
            com.tencent.mm.plugin.appbrand.appcache.u3 r13 = r13.N0()
            java.lang.String r14 = "MicroMsg.WebCanvasPackageDownManager"
            java.lang.String r1 = "isWxaPkgSupport appId="
            java.lang.String r2 = r12.f298208d
            java.lang.String r3 = "appId"
            kotlin.jvm.internal.o.g(r2, r3)
            java.lang.String r3 = "wxaPkg"
            kotlin.jvm.internal.o.g(r13, r3)
            r3 = 1
            r4 = 0
            lf0.g r5 = new lf0.g     // Catch: java.lang.Exception -> L7b
            java.lang.String r6 = "/meta.json"
            java.lang.String r15 = com.tencent.mm.plugin.appbrand.appcache.v3.a(r15, r6)     // Catch: java.lang.Exception -> L7b
            r5.<init>(r15)     // Catch: java.lang.Exception -> L7b
            java.lang.String r15 = "minAndroidBasePkgVersion"
            int r15 = r5.optInt(r15)     // Catch: java.lang.Exception -> L7b
            int r13 = com.tencent.mm.plugin.webview.webcompt.a.b(r13)     // Catch: java.lang.Exception -> L7b
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L7b
            r5.<init>(r1)     // Catch: java.lang.Exception -> L7b
            r5.append(r2)     // Catch: java.lang.Exception -> L7b
            java.lang.String r1 = " minBasePkgVersion="
            r5.append(r1)     // Catch: java.lang.Exception -> L7b
            r5.append(r15)     // Catch: java.lang.Exception -> L7b
            java.lang.String r1 = ", wxaPkgVersionn="
            r5.append(r1)     // Catch: java.lang.Exception -> L7b
            r5.append(r13)     // Catch: java.lang.Exception -> L7b
            java.lang.String r1 = r5.toString()     // Catch: java.lang.Exception -> L7b
            com.tencent.mm.sdk.platformtools.m2.j(r14, r1, r4)     // Catch: java.lang.Exception -> L7b
            if (r15 > r13) goto L6a
            r13 = r3
            goto L92
        L6a:
            java.lang.String r13 = "isWxaPkgSupport minBasePkgVersion check fail"
            com.tencent.mm.sdk.platformtools.m2.s(r14, r13, r4)     // Catch: java.lang.Exception -> L7b
            r8 = 59
            ql3.f r5 = ql3.f.INSTANCE     // Catch: java.lang.Exception -> L7b
            r6 = 1454(0x5ae, double:7.184E-321)
            r10 = 1
            r5.t(r6, r8, r10)     // Catch: java.lang.Exception -> L7b
            goto L91
        L7b:
            r13 = move-exception
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            java.lang.String r1 = "isWxaPkgSupport ex "
            r15.<init>(r1)
            java.lang.String r13 = r13.getMessage()
            r15.append(r13)
            java.lang.String r13 = r15.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r14, r13, r4)
        L91:
            r13 = r0
        L92:
            if (r13 == 0) goto L95
            r0 = r3
        L95:
            java.lang.Boolean r13 = java.lang.Boolean.valueOf(r0)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: lh4.l.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
