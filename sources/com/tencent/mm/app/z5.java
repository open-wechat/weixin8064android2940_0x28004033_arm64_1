package com.tencent.mm.app;

/* loaded from: classes11.dex */
public class z5 extends d6 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f51282d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f51283e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f51284f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g6 f51285g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z5(g6 g6Var, String str, boolean z16, boolean z17) {
        super(g6Var, null);
        this.f51285g = g6Var;
        this.f51282d = str;
        this.f51283e = z16;
        this.f51284f = z17;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(android.view.View r13) {
        /*
            r12 = this;
            java.lang.String r0 = r12.f51282d
            java.lang.String r1 = "com.tencent.mm.ui.LauncherUI"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L11
            com.tencent.mm.app.g6 r0 = r12.f51285g
            com.tencent.mm.app.f6 r1 = com.tencent.mm.app.f6.UNTIL_LAUNCHER_UI_FIRST_FRAME_END
            r0.h(r1)
        L11:
            com.tencent.mm.app.g6 r0 = r12.f51285g
            r0.getClass()
            long r0 = android.os.SystemClock.elapsedRealtime()
            long r2 = android.os.SystemClock.uptimeMillis()
            boolean r4 = r12.f51283e
            com.tencent.mm.app.g6 r5 = r12.f51285g
            if (r4 == 0) goto L27
            long r5 = r5.f50806h
            goto L29
        L27:
            long r5 = r5.f50808m
        L29:
            if (r4 == 0) goto L33
            com.tencent.mm.app.g6 r4 = r12.f51285g
            long r8 = r4.f50806h
            long r10 = r4.f50805g
            long r8 = r8 - r10
            goto L35
        L33:
            r8 = 0
        L35:
            long r6 = r0 - r5
            com.tencent.mm.app.g6 r0 = r12.f51285g
            com.tencent.mm.app.e6 r0 = r0.F
            r1 = 1
            r4 = 0
            if (r0 == 0) goto L55
            com.tencent.mm.app.s2 r0 = (com.tencent.mm.app.s2) r0
            r0.getClass()
            rg0.g2 r0 = rg0.g2.INSTANCE
            boolean[] r5 = r0.f345500d
            monitor-enter(r5)
            boolean[] r0 = r0.f345500d     // Catch: java.lang.Throwable -> L52
            boolean r0 = r0[r4]     // Catch: java.lang.Throwable -> L52
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L52
            if (r0 == 0) goto L55
            r0 = r1
            goto L56
        L52:
            r0 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L52
            throw r0
        L55:
            r0 = r4
        L56:
            com.tencent.mm.app.g6 r5 = r12.f51285g
            r5.f50816u = r1
            com.tencent.mm.app.g6 r5 = r12.f51285g
            r5.f50815t = r1
            r5.f50814s = r4
            boolean r1 = r12.f51283e
            if (r1 == 0) goto L79
            long r10 = r5.f50807i
            long r2 = r2 - r10
            long r1 = r6 - r2
            r10 = 1000(0x3e8, double:4.94E-321)
            int r1 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            if (r1 <= 0) goto L79
            java.lang.String r0 = "MicroMsg.StartupCostReporter"
            java.lang.String r1 = "[tomys] Hibernate happened during startup, ignore report this time."
            java.lang.Object[] r2 = new java.lang.Object[r4]
            com.tencent.mm.app.b5.f(r0, r1, r2)
            return
        L79:
            rd5.u0 r10 = rd5.t0.f344539d
            com.tencent.mm.app.y5 r11 = new com.tencent.mm.app.y5
            r1 = r11
            r2 = r12
            r3 = r0
            r4 = r8
            r1.<init>(r2, r3, r4, r6)
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS
            r1 = 1
            long r0 = r0.toMillis(r1)
            rd5.t0 r10 = (rd5.t0) r10
            r10.j(r11, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.app.z5.b(android.view.View):void");
    }
}
