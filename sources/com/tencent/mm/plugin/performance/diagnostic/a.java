package com.tencent.mm.plugin.performance.diagnostic;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class a implements g {

    /* renamed from: a, reason: collision with root package name */
    public static final a f144106a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static volatile boolean[] f144107b = {false};

    /* renamed from: c, reason: collision with root package name */
    public static boolean f144108c = true;

    /* JADX WARN: Removed duplicated region for block: B:23:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(qg.c0 r13) {
        /*
            Method dump skipped, instructions count: 439
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.performance.diagnostic.a.a(qg.c0):void");
    }

    public static boolean b(boolean z16) {
        m2.j("MicroMsg.BacktraceLogic", "setup WeChatBacktrace", null);
        if (f144107b[0]) {
            return true;
        }
        synchronized (f144107b) {
            if (f144107b[0]) {
                return true;
            }
            f144107b[0] = c(z16);
            return f144107b[0];
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean c(boolean r4) {
        /*
            java.lang.String r0 = com.tencent.mm.sdk.platformtools.z.f182616a
            boolean r0 = vs4.c.a()
            java.lang.Class<iw1.e0> r1 = iw1.e0.class
            r2 = 1
            r3 = 0
            if (r4 != 0) goto L21
            if (r0 != 0) goto L21
            bv4.m r4 = bv4.n0.c(r1)
            iw1.e0 r4 = (iw1.e0) r4
            iw1.d0 r0 = iw1.d0.clicfg_wechat_backtrace_enable
            oy1.e r4 = (oy1.e) r4
            boolean r4 = r4.Na(r0, r3)
            if (r4 == 0) goto L1f
            goto L21
        L1f:
            r4 = r3
            goto L22
        L21:
            r4 = r2
        L22:
            java.lang.String r0 = "MicroMsg.BacktraceLogic"
            if (r4 != 0) goto L2d
            r4 = 0
            java.lang.String r1 = "WeChat backtrace not enabled"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r4)
            return r3
        L2d:
            bv4.m r4 = bv4.n0.c(r1)
            iw1.e0 r4 = (iw1.e0) r4
            iw1.d0 r1 = iw1.d0.clicfg_pthread_hook_with_quikcen
            oy1.e r4 = (oy1.e) r4
            boolean r4 = r4.Na(r1, r3)
            com.tencent.mm.plugin.performance.diagnostic.a.f144108c = r4
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            java.lang.String r1 = "WeChat backtrace enabled, pthread quicken %s."
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r4)
            qg.g0 r4 = qg.e0.f336628a
            rg0.a0 r0 = rg0.j1.p()
            vg0.b r0 = r0.a()
            vg0.c r0 = (vg0.c) r0
            android.app.Application r0 = r0.f381490c
            monitor-enter(r4)
            qg.c0 r1 = r4.f336637c     // Catch: java.lang.Throwable -> L99
            if (r1 == 0) goto L61
            qg.c0 r0 = r4.f336637c     // Catch: java.lang.Throwable -> L99
            monitor-exit(r4)
            goto L6d
        L61:
            qg.c0 r1 = new qg.c0     // Catch: java.lang.Throwable -> L99
            r1.<init>(r0, r4)     // Catch: java.lang.Throwable -> L99
            r4.f336637c = r1     // Catch: java.lang.Throwable -> L99
            r4.f336635a = r2     // Catch: java.lang.Throwable -> L99
            qg.c0 r0 = r4.f336637c     // Catch: java.lang.Throwable -> L99
            monitor-exit(r4)
        L6d:
            boolean r4 = com.tencent.mm.sdk.platformtools.z.f182626k
            if (r4 == 0) goto L89
            qg.d0 r4 = qg.d0.Fp
            boolean r1 = r0.f336616n
            if (r1 == 0) goto L78
            goto L7a
        L78:
            r0.f336605c = r4
        L7a:
            boolean r4 = com.tencent.mm.plugin.performance.diagnostic.a.f144108c
            if (r4 == 0) goto L95
            a(r0)
            boolean r4 = r0.f336616n
            if (r4 == 0) goto L86
            goto L95
        L86:
            r0.f336607e = r2
            goto L95
        L89:
            a(r0)
            qg.d0 r4 = qg.d0.Quicken
            boolean r1 = r0.f336616n
            if (r1 == 0) goto L93
            goto L95
        L93:
            r0.f336605c = r4
        L95:
            r0.a()
            return r2
        L99:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.performance.diagnostic.a.c(boolean):boolean");
    }
}
