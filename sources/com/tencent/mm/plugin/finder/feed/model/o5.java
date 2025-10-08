package com.tencent.mm.plugin.finder.feed.model;

/* loaded from: classes2.dex */
public final class o5 {
    public o5(kotlin.jvm.internal.i iVar) {
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.mm.plugin.finder.feed.model.FinderPoiFeedLoader a(wq4.kw5 r15, long r16, pp2.l8 r18, java.lang.Integer r19, java.lang.Integer r20, wq4.al2 r21, boolean r22, java.lang.String r23) {
        /*
            r14 = this;
            r0 = r15
            r1 = r20
            r2 = r23
            java.lang.String r3 = "bypassBuffer"
            kotlin.jvm.internal.o.g(r2, r3)
            r3 = 0
            if (r0 != 0) goto Le
            return r3
        Le:
            java.util.concurrent.locks.ReentrantLock r4 = com.tencent.mm.plugin.finder.feed.model.FinderPoiFeedLoader.C
            r4.lock()
            java.lang.String r5 = com.tencent.mm.plugin.finder.feed.model.u5.a(r15)     // Catch: java.lang.Throwable -> L4d
            java.util.HashMap r6 = com.tencent.mm.plugin.finder.feed.model.FinderPoiFeedLoader.B     // Catch: java.lang.Throwable -> L4d
            java.lang.Object r7 = r6.get(r5)     // Catch: java.lang.Throwable -> L4d
            com.tencent.mm.plugin.finder.feed.model.FinderPoiFeedLoader r7 = (com.tencent.mm.plugin.finder.feed.model.FinderPoiFeedLoader) r7     // Catch: java.lang.Throwable -> L4d
            if (r7 == 0) goto L4f
            long r8 = r7.f101689x     // Catch: java.lang.Throwable -> L4d
            r10 = 0
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 == 0) goto L4f
            long r8 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L4d
            r10 = 1000(0x3e8, float:1.401E-42)
            long r10 = (long) r10     // Catch: java.lang.Throwable -> L4d
            long r8 = r8 / r10
            long r10 = r7.f101689x     // Catch: java.lang.Throwable -> L4d
            long r8 = r8 - r10
            com.tencent.mm.repairer.config.location.RepairerConfigPOIDetailPrefetchListExpireSeconds r10 = new com.tencent.mm.repairer.config.location.RepairerConfigPOIDetailPrefetchListExpireSeconds     // Catch: java.lang.Throwable -> L4d
            r10.<init>()     // Catch: java.lang.Throwable -> L4d
            qy1.d r11 = qy1.d.g()     // Catch: java.lang.Throwable -> L4d
            java.lang.String r11 = r11.f(r10)     // Catch: java.lang.Throwable -> L4d
            long r12 = r10.f181741a     // Catch: java.lang.Throwable -> L4d
            long r10 = com.tencent.mm.sdk.platformtools.x8.F1(r11, r12)     // Catch: java.lang.Throwable -> L4d
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 <= 0) goto L4f
            r7 = r3
            goto L4f
        L4d:
            r0 = move-exception
            goto L96
        L4f:
            if (r1 == 0) goto L62
            if (r7 == 0) goto L5a
            int r8 = r7.f101680o     // Catch: java.lang.Throwable -> L4d
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Throwable -> L4d
            goto L5b
        L5a:
            r8 = r3
        L5b:
            boolean r8 = kotlin.jvm.internal.o.b(r8, r1)     // Catch: java.lang.Throwable -> L4d
            if (r8 != 0) goto L62
            goto L63
        L62:
            r3 = r7
        L63:
            if (r3 != 0) goto L92
            if (r22 == 0) goto L92
            com.tencent.mm.plugin.finder.feed.model.FinderPoiFeedLoader r3 = new com.tencent.mm.plugin.finder.feed.model.FinderPoiFeedLoader     // Catch: java.lang.Throwable -> L4d
            r7 = r21
            r3.<init>(r7)     // Catch: java.lang.Throwable -> L4d
            r7 = 1
            r3.f101690y = r7     // Catch: java.lang.Throwable -> L4d
            r3.onAlive()     // Catch: java.lang.Throwable -> L4d
            r3.f101673e = r0     // Catch: java.lang.Throwable -> L4d
            r0 = 0
            r3.f101677i = r0     // Catch: java.lang.Throwable -> L4d
            r7 = r16
            r3.f101681p = r7     // Catch: java.lang.Throwable -> L4d
            r7 = r18
            r3.f101674f = r7     // Catch: java.lang.Throwable -> L4d
            r7 = r19
            r3.f101675g = r7     // Catch: java.lang.Throwable -> L4d
            if (r1 == 0) goto L8b
            int r0 = r20.intValue()     // Catch: java.lang.Throwable -> L4d
        L8b:
            r3.f101680o = r0     // Catch: java.lang.Throwable -> L4d
            r3.f101691z = r2     // Catch: java.lang.Throwable -> L4d
            r6.put(r5, r3)     // Catch: java.lang.Throwable -> L4d
        L92:
            r4.unlock()
            return r3
        L96:
            java.util.concurrent.locks.ReentrantLock r1 = com.tencent.mm.plugin.finder.feed.model.FinderPoiFeedLoader.C
            r1.unlock()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.model.o5.a(wq4.kw5, long, pp2.l8, java.lang.Integer, java.lang.Integer, wq4.al2, boolean, java.lang.String):com.tencent.mm.plugin.finder.feed.model.FinderPoiFeedLoader");
    }
}
