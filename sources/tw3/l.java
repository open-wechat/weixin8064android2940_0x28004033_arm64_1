package tw3;

import kotlin.jvm.internal.q;

/* loaded from: classes8.dex */
public final class l extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final l f367552d = new l();

    public l() {
        super(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0022  */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() {
        /*
            r5 = this;
            java.lang.String r0 = "invoke"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$stop$1"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            java.lang.String r0 = "invoke"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$stop$1"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            android.os.HandlerThread r0 = tw3.m.b()
            if (r0 != 0) goto L22
            java.lang.String r0 = "access$getSpanHandler$p"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            com.tencent.mm.sdk.platformtools.q3 r2 = tw3.m.f367558f
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            if (r2 == 0) goto Lbe
        L22:
            java.lang.String r0 = "access$getThreadCreateLock$p"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            java.lang.Object r2 = tw3.m.f367559g
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            monitor-enter(r2)
            java.lang.Class<pp2.fa> r0 = pp2.fa.class
            bv4.m r0 = bv4.n0.c(r0)     // Catch: java.lang.Throwable -> Lcf
            pp2.fa r0 = (pp2.fa) r0     // Catch: java.lang.Throwable -> Lcf
            if (r0 == 0) goto L58
            tw3.m r0 = tw3.m.f367553a     // Catch: java.lang.Throwable -> Lcf
            java.lang.String r0 = "getOnStorageChange"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)     // Catch: java.lang.Throwable -> Lcf
            ht4.o0 r3 = tw3.m.f367561i     // Catch: java.lang.Throwable -> Lcf
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)     // Catch: java.lang.Throwable -> Lcf
            if (r3 == 0) goto L58
            java.lang.Class<dz0.w6> r0 = dz0.w6.class
            bv4.m r0 = bv4.n0.c(r0)     // Catch: java.lang.Throwable -> Lcf
            dz0.w6 r0 = (dz0.w6) r0     // Catch: java.lang.Throwable -> Lcf
            com.tencent.mm.plugin.finder.storage.uc0 r0 = r0.se()     // Catch: java.lang.Throwable -> Lcf
            r0.remove(r3)     // Catch: java.lang.Throwable -> Lcf
        L58:
            java.lang.String r0 = "access$getSpanHandler$p"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)     // Catch: java.lang.Throwable -> Lcf
            com.tencent.mm.sdk.platformtools.q3 r3 = tw3.m.f367558f     // Catch: java.lang.Throwable -> Lcf
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)     // Catch: java.lang.Throwable -> Lcf
            r0 = 0
            if (r3 == 0) goto L6a
            r3.removeCallbacksAndMessages(r0)     // Catch: java.lang.Throwable -> Lcf
        L6a:
            android.os.HandlerThread r1 = tw3.m.b()     // Catch: java.lang.Throwable -> Lcf
            if (r1 == 0) goto L73
            r1.quitSafely()     // Catch: java.lang.Throwable -> Lcf
        L73:
            java.lang.String r1 = "access$setSpanThread$p"
            java.lang.String r3 = "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r1, r3)     // Catch: java.lang.Throwable -> Lcf
            tw3.m.f367557e = r0     // Catch: java.lang.Throwable -> Lcf
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r3)     // Catch: java.lang.Throwable -> Lcf
            java.lang.String r1 = "access$setSpanHandler$p"
            java.lang.String r3 = "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r1, r3)     // Catch: java.lang.Throwable -> Lcf
            tw3.m.f367558f = r0     // Catch: java.lang.Throwable -> Lcf
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r3)     // Catch: java.lang.Throwable -> Lcf
            java.lang.String r1 = "access$getMatchCache$p"
            java.lang.String r3 = "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r1, r3)     // Catch: java.lang.Throwable -> Lcf
            com.tencent.mm.sdk.platformtools.u2 r4 = tw3.m.f367554b     // Catch: java.lang.Throwable -> Lcf
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r3)     // Catch: java.lang.Throwable -> Lcf
            r1 = -1
            r4.c(r1)     // Catch: java.lang.Throwable -> Lcf
            java.util.HashMap r1 = tw3.m.a()     // Catch: java.lang.Throwable -> Lcf
            r1.clear()     // Catch: java.lang.Throwable -> Lcf
            wk5.t r1 = new wk5.t     // Catch: java.lang.Throwable -> Lcf
            java.lang.String r3 = ""
            r1.<init>(r3)     // Catch: java.lang.Throwable -> Lcf
            java.lang.String r3 = "access$setKeywordRegexs$p"
            java.lang.String r4 = "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r3, r4)     // Catch: java.lang.Throwable -> Lcf
            tw3.m.f367560h = r1     // Catch: java.lang.Throwable -> Lcf
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r4)     // Catch: java.lang.Throwable -> Lcf
            java.lang.String r1 = "MicroMsg.SnsKeywordMatcher"
            java.lang.String r3 = "stop"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r3, r0)     // Catch: java.lang.Throwable -> Lcf
            monitor-exit(r2)
        Lbe:
            java.lang.String r0 = "invoke"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$stop$1"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            oh5.f0 r0 = oh5.f0.f319900a
            java.lang.String r1 = "invoke"
            java.lang.String r2 = "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$stop$1"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r2)
            return r0
        Lcf:
            r0 = move-exception
            monitor-exit(r2)
            java.lang.String r1 = "invoke"
            java.lang.String r2 = "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$stop$1"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tw3.l.invoke():java.lang.Object");
    }
}
