package tw3;

import kotlin.jvm.internal.q;

/* loaded from: classes8.dex */
public final class k extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final k f367551d = new k();

    public k() {
        super(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0036 A[Catch: all -> 0x00d7, TryCatch #0 {all -> 0x00d7, blocks: (B:4:0x001d, B:6:0x0025, B:8:0x002b, B:17:0x0057, B:19:0x0071, B:20:0x0074, B:22:0x007c, B:24:0x0082, B:26:0x00a3, B:28:0x00b3, B:29:0x00c2, B:13:0x0036, B:15:0x003c, B:16:0x003f), top: B:37:0x001d }] */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() {
        /*
            r5 = this;
            java.lang.String r0 = "invoke"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$startInner$1"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            java.lang.String r0 = "invoke"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$startInner$1"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            tw3.m r0 = tw3.m.f367553a
            java.lang.String r0 = "access$getThreadCreateLock$p"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            java.lang.Object r2 = tw3.m.f367559g
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            monitor-enter(r2)
            android.os.HandlerThread r0 = tw3.m.b()     // Catch: java.lang.Throwable -> Ld7
            r1 = 0
            r3 = 0
            if (r0 != 0) goto L36
            android.os.HandlerThread r0 = tw3.m.b()     // Catch: java.lang.Throwable -> Ld7
            if (r0 == 0) goto L33
            boolean r0 = r0.isAlive()     // Catch: java.lang.Throwable -> Ld7
            r4 = 1
            if (r0 != r4) goto L33
            goto L34
        L33:
            r4 = r1
        L34:
            if (r4 == 0) goto L57
        L36:
            android.os.HandlerThread r0 = tw3.m.b()     // Catch: java.lang.Throwable -> Ld7
            if (r0 == 0) goto L3f
            r0.quitSafely()     // Catch: java.lang.Throwable -> Ld7
        L3f:
            java.lang.String r0 = "access$setSpanThread$p"
            java.lang.String r4 = "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r4)     // Catch: java.lang.Throwable -> Ld7
            tw3.m.f367557e = r3     // Catch: java.lang.Throwable -> Ld7
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r4)     // Catch: java.lang.Throwable -> Ld7
            java.lang.String r0 = "access$setSpanHandler$p"
            java.lang.String r4 = "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r4)     // Catch: java.lang.Throwable -> Ld7
            tw3.m.f367558f = r3     // Catch: java.lang.Throwable -> Ld7
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r4)     // Catch: java.lang.Throwable -> Ld7
        L57:
            java.lang.String r0 = "SnsKeywordMatcher_Thread"
            int r4 = wd5.i.f391268b     // Catch: java.lang.Throwable -> Ld7
            android.os.HandlerThread r0 = wd5.f.a(r0, r1)     // Catch: java.lang.Throwable -> Ld7
            java.lang.String r1 = "access$setSpanThread$p"
            java.lang.String r4 = "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r1, r4)     // Catch: java.lang.Throwable -> Ld7
            tw3.m.f367557e = r0     // Catch: java.lang.Throwable -> Ld7
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r4)     // Catch: java.lang.Throwable -> Ld7
            android.os.HandlerThread r0 = tw3.m.b()     // Catch: java.lang.Throwable -> Ld7
            if (r0 == 0) goto L74
            r0.start()     // Catch: java.lang.Throwable -> Ld7
        L74:
            com.tencent.mm.sdk.platformtools.q3 r0 = new com.tencent.mm.sdk.platformtools.q3     // Catch: java.lang.Throwable -> Ld7
            android.os.HandlerThread r1 = tw3.m.b()     // Catch: java.lang.Throwable -> Ld7
            if (r1 == 0) goto L81
            android.os.Looper r1 = r1.getLooper()     // Catch: java.lang.Throwable -> Ld7
            goto L82
        L81:
            r1 = r3
        L82:
            r0.<init>(r1)     // Catch: java.lang.Throwable -> Ld7
            java.lang.String r1 = "access$setSpanHandler$p"
            java.lang.String r4 = "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r1, r4)     // Catch: java.lang.Throwable -> Ld7
            tw3.m.f367558f = r0     // Catch: java.lang.Throwable -> Ld7
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r4)     // Catch: java.lang.Throwable -> Ld7
            java.lang.String r0 = "MicroMsg.SnsKeywordMatcher"
            java.lang.String r1 = "start"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r3)     // Catch: java.lang.Throwable -> Ld7
            java.lang.Class<pp2.fa> r0 = pp2.fa.class
            bv4.m r0 = bv4.n0.c(r0)     // Catch: java.lang.Throwable -> Ld7
            pp2.fa r0 = (pp2.fa) r0     // Catch: java.lang.Throwable -> Ld7
            if (r0 == 0) goto Lc2
            tw3.m r0 = tw3.m.f367553a     // Catch: java.lang.Throwable -> Ld7
            java.lang.String r0 = "getOnStorageChange"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)     // Catch: java.lang.Throwable -> Ld7
            ht4.o0 r3 = tw3.m.f367561i     // Catch: java.lang.Throwable -> Ld7
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)     // Catch: java.lang.Throwable -> Ld7
            if (r3 == 0) goto Lc2
            java.lang.Class<dz0.w6> r0 = dz0.w6.class
            bv4.m r0 = bv4.n0.c(r0)     // Catch: java.lang.Throwable -> Ld7
            dz0.w6 r0 = (dz0.w6) r0     // Catch: java.lang.Throwable -> Ld7
            com.tencent.mm.plugin.finder.storage.uc0 r0 = r0.se()     // Catch: java.lang.Throwable -> Ld7
            r0.add(r3)     // Catch: java.lang.Throwable -> Ld7
        Lc2:
            tw3.m.c()     // Catch: java.lang.Throwable -> Ld7
            monitor-exit(r2)
            java.lang.String r0 = "invoke"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$startInner$1"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            oh5.f0 r0 = oh5.f0.f319900a
            java.lang.String r1 = "invoke"
            java.lang.String r2 = "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$startInner$1"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r2)
            return r0
        Ld7:
            r0 = move-exception
            monitor-exit(r2)
            java.lang.String r1 = "invoke"
            java.lang.String r2 = "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$startInner$1"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tw3.k.invoke():java.lang.Object");
    }
}
