package je3;

/* loaded from: classes6.dex */
public class c implements Runnable {
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0051, code lost:
    
        if (java.lang.Long.valueOf(r3[0], 16).longValue() >= 3221225472L) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0054, code lost:
    
        r2.close();
        r0 = 4;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            r7 = this;
            r0 = 0
            java.lang.String r1 = "MicroMsg.performance.Utils"
            java.lang.String r2 = "[MEM] detectMaps"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r0)
            r0 = 0
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L67
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L67
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L67
            java.lang.String r5 = "/proc/self/maps"
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L67
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L67
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L67
        L1a:
            java.lang.String r3 = r2.readLine()     // Catch: java.lang.Throwable -> L5d
            if (r3 == 0) goto L59
            java.lang.String r4 = "[stack]"
            boolean r4 = r3.endsWith(r4)     // Catch: java.lang.Throwable -> L5d
            if (r4 == 0) goto L1a
            java.lang.String r4 = " "
            java.lang.String[] r3 = r3.split(r4)     // Catch: java.lang.Throwable -> L5d
            int r4 = r3.length     // Catch: java.lang.Throwable -> L5d
            r5 = 1
            if (r4 < r5) goto L1a
            r3 = r3[r0]     // Catch: java.lang.Throwable -> L5d
            java.lang.String r4 = "-"
            java.lang.String[] r3 = r3.split(r4)     // Catch: java.lang.Throwable -> L5d
            int r4 = r3.length     // Catch: java.lang.Throwable -> L5d
            r5 = 2
            if (r4 != r5) goto L1a
            r3 = r3[r0]     // Catch: java.lang.Throwable -> L5d
            r4 = 16
            java.lang.Long r3 = java.lang.Long.valueOf(r3, r4)     // Catch: java.lang.Throwable -> L5d
            long r3 = r3.longValue()     // Catch: java.lang.Throwable -> L5d
            r5 = 3221225472(0xc0000000, double:1.591496843E-314)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 >= 0) goto L54
            goto L59
        L54:
            r2.close()     // Catch: java.lang.Throwable -> L67
            r0 = 4
            goto L70
        L59:
            r2.close()     // Catch: java.lang.Throwable -> L67
            goto L6f
        L5d:
            r3 = move-exception
            r2.close()     // Catch: java.lang.Throwable -> L62
            goto L66
        L62:
            r2 = move-exception
            r3.addSuppressed(r2)     // Catch: java.lang.Throwable -> L67
        L66:
            throw r3     // Catch: java.lang.Throwable -> L67
        L67:
            r2 = move-exception
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.String r3 = "MEM detectMaps failed"
            com.tencent.mm.sdk.platformtools.m2.n(r1, r2, r3, r0)
        L6f:
            r0 = 3
        L70:
            je3.d.f279583c = r0
            com.tencent.mm.sdk.platformtools.r4 r0 = je3.d.f279581a
            java.lang.String r2 = je3.d.f279582b
            int r3 = je3.d.f279583c
            r0.x(r2, r3)
            int r0 = je3.d.f279583c
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r2 = "[MEM] detectMaps = %d"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: je3.c.run():void");
    }
}
