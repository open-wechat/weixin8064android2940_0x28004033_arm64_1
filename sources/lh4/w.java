package lh4;

/* loaded from: classes6.dex */
public final class w extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public static final w f298237d = new w();

    public w() {
        super(3);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00d0  */
    @Override // di5.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r20, java.lang.Object r21, java.lang.Object r22) {
        /*
            r19 = this;
            r0 = r20
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r1 = r21
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r2 = r22
            com.tencent.mm.plugin.appbrand.appcache.u3 r2 = (com.tencent.mm.plugin.appbrand.appcache.u3) r2
            java.lang.String r3 = "resPkg"
            kotlin.jvm.internal.o.g(r2, r3)
            r3 = 0
            java.lang.Integer r8 = java.lang.Integer.valueOf(r3)
            if (r1 <= r0) goto Ld1
            ih4.i r0 = ih4.i.f270105a
            java.lang.String r0 = "wx97b7aebac2183fd2"
            java.lang.String r1 = "MicroMsg.WebCanvasPackageDownManager"
            r10 = 1
            r11 = 0
            lf0.g r4 = new lf0.g     // Catch: java.lang.Exception -> Lb7
            java.lang.String r5 = "/meta.json"
            java.lang.String r5 = com.tencent.mm.plugin.appbrand.appcache.v3.a(r2, r5)     // Catch: java.lang.Exception -> Lb7
            r4.<init>(r5)     // Catch: java.lang.Exception -> Lb7
            java.lang.String r5 = "minAndroidClientVersion"
            int r4 = r4.optInt(r5)     // Catch: java.lang.Exception -> Lb7
            int r2 = com.tencent.mm.plugin.webview.webcompt.a.b(r2)     // Catch: java.lang.Exception -> Lb7
            java.lang.String r5 = "isWxaPkgValid appId=wx97b7aebac2183fd2, minClientVersion=0x%x, localClientVersion=0x%x"
            r6 = 2
            java.lang.Object[] r6 = new java.lang.Object[r6]     // Catch: java.lang.Exception -> Lb7
            java.lang.Integer r7 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Exception -> Lb7
            r6[r3] = r7     // Catch: java.lang.Exception -> Lb7
            int r7 = tq4.lf.f366626g     // Catch: java.lang.Exception -> Lb7
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Exception -> Lb7
            r6[r10] = r7     // Catch: java.lang.Exception -> Lb7
            com.tencent.mm.sdk.platformtools.m2.j(r1, r5, r6)     // Catch: java.lang.Exception -> Lb7
            int r5 = tq4.lf.f366626g     // Catch: java.lang.Exception -> Lb7
            r12 = 20780(0x512c, float:2.9119E-41)
            if (r4 > r5) goto L71
            com.tencent.mm.plugin.report.service.g0 r13 = com.tencent.mm.plugin.report.service.g0.INSTANCE     // Catch: java.lang.Exception -> Lb7
            java.lang.Integer r6 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Exception -> Lb7
            java.lang.Integer r9 = java.lang.Integer.valueOf(r10)     // Catch: java.lang.Exception -> Lb7
            r4 = r0
            r5 = r8
            r7 = r8
            java.lang.Object[] r0 = new java.lang.Object[]{r4, r5, r6, r7, r8, r9}     // Catch: java.lang.Exception -> Lb7
            r13.c(r12, r0)     // Catch: java.lang.Exception -> Lb7
            r0 = r10
            goto Lce
        L71:
            com.tencent.mm.plugin.report.service.g0 r13 = com.tencent.mm.plugin.report.service.g0.INSTANCE     // Catch: java.lang.Exception -> Lb7
            java.lang.Integer r6 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Exception -> Lb7
            java.lang.Integer r7 = java.lang.Integer.valueOf(r10)     // Catch: java.lang.Exception -> Lb7
            java.lang.Integer r9 = java.lang.Integer.valueOf(r10)     // Catch: java.lang.Exception -> Lb7
            r4 = r0
            r5 = r8
            java.lang.Object[] r2 = new java.lang.Object[]{r4, r5, r6, r7, r8, r9}     // Catch: java.lang.Exception -> Lb7
            r13.c(r12, r2)     // Catch: java.lang.Exception -> Lb7
            java.lang.String r2 = "isWxaPkgValid minClientVersion check fail"
            com.tencent.mm.sdk.platformtools.m2.s(r1, r2, r11)     // Catch: java.lang.Exception -> Lb7
            java.lang.String r2 = "wxfedb0854e2b1820d"
            boolean r2 = kotlin.jvm.internal.o.b(r0, r2)     // Catch: java.lang.Exception -> Lb7
            if (r2 == 0) goto La2
            r15 = 43
            ql3.f r12 = ql3.f.INSTANCE     // Catch: java.lang.Exception -> Lb7
            r13 = 1454(0x5ae, double:7.184E-321)
            r17 = 1
            r12.t(r13, r15, r17)     // Catch: java.lang.Exception -> Lb7
            goto Lcd
        La2:
            java.lang.String r2 = "wx97b7aebac2183fd2"
            boolean r0 = kotlin.jvm.internal.o.b(r0, r2)     // Catch: java.lang.Exception -> Lb7
            if (r0 == 0) goto Lcd
            r15 = 50
            ql3.f r12 = ql3.f.INSTANCE     // Catch: java.lang.Exception -> Lb7
            r13 = 1454(0x5ae, double:7.184E-321)
            r17 = 1
            r12.t(r13, r15, r17)     // Catch: java.lang.Exception -> Lb7
            goto Lcd
        Lb7:
            r0 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "isWxaPkgValid ex "
            r2.<init>(r4)
            java.lang.String r0 = r0.getMessage()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r1, r0, r11)
        Lcd:
            r0 = r3
        Lce:
            if (r0 == 0) goto Ld1
            r3 = r10
        Ld1:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: lh4.w.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
