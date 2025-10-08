package com.tencent.mm.network;

/* loaded from: classes4.dex */
public final class q2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f67986d;

    /* renamed from: e */
    public final /* synthetic */ int f67987e;

    /* renamed from: f */
    public final /* synthetic */ String f67988f;

    public q2(String str, int i16, String str2) {
        this.f67986d = str;
        this.f67987e = i16;
        this.f67988f = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e2  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() throws java.lang.Throwable {
        /*
            r17 = this;
            r1 = r17
            java.lang.String r2 = r1.f67986d
            int r3 = r1.f67987e
            java.util.concurrent.atomic.AtomicInteger r0 = com.tencent.mm.network.r2.f67993a
            r0.incrementAndGet()
            long r4 = java.lang.System.currentTimeMillis()
            r6 = 0
            r7 = 0
            java.net.URL r0 = new java.net.URL     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L44
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L44
            java.net.URLConnection r0 = r0.openConnection()     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L44
            java.lang.String r8 = "null cannot be cast to non-null type java.net.HttpURLConnection"
            kotlin.jvm.internal.o.e(r0, r8)     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L44
            r8 = r0
            java.net.HttpURLConnection r8 = (java.net.HttpURLConnection) r8     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L44
            java.lang.String r0 = "GET"
            r8.setRequestMethod(r0)     // Catch: java.lang.Exception -> L3f java.lang.Throwable -> Lde
            int r0 = r3 * 1000
            r8.setConnectTimeout(r0)     // Catch: java.lang.Exception -> L3f java.lang.Throwable -> Lde
            int r0 = r3 * 1000
            r8.setReadTimeout(r0)     // Catch: java.lang.Exception -> L3f java.lang.Throwable -> Lde
            r8.setUseCaches(r7)     // Catch: java.lang.Exception -> L3f java.lang.Throwable -> Lde
            int r0 = r8.getResponseCode()     // Catch: java.lang.Exception -> L3f java.lang.Throwable -> Lde
            r8.disconnect()
            java.lang.String r8 = ""
            goto L56
        L3f:
            r0 = move-exception
            goto L46
        L41:
            r0 = move-exception
            goto Le0
        L44:
            r0 = move-exception
            r8 = r6
        L46:
            java.lang.String r0 = r0.getLocalizedMessage()     // Catch: java.lang.Throwable -> Lde
            java.lang.String r9 = "getLocalizedMessage(...)"
            kotlin.jvm.internal.o.f(r0, r9)     // Catch: java.lang.Throwable -> Lde
            if (r8 == 0) goto L54
            r8.disconnect()
        L54:
            r8 = r0
            r0 = r7
        L56:
            long r9 = java.lang.System.currentTimeMillis()
            long r9 = r9 - r4
            android.content.Context r4 = com.tencent.mm.sdk.platformtools.a3.f181960a
            boolean r4 = com.tencent.mm.sdk.platformtools.w4.s(r4)
            java.lang.String r11 = r1.f67988f
            java.lang.String r12 = ","
            java.lang.String r13 = ";"
            r14 = 0
            r15 = 4
            r16 = 0
            java.lang.String r5 = wk5.i0.t(r11, r12, r13, r14, r15, r16)
            java.lang.String r11 = ","
            java.lang.String r12 = ";"
            java.lang.String r8 = wk5.i0.r(r8, r11, r12, r7)
            int r11 = r8.length()
            if (r11 != 0) goto L7f
            r11 = 1
            goto L80
        L7f:
            r11 = r7
        L80:
            if (r11 == 0) goto L83
            goto L84
        L83:
            r7 = -1
        L84:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r11.append(r5)
            r5 = 44
            r11.append(r5)
            r11.append(r2)
            r11.append(r5)
            r11.append(r3)
            r11.append(r5)
            r11.append(r7)
            r11.append(r5)
            r11.append(r8)
            r11.append(r5)
            r11.append(r0)
            r11.append(r5)
            r11.append(r9)
            java.lang.String r0 = ",HTTP,"
            r11.append(r0)
            r11.append(r4)
            java.lang.String r0 = r11.toString()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "http check result:"
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "MMNetCheck"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r2, r6)
            ql3.f r2 = ql3.f.INSTANCE
            r3 = 26167(0x6637, float:3.6668E-41)
            r2.kvStat(r3, r0)
            java.util.concurrent.atomic.AtomicInteger r0 = com.tencent.mm.network.r2.f67993a
            r0.decrementAndGet()
            return
        Lde:
            r0 = move-exception
            r6 = r8
        Le0:
            if (r6 == 0) goto Le5
            r6.disconnect()
        Le5:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.network.q2.run():void");
    }
}
