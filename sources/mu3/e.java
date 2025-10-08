package mu3;

/* loaded from: classes4.dex */
public abstract class e {
    /* JADX WARN: Removed duplicated region for block: B:49:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.String a(com.tencent.mm.plugin.sns.storage.ADInfo r10) {
        /*
            java.lang.String r0 = "getOpenPersonalizedUrl"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackHelper"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            r2 = 0
            if (r10 != 0) goto Le
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r2
        Le:
            rg0.m r3 = rg0.j1.b()
            rg0.j r3 = r3.d()
            rg0.j r4 = rg0.j.WeiXin
            java.lang.Class<iw1.e0> r5 = iw1.e0.class
            r6 = 0
            r7 = 1
            if (r3 != r4) goto L2f
            bv4.m r3 = bv4.n0.c(r5)
            iw1.e0 r3 = (iw1.e0) r3
            iw1.d0 r4 = iw1.d0.clicfg_cn_admanage_url_android
            oy1.e r3 = (oy1.e) r3
            java.lang.String r5 = "https://ads.privacy.qq.com/ads/wxoptout.html?media_source=101001"
            java.lang.String r3 = r3.Fa(r4, r5, r7)
            goto L80
        L2f:
            bv4.m r3 = bv4.n0.c(r5)
            iw1.e0 r3 = (iw1.e0) r3
            iw1.d0 r4 = iw1.d0.clicfg_oversea_admanage_url_android
            oy1.e r3 = (oy1.e) r3
            java.lang.String r8 = ""
            java.lang.String r3 = r3.Fa(r4, r8, r7)
            bv4.m r4 = bv4.n0.c(r5)
            iw1.e0 r4 = (iw1.e0) r4
            iw1.d0 r5 = iw1.d0.clicfg_oversea_admanage_close_country_android
            oy1.e r4 = (oy1.e) r4
            java.lang.String r4 = r4.Fa(r5, r8, r7)
            rg0.b0 r5 = rg0.j1.u()
            com.tencent.mm.storage.r2 r5 = r5.d()
            r9 = 274436(0x43004, float:3.84567E-40)
            java.lang.String r5 = r5.u(r9, r8)
            boolean r8 = com.tencent.mm.sdk.platformtools.x8.K0(r3)
            if (r8 != 0) goto L7f
            kotlin.jvm.internal.o.d(r4)
            java.lang.String r4 = r4.toLowerCase()
            java.lang.String r8 = "toLowerCase(...)"
            kotlin.jvm.internal.o.f(r4, r8)
            kotlin.jvm.internal.o.d(r5)
            java.lang.String r5 = r5.toLowerCase()
            kotlin.jvm.internal.o.f(r5, r8)
            boolean r4 = wk5.n0.y(r4, r5, r6)
            if (r4 == 0) goto L80
        L7f:
            r3 = r2
        L80:
            if (r3 == 0) goto L8b
            int r4 = r3.length()
            if (r4 != 0) goto L89
            goto L8b
        L89:
            r4 = r6
            goto L8c
        L8b:
            r4 = r7
        L8c:
            if (r4 != 0) goto L99
            java.lang.String r4 = "http"
            r5 = 2
            boolean r4 = wk5.i0.x(r3, r4, r6, r5, r2)
            if (r4 != 0) goto L98
            goto L99
        L98:
            r2 = r3
        L99:
            if (r2 == 0) goto La7
            int r3 = r2.length()
            if (r3 <= 0) goto La3
            r3 = r7
            goto La4
        La3:
            r3 = r6
        La4:
            if (r3 != r7) goto La7
            r6 = r7
        La7:
            if (r6 == 0) goto Lc1
            java.lang.String r10 = r10.uxInfo
            java.lang.String r3 = "UTF-8"
            java.lang.String r10 = java.net.URLEncoder.encode(r10, r3)
            java.lang.String r3 = "from"
            java.lang.String r4 = "sns"
            java.lang.String r2 = pw3.x0.d(r2, r3, r4)
            java.lang.String r3 = "uxinfo"
            java.lang.String r2 = pw3.x0.d(r2, r3, r10)
        Lc1:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: mu3.e.a(com.tencent.mm.plugin.sns.storage.ADInfo):java.lang.String");
    }
}
