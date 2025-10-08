package com.tencent.mm.app;

import java.util.concurrent.Callable;

/* loaded from: classes6.dex */
public final /* synthetic */ class q3$$c1 implements Callable {
    /* JADX WARN: Can't wrap try/catch for region: R(15:0|2|(4:42|3|(1:5)(1:7)|8)|11|(3:40|12|(1:14)(1:15))|(3:38|16|17)|46|23|24|44|27|(1:35)(2:31|32)|36|37|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00af, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00b0, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMCrashReporter", "get accessibilityInfo error, %s", r7.getMessage());
        r10 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00dc, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00dd, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMCrashReporter", "get webview url error, %s", r0.getMessage());
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ea A[PHI: r5
  0x00ea: PHI (r5v2 java.lang.String) = (r5v1 java.lang.String), (r5v3 java.lang.String), (r5v3 java.lang.String) binds: [B:34:0x00dd, B:28:0x00ca, B:30:0x00d2] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object call() {
        /*
            r12 = this;
            java.lang.String r0 = "weapp_name"
            java.lang.String r1 = ";"
            java.lang.String r2 = ":"
            java.lang.String r3 = "weapp_id"
            java.lang.String r4 = "MicroMsg.MMCrashReporter"
            java.lang.String r5 = ""
            java.lang.Class<yr.h3> r6 = yr.h3.class
            bv4.m r6 = bv4.n0.c(r6)
            yr.h3 r6 = (yr.h3) r6
            xr.a r6 = (xr.a) r6
            r6.getClass()
            j21.f r6 = j21.f.f276188a
            java.lang.String r6 = r6.a()
            boolean r7 = r6.contains(r3)     // Catch: java.lang.Throwable -> L6b
            if (r7 == 0) goto L68
            int r7 = r6.indexOf(r3)     // Catch: java.lang.Throwable -> L6b
            int r7 = r6.indexOf(r2, r7)     // Catch: java.lang.Throwable -> L6b
            int r7 = r7 + 1
            int r3 = r6.indexOf(r3)     // Catch: java.lang.Throwable -> L6b
            int r3 = r6.indexOf(r1, r3)     // Catch: java.lang.Throwable -> L6b
            java.lang.String r3 = r6.substring(r7, r3)     // Catch: java.lang.Throwable -> L6b
            int r7 = r6.indexOf(r0)     // Catch: java.lang.Throwable -> L6b
            int r2 = r6.indexOf(r2, r7)     // Catch: java.lang.Throwable -> L6b
            int r2 = r2 + 1
            int r0 = r6.indexOf(r0)     // Catch: java.lang.Throwable -> L6b
            int r0 = r6.indexOf(r1, r0)     // Catch: java.lang.Throwable -> L6b
            java.lang.String r0 = r6.substring(r2, r0)     // Catch: java.lang.Throwable -> L6b
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6b
            r1.<init>()     // Catch: java.lang.Throwable -> L6b
            r1.append(r3)     // Catch: java.lang.Throwable -> L6b
            java.lang.String r2 = "-"
            r1.append(r2)     // Catch: java.lang.Throwable -> L6b
            r1.append(r0)     // Catch: java.lang.Throwable -> L6b
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L6b
            goto L69
        L68:
            r0 = r5
        L69:
            r6 = r0
            goto L7a
        L6b:
            r0 = move-exception
            java.lang.String r0 = r0.getMessage()
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "get weappInfo error, %s"
            com.tencent.mm.sdk.platformtools.m2.e(r4, r1, r0)
            r6 = r5
        L7a:
            r0 = 0
            android.content.Context r1 = com.tencent.mm.sdk.platformtools.a3.f181960a     // Catch: java.lang.Throwable -> L92
            int r2 = org.xwalk.core.XWalkEnvironment.d()     // Catch: java.lang.Throwable -> L92
            if (r2 <= 0) goto L84
            goto L88
        L84:
            int r2 = com.tencent.xweb.z2.f(r1)     // Catch: java.lang.Throwable -> L92
        L88:
            int r1 = gg5.f.e()     // Catch: java.lang.Throwable -> L90
            r3 = 20250904(0x1350118, float:3.3245234E-38)
            goto La3
        L90:
            r1 = move-exception
            goto L94
        L92:
            r1 = move-exception
            r2 = r0
        L94:
            java.lang.String r1 = r1.getMessage()
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r3 = "get xweb info error, %s"
            com.tencent.mm.sdk.platformtools.m2.e(r4, r3, r1)
            r1 = r0
            r3 = r1
        La3:
            com.tencent.mm.sdk.platformtools.r4 r7 = com.tencent.mm.sdk.platformtools.r4.G()     // Catch: java.lang.Throwable -> Laf
            java.lang.String r8 = "Matrix-AccInfo"
            java.lang.String r7 = r7.t(r8, r5)     // Catch: java.lang.Throwable -> Laf
            r10 = r7
            goto Lbe
        Laf:
            r7 = move-exception
            java.lang.String r7 = r7.getMessage()
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            java.lang.String r8 = "get accessibilityInfo error, %s"
            com.tencent.mm.sdk.platformtools.m2.e(r4, r8, r7)
            r10 = r5
        Lbe:
            com.tencent.mm.sdk.platformtools.r4 r7 = com.tencent.mm.sdk.platformtools.r4.G()     // Catch: java.lang.Throwable -> Ldc
            java.lang.String r8 = "webview_url_prefs_url"
            r9 = 0
            java.lang.String r5 = r7.getString(r8, r9)     // Catch: java.lang.Throwable -> Ldc
            if (r5 == 0) goto Lea
            int r7 = r5.length()     // Catch: java.lang.Throwable -> Ldc
            r8 = 120(0x78, float:1.68E-43)
            if (r7 <= r8) goto Lea
            r7 = 119(0x77, float:1.67E-43)
            java.lang.String r0 = r5.substring(r0, r7)     // Catch: java.lang.Throwable -> Ldc
            r11 = r0
            goto Leb
        Ldc:
            r0 = move-exception
            java.lang.String r0 = r0.getMessage()
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r7 = "get webview url error, %s"
            com.tencent.mm.sdk.platformtools.m2.e(r4, r7, r0)
        Lea:
            r11 = r5
        Leb:
            java.lang.String r7 = java.lang.String.valueOf(r2)
            java.lang.String r8 = java.lang.String.valueOf(r1)
            java.lang.String r9 = java.lang.String.valueOf(r3)
            java.lang.String[] r0 = new java.lang.String[]{r6, r7, r8, r9, r10, r11}
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.app.q3$$c1.call():java.lang.Object");
    }
}
