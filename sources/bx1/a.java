package bx1;

/* loaded from: classes8.dex */
public abstract class a implements b {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0042 A[DONT_GENERATE, PHI: r6 r10
  0x0042: PHI (r6v3 java.lang.Object) = (r6v1 java.lang.Object), (r6v4 java.lang.Object) binds: [B:69:0x006e, B:55:0x0040] A[DONT_GENERATE, DONT_INLINE]
  0x0042: PHI (r10v5 com.eclipsesource.mmv8.V8Object) = (r10v7 com.eclipsesource.mmv8.V8Object), (r10v8 com.eclipsesource.mmv8.V8Object) binds: [B:69:0x006e, B:55:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.eclipsesource.mmv8.JavaCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(com.eclipsesource.mmv8.V8Object r10, com.eclipsesource.mmv8.V8Array r11) {
        /*
            r9 = this;
            java.lang.String r0 = "EdgeComputingJsApiBase"
            java.lang.String r1 = "[EdgeComputingJsApiBase] invoke type : "
            java.lang.String r2 = "[EdgeComputingJsApiBase] invoke throw Exception e : "
            r3 = 0
            if (r11 != 0) goto La
            return r3
        La:
            long r4 = android.os.SystemClock.uptimeMillis()     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4a
            java.lang.Object r6 = r9.b(r11)     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4a
            long r7 = android.os.SystemClock.uptimeMillis()     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L48
            long r7 = r7 - r4
            int r4 = r9.getType()     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L48
            xw1.a.c(r7, r4)     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L48
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L48
            r4.<init>(r1)     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L48
            int r1 = r9.getType()     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L48
            r4.append(r1)     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L48
            java.lang.String r1 = r4.toString()     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L48
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r3)     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L48
            if (r10 == 0) goto L3c
            boolean r0 = r10.isReleased()
            if (r0 != 0) goto L3c
            r10.release()
        L3c:
            boolean r10 = r11.isReleased()
            if (r10 != 0) goto L71
        L42:
            r11.release()
            goto L71
        L46:
            r1 = move-exception
            goto L4c
        L48:
            r0 = move-exception
            goto L72
        L4a:
            r1 = move-exception
            r6 = r3
        L4c:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L48
            r4.<init>(r2)     // Catch: java.lang.Throwable -> L48
            java.lang.String r1 = r1.getMessage()     // Catch: java.lang.Throwable -> L48
            r4.append(r1)     // Catch: java.lang.Throwable -> L48
            java.lang.String r1 = r4.toString()     // Catch: java.lang.Throwable -> L48
            com.tencent.mm.sdk.platformtools.m2.e(r0, r1, r3)     // Catch: java.lang.Throwable -> L48
            if (r10 == 0) goto L6a
            boolean r0 = r10.isReleased()
            if (r0 != 0) goto L6a
            r10.release()
        L6a:
            boolean r10 = r11.isReleased()
            if (r10 != 0) goto L71
            goto L42
        L71:
            return r6
        L72:
            if (r10 == 0) goto L7d
            boolean r1 = r10.isReleased()
            if (r1 != 0) goto L7d
            r10.release()
        L7d:
            boolean r10 = r11.isReleased()
            if (r10 != 0) goto L86
            r11.release()
        L86:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: bx1.a.invoke(com.eclipsesource.mmv8.V8Object, com.eclipsesource.mmv8.V8Array):java.lang.Object");
    }
}
