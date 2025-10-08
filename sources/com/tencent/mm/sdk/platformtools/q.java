package com.tencent.mm.sdk.platformtools;

/* loaded from: classes11.dex */
public class q implements n3 {

    /* renamed from: d */
    public boolean f182436d = false;

    /* renamed from: e */
    public long f182437e = 0;

    /* JADX WARN: Can't wrap try/catch for region: R(9:50|78|51|52|(2:73|53)|62|76|63|67) */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00a2, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00a3, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.BitmapTracer", r1, "", new java.lang.Object[0]);
     */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean handleMessage(android.os.Message r11) throws java.lang.Throwable {
        /*
            r10 = this;
            java.lang.String r11 = ""
            java.util.WeakHashMap r0 = com.tencent.mm.sdk.platformtools.t.f182494a
            java.lang.Runtime r0 = java.lang.Runtime.getRuntime()
            long r1 = r0.totalMemory()
            long r3 = r0.freeMemory()
            long r5 = r0.maxMemory()
            long r1 = r1 - r3
            java.lang.String r0 = com.tencent.mm.sdk.platformtools.t.a(r1)
            java.lang.String r3 = com.tencent.mm.sdk.platformtools.t.a(r3)
            java.lang.String r4 = com.tencent.mm.sdk.platformtools.t.a(r5)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r3, r4}
            java.lang.String r3 = "MicroMsg.BitmapTracer"
            java.lang.String r4 = "Memory level: %s (+%s) / %s"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r4, r0)
            boolean r0 = r10.f182436d
            r4 = 1
            if (r0 != 0) goto Lb1
            r5 = 209715200(0xc800000, double:1.036130757E-315)
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 <= 0) goto Lb1
            long r0 = java.lang.System.currentTimeMillis()
            long r5 = r10.f182437e
            long r5 = r0 - r5
            r7 = 180000(0x2bf20, double:8.8932E-319)
            int r2 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r2 <= 0) goto L4d
            java.lang.System.gc()
            r10.f182437e = r0
            return r4
        L4d:
            r0 = 0
            r1 = 0
            java.io.PrintWriter r2 = new java.io.PrintWriter     // Catch: java.lang.Throwable -> L7b java.lang.Exception -> L7d
            java.util.zip.GZIPOutputStream r5 = new java.util.zip.GZIPOutputStream     // Catch: java.lang.Throwable -> L7b java.lang.Exception -> L7d
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7b java.lang.Exception -> L7d
            r6.<init>()     // Catch: java.lang.Throwable -> L7b java.lang.Exception -> L7d
            java.lang.String r7 = vj0.b.D()     // Catch: java.lang.Throwable -> L7b java.lang.Exception -> L7d
            r6.append(r7)     // Catch: java.lang.Throwable -> L7b java.lang.Exception -> L7d
            java.lang.String r7 = "BitmapTraces.txt.gz"
            r6.append(r7)     // Catch: java.lang.Throwable -> L7b java.lang.Exception -> L7d
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L7b java.lang.Exception -> L7d
            java.io.OutputStream r6 = com.tencent.mm.vfs.w6.L(r6, r0)     // Catch: java.lang.Throwable -> L7b java.lang.Exception -> L7d
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L7b java.lang.Exception -> L7d
            r2.<init>(r5)     // Catch: java.lang.Throwable -> L7b java.lang.Exception -> L7d
            r5 = 0
            r1 = -1
            com.tencent.mm.sdk.platformtools.t.b(r2, r5, r1)     // Catch: java.lang.Exception -> L79 java.lang.Throwable -> Lab
            goto L86
        L79:
            r1 = move-exception
            goto L81
        L7b:
            r11 = move-exception
            goto Lad
        L7d:
            r2 = move-exception
            r9 = r2
            r2 = r1
            r1 = r9
        L81:
            java.lang.Object[] r5 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> Lab
            com.tencent.mm.sdk.platformtools.m2.n(r3, r1, r11, r5)     // Catch: java.lang.Throwable -> Lab
        L86:
            com.tencent.mm.sdk.platformtools.x8.v1(r2)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> La2
            r1.<init>()     // Catch: java.lang.Exception -> La2
            java.lang.String r2 = vj0.b.D()     // Catch: java.lang.Exception -> La2
            r1.append(r2)     // Catch: java.lang.Exception -> La2
            java.lang.String r2 = "Memory.hprof"
            r1.append(r2)     // Catch: java.lang.Exception -> La2
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> La2
            android.os.Debug.dumpHprofData(r1)     // Catch: java.lang.Exception -> La2
            goto La8
        La2:
            r1 = move-exception
            java.lang.Object[] r0 = new java.lang.Object[r0]
            com.tencent.mm.sdk.platformtools.m2.n(r3, r1, r11, r0)
        La8:
            r10.f182436d = r4
            goto Lb1
        Lab:
            r11 = move-exception
            r1 = r2
        Lad:
            com.tencent.mm.sdk.platformtools.x8.v1(r1)
            throw r11
        Lb1:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.sdk.platformtools.q.handleMessage(android.os.Message):boolean");
    }
}
