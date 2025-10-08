package p62;

/* loaded from: classes8.dex */
public final class nb {

    /* renamed from: a */
    public static final nb f324994a = new nb();

    public final String a() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(vj0.b.e());
        sb6.append("gamewelfaretaskminiapphelper/");
        String strA = tf1.a.a();
        kotlin.jvm.internal.o.f(strA, "username(...)");
        byte[] bytes = strA.getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        sb6.append(rj.k.g(bytes));
        String string = sb6.toString();
        if (!com.tencent.mm.vfs.w6.k(string)) {
            com.tencent.mm.vfs.w6.v(string);
        }
        return string + "/snapshot";
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(android.content.Context r9, java.lang.String r10, java.lang.String r11, int r12, com.tencent.mm.protobuf.g r13, di5.l r14) {
        /*
            r8 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.o.g(r9, r0)
            java.lang.String r0 = "appId"
            kotlin.jvm.internal.o.g(r10, r0)
            java.lang.String r0 = "path"
            kotlin.jvm.internal.o.g(r11, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "#goMiniApp appId="
            r0.<init>(r1)
            r0.append(r10)
            java.lang.String r1 = " path="
            r0.append(r1)
            r0.append(r11)
            java.lang.String r1 = " version="
            r0.append(r1)
            r0.append(r12)
            java.lang.String r1 = " extraData="
            r0.append(r1)
            r0.append(r13)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "GameWelfareTaskMiniAppHelper"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            java.lang.Class<com.tencent.mm.plugin.appbrand.service.b5> r0 = com.tencent.mm.plugin.appbrand.service.b5.class
            bv4.m r3 = bv4.n0.c(r0)
            com.tencent.mm.plugin.appbrand.service.b5 r3 = (com.tencent.mm.plugin.appbrand.service.b5) r3
            com.tencent.mm.plugin.appbrand.launching.oc r3 = (com.tencent.mm.plugin.appbrand.launching.oc) r3
            boolean r3 = r3.ma()
            r4 = 1
            if (r3 == 0) goto L91
            boolean r3 = r9 instanceof com.tencent.mm.ui.MMActivity
            if (r3 == 0) goto L53
            r2 = r9
            com.tencent.mm.ui.MMActivity r2 = (com.tencent.mm.ui.MMActivity) r2
        L53:
            if (r2 != 0) goto L56
            goto L91
        L56:
            r3 = 0
            android.view.Window r2 = r2.getWindow()     // Catch: java.lang.Throwable -> L89
            android.view.View r2 = r2.getDecorView()     // Catch: java.lang.Throwable -> L89
            java.lang.String r5 = "getDecorView(...)"
            kotlin.jvm.internal.o.f(r2, r5)     // Catch: java.lang.Throwable -> L89
            int r5 = r2.getWidth()     // Catch: java.lang.Throwable -> L89
            int r6 = r2.getHeight()     // Catch: java.lang.Throwable -> L89
            android.graphics.Bitmap$Config r7 = android.graphics.Bitmap.Config.RGB_565     // Catch: java.lang.Throwable -> L89
            android.graphics.Bitmap r2 = r35.g.d(r2, r5, r6, r3, r7)     // Catch: java.lang.Throwable -> L89
            if (r2 == 0) goto L91
            java.lang.String r5 = r8.a()     // Catch: java.lang.Throwable -> L89
            boolean r6 = com.tencent.mm.vfs.w6.k(r5)     // Catch: java.lang.Throwable -> L89
            if (r6 == 0) goto L81
            com.tencent.mm.vfs.w6.h(r5)     // Catch: java.lang.Throwable -> L89
        L81:
            android.graphics.Bitmap$CompressFormat r6 = android.graphics.Bitmap.CompressFormat.JPEG     // Catch: java.lang.Throwable -> L89
            r7 = 100
            com.tencent.mm.sdk.platformtools.x.z0(r2, r7, r6, r5, r4)     // Catch: java.lang.Throwable -> L89
            goto L93
        L89:
            r2 = move-exception
            java.lang.String r5 = "getSnapShot err"
            java.lang.Object[] r3 = new java.lang.Object[r3]
            com.tencent.mm.sdk.platformtools.m2.n(r1, r2, r5, r3)
        L91:
            java.lang.String r5 = ""
        L93:
            j11.w0 r1 = new j11.w0
            r1.<init>()
            r1.f275952b = r10
            r1.f275960f = r11
            r1.f275954c = r12
            p62.kb r10 = new p62.kb
            r10.<init>(r13)
            r1.f275965i = r10
            h21.f3 r10 = h21.f3.TRANSPARENT
            r1.H = r10
            h21.e3 r10 = h21.e3.DISABLED
            r1.R = r10
            r1.S = r10
            r1.T = r4
            r1.f275962g = r4
            r10 = 1205(0x4b5, float:1.689E-42)
            r1.f275967k = r10
            r1.I = r5
            r1.f275949J = r4
            p62.lb r10 = new p62.lb
            r10.<init>(r14)
            r1.f275972p = r10
            bv4.m r10 = bv4.n0.c(r0)
            com.tencent.mm.plugin.appbrand.service.b5 r10 = (com.tencent.mm.plugin.appbrand.service.b5) r10
            com.tencent.mm.plugin.appbrand.launching.oc r10 = (com.tencent.mm.plugin.appbrand.launching.oc) r10
            r10.Ia(r9, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p62.nb.b(android.content.Context, java.lang.String, java.lang.String, int, com.tencent.mm.protobuf.g, di5.l):void");
    }
}
