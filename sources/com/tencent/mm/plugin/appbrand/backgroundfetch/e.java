package com.tencent.mm.plugin.appbrand.backgroundfetch;

/* loaded from: classes8.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f72395d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o0 f72396e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f72397f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f72398g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f72399h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f72400i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f72401m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f72402n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f72403o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ u1 f72404p;

    public e(String str, o0 o0Var, long j16, String str2, String str3, String str4, String str5, String str6, int i16, u1 u1Var) {
        this.f72395d = str;
        this.f72396e = o0Var;
        this.f72397f = j16;
        this.f72398g = str2;
        this.f72399h = str3;
        this.f72400i = str4;
        this.f72401m = str5;
        this.f72402n = str6;
        this.f72403o = i16;
        this.f72404p = u1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a7  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            r14 = this;
            com.tencent.mm.plugin.appbrand.launching.n r0 = com.tencent.mm.plugin.appbrand.backgroundfetch.h.f72420b
            java.lang.String r1 = r14.f72395d
            r2 = 5000(0x1388, double:2.4703E-320)
            r4 = 2
            com.tencent.mm.plugin.appbrand.launching.AppBrandCgiPrefetchedResp r0 = r0.a(r4, r1, r2)
            long r1 = java.lang.System.currentTimeMillis()
            long r3 = r14.f72397f
            long r1 = r1 - r3
            com.tencent.mm.plugin.appbrand.backgroundfetch.o0 r3 = r14.f72396e
            r3.f72460m = r1
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "preFetchDataWithLocation, auth info resp:"
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r2 = ", cost:"
            r1.append(r2)
            long r4 = r3.f72460m
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "MicroMsg.AppBrand.AppBrandBackgroundFetchDataHandler"
            r4 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r1, r4)
            r1 = 4
            if (r0 == 0) goto La7
            java.lang.String r0 = r0.f79463d
            boolean r5 = r0.isEmpty()
            if (r5 != 0) goto La7
            com.tencent.mm.plugin.appbrand.launching.ab r5 = com.tencent.mm.plugin.appbrand.launching.bb.f79645b
            com.tencent.mm.plugin.appbrand.launching.bb r0 = r5.a(r0)
            if (r0 == 0) goto L9f
            java.util.List r0 = r0.f79646a
            java.util.Iterator r0 = r0.iterator()
            r5 = 0
            r6 = r5
        L4f:
            boolean r7 = r0.hasNext()
            r8 = 1
            if (r7 == 0) goto L6c
            java.lang.Object r7 = r0.next()
            com.tencent.mm.plugin.appbrand.launching.ya r7 = (com.tencent.mm.plugin.appbrand.launching.ya) r7
            java.lang.String r9 = r7.f80544b
            java.lang.String r10 = "jsapi_location"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L4f
            int r7 = r7.f80545c
            if (r7 != r8) goto L4f
            r6 = r8
            goto L4f
        L6c:
            if (r6 == 0) goto L96
            long r6 = java.lang.System.currentTimeMillis()
            java.lang.Class<o20.g> r0 = o20.g.class
            bv4.m r0 = bv4.n0.c(r0)
            o20.g r0 = (o20.g) r0
            n20.e r0 = (n20.e) r0
            r0.getClass()
            ru0.p r0 = ru0.p.d()
            if (r0 == 0) goto L8e
            com.tencent.mm.plugin.appbrand.backgroundfetch.d r1 = new com.tencent.mm.plugin.appbrand.backgroundfetch.d
            r1.<init>(r14, r6, r0)
            r0.j(r1, r8, r5, r8)
            return
        L8e:
            r3.f72458k = r1
            java.lang.String r0 = "preFetchDataWithLocation fail, getLocation is null"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r0, r4)
            goto Lae
        L96:
            r0 = 3
            r3.f72458k = r0
            java.lang.String r0 = "preFetchDataWithLocation fail, location no auth"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r0, r4)
            goto Lae
        L9f:
            r3.f72458k = r1
            java.lang.String r0 = "preFetchDataWithLocation fail, parse auth info error"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r0, r4)
            goto Lae
        La7:
            r3.f72458k = r1
            java.lang.String r0 = "preFetchDataWithLocation fail, get auth info error"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r0, r4)
        Lae:
            java.lang.String r5 = r14.f72398g
            java.lang.String r6 = r14.f72399h
            java.lang.String r7 = r14.f72400i
            java.lang.String r8 = r14.f72401m
            java.lang.String r9 = r14.f72402n
            int r10 = r14.f72403o
            r11 = 0
            com.tencent.mm.plugin.appbrand.backgroundfetch.o0 r12 = r14.f72396e
            com.tencent.mm.plugin.appbrand.backgroundfetch.u1 r13 = r14.f72404p
            com.tencent.mm.plugin.appbrand.backgroundfetch.h.e(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.backgroundfetch.e.run():void");
    }
}
