package com.tencent.mm.plugin.appbrand.launching;

/* loaded from: classes8.dex */
public final class g2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ j2 f79739d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(j2 j2Var) {
        super(1);
        this.f79739d = j2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        final di5.a cb6 = (di5.a) obj;
        kotlin.jvm.internal.o.g(cb6, "cb");
        final com.tencent.mm.plugin.appbrand.k6 k6Var = this.f79739d.f79819a;
        final Runnable runnable = new Runnable(cb6) { // from class: com.tencent.mm.plugin.appbrand.launching.k2

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ di5.a f79846d;

            {
                kotlin.jvm.internal.o.g(cb6, "function");
                this.f79846d = cb6;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f79846d.invoke();
            }
        };
        jc1.l.i(k6Var.f70470m, "internal:prepare", "AppBrandRuntimeWC#startPrepareOrientation");
        k6Var.c("startPrepareOrientation", new Object[0]);
        new Runnable() { // from class: com.tencent.mm.plugin.appbrand.k6$$d
            /* JADX WARN: Removed duplicated region for block: B:24:0x007c  */
            /* JADX WARN: Removed duplicated region for block: B:25:0x0088  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void run() {
                /*
                    r7 = this;
                    com.tencent.mm.plugin.appbrand.k6 r0 = r1
                    java.lang.Runnable r1 = r2
                    boolean r2 = com.tencent.mm.plugin.appbrand.k6.W2
                    boolean r2 = r0.q0()
                    java.lang.String r3 = "MicroMsg.AppBrandRuntimeWC"
                    if (r2 == 0) goto L1b
                    java.lang.String r0 = r0.f70470m
                    java.lang.Object[] r0 = new java.lang.Object[]{r0}
                    java.lang.String r1 = "startPrepareOrientation, finished appId[%s]"
                    com.tencent.mm.sdk.platformtools.m2.j(r3, r1, r0)
                    goto Ldd
                L1b:
                    r2 = 0
                    java.lang.Object[] r4 = new java.lang.Object[r2]
                    java.lang.String r5 = "mayRequestOrientation"
                    r0.c(r5, r4)
                    com.tencent.mm.plugin.appbrand.k6$$e r4 = new com.tencent.mm.plugin.appbrand.k6$$e
                    r4.<init>()
                    com.tencent.mm.plugin.appbrand.j7 r1 = new com.tencent.mm.plugin.appbrand.j7
                    r1.<init>(r0)
                    boolean r5 = r0.q0()
                    r6 = 0
                    if (r5 == 0) goto L3a
                    java.lang.String r5 = "destroyed"
                    r1.invoke(r5)
                    goto L70
                L3a:
                    boolean r5 = r0.o0()
                    if (r5 != 0) goto L59
                    h21.r r5 = r0.P()
                    if (r5 != 0) goto L4c
                    java.lang.String r5 = "NULL appConfig"
                    r1.invoke(r5)
                    goto L70
                L4c:
                    java.lang.String r1 = r0.X()
                    java.lang.String r1 = ue.a0.a(r1)
                    h21.f r1 = r5.c(r1)
                    goto L76
                L59:
                    com.tencent.mm.plugin.appbrand.page.l5 r5 = r0.d0()
                    if (r5 != 0) goto L65
                    java.lang.String r5 = "NULL pageContainer"
                    r1.invoke(r5)
                    goto L70
                L65:
                    com.tencent.mm.plugin.appbrand.page.u2 r5 = r5.getCurrentPage()
                    if (r5 != 0) goto L72
                    java.lang.String r5 = "NULL currentPage"
                    r1.invoke(r5)
                L70:
                    r1 = r6
                    goto L76
                L72:
                    h21.f r1 = r5.getPageConfig()
                L76:
                    boolean r5 = r0.q0()
                    if (r5 == 0) goto L88
                    java.lang.String r0 = r0.f70470m
                    java.lang.Object[] r0 = new java.lang.Object[]{r0}
                    java.lang.String r1 = "mayRequestOrientation mFinished is true return,mAppId:%s"
                    com.tencent.mm.sdk.platformtools.m2.j(r3, r1, r0)
                    goto Ldd
                L88:
                    boolean r3 = r0.L1()
                    nb1.m r5 = nb1.m.PORTRAIT
                    if (r3 == 0) goto L9d
                    h21.r r1 = r0.P()
                    h21.c r1 = r1.f258356r
                    java.lang.String r1 = r1.f258127a
                    nb1.m r6 = nb1.m.c(r1)
                    goto Lce
                L9d:
                    if (r1 != 0) goto Lac
                    boolean r1 = r0.f70497z1
                    if (r1 != 0) goto La4
                    goto Lce
                La4:
                    java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                    java.lang.String r1 = "page config should not be NULL!!"
                    r0.<init>(r1)
                    throw r0
                Lac:
                    com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC r3 = r0.a0()
                    com.tencent.mm.plugin.appbrand.config.HalfScreenConfig r3 = r3.D1
                    java.lang.String r6 = "halfScreenConfig"
                    kotlin.jvm.internal.o.f(r3, r6)
                    boolean r6 = r3.c()
                    if (r6 == 0) goto Lc4
                    h21.e2 r6 = h21.e2.f258156e
                    h21.e2 r3 = r3.D
                    if (r3 != r6) goto Lc4
                    r2 = 1
                Lc4:
                    if (r2 == 0) goto Lc8
                    r6 = r5
                    goto Lce
                Lc8:
                    java.lang.String r1 = r1.f258328m
                    nb1.m r6 = nb1.m.c(r1)
                Lce:
                    nb1.g r0 = r0.k0()
                    nb1.n r0 = r0.getOrientationHandler()
                    if (r6 != 0) goto Ld9
                    goto Lda
                Ld9:
                    r5 = r6
                Lda:
                    r0.b(r5, r4)
                Ldd:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.k6$$d.run():void");
            }
        }.run();
        return oh5.f0.f319900a;
    }
}
