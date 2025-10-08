package eg5;

/* loaded from: classes6.dex */
public abstract class g {
    /* JADX WARN: Removed duplicated region for block: B:33:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int a(android.content.Context r10, int r11) {
        /*
            java.io.File r0 = new java.io.File
            android.content.pm.ApplicationInfo r10 = r10.getApplicationInfo()
            java.lang.String r10 = r10.dataDir
            r0.<init>(r10)
            java.io.File[] r10 = r0.listFiles()
            r0 = -1
            java.lang.String r1 = "XWalkRuntimeRevertHelper"
            if (r10 != 0) goto L1b
            java.lang.String r10 = "revertToApkVer failed, files is null"
            gg5.w3.f(r1, r10)
            return r0
        L1b:
            int r2 = org.xwalk.core.XWalkEnvironment.h()
            int r3 = r10.length
            r4 = 0
            r6 = r0
            r5 = r4
            r7 = r5
        L24:
            r8 = 1
            if (r5 >= r3) goto L42
            r9 = r10[r5]
            int r9 = gg5.d1.e(r9)
            if (r9 >= 0) goto L30
            goto L3f
        L30:
            if (r9 != r11) goto L33
            r7 = r8
        L33:
            if (r9 > r11) goto L3f
            r8 = 2000(0x7d0, float:2.803E-42)
            if (r9 < r8) goto L3f
            if (r9 != r2) goto L3c
            goto L3f
        L3c:
            if (r9 <= r6) goto L3f
            r6 = r9
        L3f:
            int r5 = r5 + 1
            goto L24
        L42:
            if (r6 <= 0) goto L46
            r10 = r8
            goto L47
        L46:
            r10 = r4
        L47:
            java.lang.String r2 = "checkApkExist, no config file"
            if (r7 == 0) goto L64
            java.io.File r3 = gg5.d1.f(r11)
            if (r3 != 0) goto L56
            gg5.w3.c(r1, r2)
            r3 = r4
            goto L5a
        L56:
            boolean r3 = gg5.u.a(r11, r3)
        L5a:
            if (r3 == 0) goto L64
            java.lang.String r0 = "revertToApkVer checkApkExist targetApk exist"
            gg5.w3.f(r1, r0)
            r0 = r11
            goto L7c
        L64:
            java.io.File r3 = gg5.d1.f(r6)
            if (r3 != 0) goto L6e
            gg5.w3.c(r1, r2)
            goto L72
        L6e:
            boolean r4 = gg5.u.a(r6, r3)
        L72:
            if (r4 != 0) goto L7b
            java.lang.String r2 = "revertToApkVer nAvailableOldVer targetApk not exist"
            gg5.w3.f(r1, r2)
            goto L7c
        L7b:
            r0 = r6
        L7c:
            if (r0 != r11) goto L84
            r10 = 89
            gg5.t0.d(r10, r8)
            goto L99
        L84:
            if (r0 <= 0) goto L8c
            r10 = 90
            gg5.t0.d(r10, r8)
            goto L99
        L8c:
            if (r10 == 0) goto L94
            r10 = 92
            gg5.t0.d(r10, r8)
            goto L99
        L94:
            r10 = 91
            gg5.t0.d(r10, r8)
        L99:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "revert from:"
            r10.<init>(r11)
            int r2 = org.xwalk.core.XWalkEnvironment.h()
            r10.append(r2)
            java.lang.String r2 = " to:"
            r10.append(r2)
            r10.append(r0)
            java.lang.String r10 = r10.toString()
            gg5.w3.f(r1, r10)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>(r11)
            int r11 = org.xwalk.core.XWalkEnvironment.h()
            r10.append(r11)
            r10.append(r2)
            r10.append(r0)
            java.lang.String r10 = r10.toString()
            java.lang.String r11 = gg5.a.b()
            gg5.o3.e(r0, r10, r11)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: eg5.g.a(android.content.Context, int):int");
    }
}
