package com.tencent.mm.plugin.appbrand.launching;

/* loaded from: classes8.dex */
public class l0 implements a1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean[] f79867a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f79868b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String[] f79869c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f79870d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f79871e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AppBrandPreInitTask f79872f;

    public l0(AppBrandPreInitTask appBrandPreInitTask, boolean[] zArr, int i16, String[] strArr, Runnable runnable, String str) {
        this.f79872f = appBrandPreInitTask;
        this.f79867a = zArr;
        this.f79868b = i16;
        this.f79869c = strArr;
        this.f79870d = runnable;
        this.f79871e = str;
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.a1
    public boolean a(String[] strArr) {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (vs4.c.a()) {
            nh5.a.a(2, this.f79868b);
        }
        boolean[] zArr = this.f79867a;
        boolean z16 = zArr[0];
        String[] strArr2 = this.f79869c;
        if (z16) {
            strArr[0] = strArr2[0];
        } else {
            String str2 = strArr2[0];
            zArr[0] = true;
            this.f79870d.run();
            strArr[0] = strArr2[0];
            this.f79872f.f79495m.Z = true;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPreInitTask", "runInAccountScope for %s, resetInstance %s -> %s", this.f79871e, str2, strArr2[0]);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0059  */
    @Override // com.tencent.mm.plugin.appbrand.launching.p0
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(final com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC r5, final com.tencent.mm.plugin.appbrand.report.AppBrandStatObject r6, int r7) {
        /*
            r4 = this;
            com.tencent.mm.plugin.appbrand.launching.AppBrandPreInitTask r7 = r4.f79872f
            r7.f79499q = r5
            com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel r0 = r7.f79495m
            r0.f80024o = r6
            if (r5 == 0) goto L93
            r0.b(r5)
            com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel r0 = r7.f79495m
            com.tencent.mm.plugin.appbrand.launching.dd.b(r5, r0)
            com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel r0 = r7.f79495m
            java.lang.String r1 = r0.f80035u
            r5.S = r1
            android.os.PersistableBundle r0 = r0.f80037w
            r5.V = r0
            com.tencent.mm.plugin.appbrand.launching.g0.a(r5, r6)
            if (r6 == 0) goto L24
            int r0 = r6.f82713f
            goto L25
        L24:
            r0 = -1
        L25:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = r5.f28810x
            int r2 = r5.f72851g
            boolean r0 = com.tencent.mm.plugin.appbrand.launching.teenmode.m.a(r5, r0, r1, r2)
            if (r0 != 0) goto L59
            java.lang.String r0 = r5.f72848d
            java.lang.String r1 = "appId"
            kotlin.jvm.internal.o.g(r0, r1)
            java.lang.Class<l44.a0> r1 = l44.a0.class
            bv4.m r1 = bv4.n0.c(r1)
            l44.a0 r1 = (l44.a0) r1
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "weapp_"
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r2 = 1
            boolean r0 = r1.Id(r2, r0)
            if (r0 != 0) goto L59
            goto L5a
        L59:
            r2 = 0
        L5a:
            r7.f79500r = r2
            boolean r0 = r7.f79500r
            if (r0 == 0) goto L69
            java.lang.String r5 = r5.f28810x
            com.tencent.mm.plugin.appbrand.launching.teenmode.k.d(r5)
            r7.c()
            return
        L69:
            com.tencent.mm.plugin.appbrand.launching.l0$$a r0 = new com.tencent.mm.plugin.appbrand.launching.l0$$a
            boolean[] r1 = r4.f79867a
            r0.<init>()
            com.tencent.mm.plugin.appbrand.launching.precondition.p r6 = com.tencent.mm.plugin.appbrand.launching.precondition.p.f80146a
            java.lang.String r1 = r5.f72848d
            com.tencent.mm.plugin.appbrand.config.HalfScreenConfig r2 = r5.D1
            boolean r2 = r2.c()
            boolean r5 = r5.U1
            boolean r5 = r6.a(r1, r2, r5)
            if (r5 == 0) goto L8f
            android.content.Context r5 = com.tencent.mm.sdk.platformtools.a3.f181960a
            com.tencent.luggage.sdk.launching.ActivityStarterIpcDelegate r6 = r7.f79493h
            com.tencent.mm.plugin.appbrand.launching.m0 r7 = new com.tencent.mm.plugin.appbrand.launching.m0
            r7.<init>(r4, r0)
            com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI.M6(r5, r6, r7)
            goto L96
        L8f:
            r0.run()
            goto L96
        L93:
            r7.c()
        L96:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.launching.l0.b(com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC, com.tencent.mm.plugin.appbrand.report.AppBrandStatObject, int):void");
    }
}
