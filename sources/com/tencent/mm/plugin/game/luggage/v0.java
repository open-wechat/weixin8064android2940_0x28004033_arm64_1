package com.tencent.mm.plugin.game.luggage;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public abstract class v0 {
    public static void a(zc.o0 o0Var, String str) {
        if (x8.K0(str)) {
            return;
        }
        com.tencent.mm.ipcinvoker.w0.c(true, new t0(o0Var, str));
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b(zc.o0 r4, java.lang.String r5, boolean r6) {
        /*
            com.tencent.mm.game.report.api.GameWebPerformanceInfo r0 = com.tencent.mm.game.report.api.GameWebPerformanceInfo.b(r5)
            long r1 = java.lang.System.currentTimeMillis()
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r2 = "MicroMsg.LuggageGetA8KeyUtil"
            java.lang.String r3 = "getA8Key begin, time: %d"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r3, r1)
            long r1 = java.lang.System.currentTimeMillis()
            r0.G = r1
            com.tencent.mm.plugin.webview.permission.d r1 = new com.tencent.mm.plugin.webview.permission.d
            r1.<init>()
            com.tencent.mm.plugin.game.luggage.r0 r2 = new com.tencent.mm.plugin.game.luggage.r0
            r2.<init>(r0, r4)
            monitor-enter(r1)
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L43
            r0 = -1
            r3 = 0
            r1.t(r5, r3, r0, r2)     // Catch: java.lang.Throwable -> L40
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L43
            monitor-exit(r1)
            if (r6 == 0) goto L3f
            int r4 = r4.hashCode()
            java.util.concurrent.ConcurrentHashMap r5 = com.tencent.mm.plugin.webview.permission.k.f173373a
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r5.put(r4, r1)
        L3f:
            return
        L40:
            r4 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L43
            throw r4     // Catch: java.lang.Throwable -> L43
        L43:
            r4 = move-exception
            monitor-exit(r1)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.luggage.v0.b(zc.o0, java.lang.String, boolean):void");
    }
}
