package rj1;

/* loaded from: classes6.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f346523d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f346524e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f346525f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f346526g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(String str, String str2, String str3, String str4) {
        super(0);
        this.f346523d = str;
        this.f346524e = str2;
        this.f346525f = str3;
        this.f346526g = str4;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0030  */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() {
        /*
            r9 = this;
            com.tencent.mm.plugin.brandservice.ui.timeline.preload.j3 r0 = com.tencent.mm.plugin.brandservice.ui.timeline.preload.j3.f88961a
            java.lang.String r1 = "event"
            java.lang.String r2 = r9.f346525f
            kotlin.jvm.internal.o.g(r2, r1)
            lh4.y r0 = r0.f()
            java.lang.String r1 = r9.f346523d
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L1c
            boolean r5 = wk5.n0.K(r1)
            if (r5 == 0) goto L1a
            goto L1c
        L1a:
            r5 = r4
            goto L1d
        L1c:
            r5 = r3
        L1d:
            java.lang.String r6 = r9.f346524e
            if (r5 == 0) goto L30
            if (r6 == 0) goto L2c
            boolean r5 = wk5.n0.K(r6)
            if (r5 == 0) goto L2a
            goto L2c
        L2a:
            r5 = r4
            goto L2d
        L2c:
            r5 = r3
        L2d:
            if (r5 == 0) goto L30
            goto L9b
        L30:
            java.util.concurrent.ConcurrentLinkedDeque r5 = r0.D
            java.util.Iterator r5 = r5.iterator()
        L36:
            boolean r7 = r5.hasNext()
            java.lang.String r8 = r9.f346526g
            if (r7 == 0) goto L4b
            java.lang.Object r7 = r5.next()
            lh4.z r7 = (lh4.z) r7
            boolean r7 = r7.b(r1, r6, r2, r8)
            if (r7 == 0) goto L36
            goto L9b
        L4b:
            if (r1 == 0) goto L55
            boolean r5 = wk5.n0.K(r1)
            if (r5 == 0) goto L54
            goto L55
        L54:
            r3 = r4
        L55:
            if (r3 != 0) goto L9b
            lh4.q r3 = new lh4.q
            r3.<init>(r8, r0, r2)
            java.lang.String r2 = "appId"
            kotlin.jvm.internal.o.g(r1, r2)
            java.lang.String r2 = "_prefetcher_"
            java.lang.String r2 = r2.concat(r1)
            java.util.HashMap r5 = r0.H
            boolean r5 = r5.containsKey(r2)
            if (r5 == 0) goto L73
            r3.invoke(r2)
            goto L9b
        L73:
            com.tencent.mm.plugin.appbrand.appcache.u3 r5 = r0.R0(r1, r4)     // Catch: java.lang.Exception -> L80
            lh4.p r6 = new lh4.p     // Catch: java.lang.Exception -> L80
            r6.<init>(r3, r2)     // Catch: java.lang.Exception -> L80
            r0.S0(r5, r1, r6)     // Catch: java.lang.Exception -> L80
            goto L9b
        L80:
            r2 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "createPrefetcherJsContext "
            r3.<init>(r5)
            r3.append(r1)
            java.lang.String r1 = " exception"
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            java.lang.Object[] r3 = new java.lang.Object[r4]
            java.lang.String r0 = r0.C
            com.tencent.mm.sdk.platformtools.m2.n(r0, r2, r1, r3)
        L9b:
            oh5.f0 r0 = oh5.f0.f319900a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: rj1.w.invoke():java.lang.Object");
    }
}
