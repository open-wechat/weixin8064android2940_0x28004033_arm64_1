package com.tencent.mm.plugin.appbrand.launching;

/* loaded from: classes8.dex */
public abstract class g0 {
    /* JADX WARN: Removed duplicated region for block: B:70:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC r5, com.tencent.mm.plugin.appbrand.report.AppBrandStatObject r6) {
        /*
            r0 = 1
            if (r5 == 0) goto L32
            java.lang.String r1 = r5.f72848d
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r1)
            if (r1 != 0) goto L32
            com.tencent.mm.plugin.appbrand.task.s0 r1 = com.tencent.mm.plugin.appbrand.task.s0.B()
            java.lang.String r2 = r5.f72848d
            boolean r1 = r1.z(r2)
            if (r1 != 0) goto L32
            com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaDynamicInfo$Setting r1 = r5.R
            boolean r1 = r1.f73007z
            if (r1 == 0) goto L1f
            r1 = r0
            goto L33
        L1f:
            java.lang.String r1 = r5.f28810x
            int r2 = r5.f72851g
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2}
            java.lang.String r2 = "MicroMsg.AppBrand.AppBrandBackgroundFetchDataHandler"
            java.lang.String r3 = "checkNeedPreFetchData, app(%s_v%d) can not pre fetch data"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r3, r1)
        L32:
            r1 = 0
        L33:
            if (r1 == 0) goto L41
            rd5.u0 r1 = rd5.t0.f344539d
            com.tencent.mm.plugin.appbrand.launching.c0 r2 = new com.tencent.mm.plugin.appbrand.launching.c0
            r2.<init>(r5, r6)
            rd5.t0 r1 = (rd5.t0) r1
            r1.a(r2)
        L41:
            rd5.u0 r1 = rd5.t0.f344539d
            com.tencent.mm.plugin.appbrand.launching.e0 r2 = new com.tencent.mm.plugin.appbrand.launching.e0
            r2.<init>(r5)
            rd5.t0 r1 = (rd5.t0) r1
            r1.g(r2)
            rg0.m r1 = rg0.j1.b()
            int r1 = r1.h()
            r5.f28811x0 = r1
            java.lang.String r1 = nt0.w1.s()
            r5.f28814y0 = r1
            com.tencent.mm.plugin.appbrand.config.AppBrandLaunchModeParams r1 = r5.T1
            java.lang.String r2 = ""
            if (r1 != 0) goto L65
            r1 = r2
            goto L67
        L65:
            java.lang.String r1 = r1.f72893d
        L67:
            java.lang.String r3 = "subpackage"
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L7e
            com.tencent.mm.plugin.appbrand.config.AppBrandLaunchModeParams r1 = r5.T1
            if (r1 != 0) goto L74
            goto L76
        L74:
            java.lang.String r2 = r1.f72893d
        L76:
            java.lang.String r1 = "page"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L86
        L7e:
            java.lang.String r1 = r5.f28812x1
            int r1 = vt0.d.a(r1)
            r5.f28815y1 = r1
        L86:
            com.tencent.mm.plugin.appbrand.appusage.f3 r1 = com.tencent.mm.plugin.appbrand.app.h9.Na()
            java.lang.String r2 = r5.f28810x
            int r3 = r5.f72851g
            boolean r1 = r1.s0(r2, r3)
            com.tencent.mm.plugin.appbrand.appusage.w2 r2 = com.tencent.mm.plugin.appbrand.app.h9.Ka()
            java.lang.String r3 = r5.f28810x
            int r4 = r5.f72851g
            boolean r2 = r2.G0(r3, r4)
            if (r2 == 0) goto La3
            r6.f82715h = r0
            goto Lac
        La3:
            if (r1 == 0) goto La9
            r1 = 2
            r6.f82715h = r1
            goto Lac
        La9:
            r1 = 3
            r6.f82715h = r1
        Lac:
            rd5.u0 r6 = rd5.t0.f344539d
            com.tencent.mm.plugin.appbrand.launching.f0 r1 = new com.tencent.mm.plugin.appbrand.launching.f0
            r1.<init>(r5)
            rd5.t0 r6 = (rd5.t0) r6
            r6.a(r1)
            boolean r6 = r5.k()
            if (r6 == 0) goto Lca
            r6 = 0
            r5.Z1 = r6
            int r6 = r5.C1
            if (r6 != r0) goto Ld9
            java.lang.String r6 = "portrait"
            r5.f72852h = r6
            goto Ld9
        Lca:
            com.tencent.mm.plugin.appbrand.page.web_renderingcache.WebRenderingCacheDirectoryDescriptor r6 = new com.tencent.mm.plugin.appbrand.page.web_renderingcache.WebRenderingCacheDirectoryDescriptor
            r6.<init>()
            r5.Z1 = r6
            java.lang.String r5 = r5.f72848d
            java.lang.String r5 = hb1.q.a(r5)
            r6.f82122d = r5
        Ld9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.launching.g0.a(com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC, com.tencent.mm.plugin.appbrand.report.AppBrandStatObject):void");
    }
}
