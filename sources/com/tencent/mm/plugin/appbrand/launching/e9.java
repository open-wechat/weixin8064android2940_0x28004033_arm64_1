package com.tencent.mm.plugin.appbrand.launching;

/* loaded from: classes8.dex */
public final class e9 extends ht4.l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f79711e = {ht4.l0.getCreateSQLs(g9.I, "LaunchWxaAppRespTable")};

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f79712d;

    public e9(ht4.i0 i0Var) {
        super(i0Var, g9.I, "LaunchWxaAppRespTable", gl.d7.f248934s);
        this.f79712d = i0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.plugin.appbrand.launching.g9 G0(java.lang.String r12, wq4.lv3 r13) throws java.lang.Throwable {
        /*
            r11 = this;
            java.lang.String r0 = "appId"
            java.lang.String r1 = "flush resp, appId %s, apply %B, insert %B, cost:%d"
            java.lang.String r2 = "MicroMsg.LaunchWxaAppCacheStorage"
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.K0(r12)
            if (r3 != 0) goto Laf
            if (r13 != 0) goto L10
            goto Laf
        L10:
            long r3 = android.os.SystemClock.elapsedRealtime()
            r5 = 0
            com.tencent.mm.plugin.appbrand.launching.g9 r6 = new com.tencent.mm.plugin.appbrand.launching.g9     // Catch: java.lang.Throwable -> L94
            r6.<init>()     // Catch: java.lang.Throwable -> L94
            r6.y0(r13)     // Catch: java.lang.Throwable -> L94
            r6.field_appId = r12     // Catch: java.lang.Throwable -> L94
            com.tencent.mm.plugin.appbrand.launching.g9 r13 = new com.tencent.mm.plugin.appbrand.launching.g9     // Catch: java.lang.Throwable -> L94
            r13.<init>()     // Catch: java.lang.Throwable -> L94
            r13.field_appId = r12     // Catch: java.lang.Throwable -> L94
            r7 = 1
            java.lang.String[] r8 = new java.lang.String[r7]     // Catch: java.lang.Throwable -> L94
            r8[r5] = r0     // Catch: java.lang.Throwable -> L94
            boolean r8 = r11.get(r13, r8)     // Catch: java.lang.Throwable -> L94
            r8 = r8 ^ r7
            if (r8 != 0) goto L3d
            boolean r9 = r13.equals(r6)     // Catch: java.lang.Throwable -> L3b
            if (r9 != 0) goto L39
            goto L3d
        L39:
            r9 = r5
            goto L3e
        L3b:
            r13 = move-exception
            goto L96
        L3d:
            r9 = r7
        L3e:
            if (r9 == 0) goto L4d
            if (r8 == 0) goto L46
            r11.insertNotify(r6, r5)     // Catch: java.lang.Throwable -> L91
            goto L4d
        L46:
            java.lang.String[] r10 = new java.lang.String[r7]     // Catch: java.lang.Throwable -> L91
            r10[r5] = r0     // Catch: java.lang.Throwable -> L91
            r11.updateNotify(r6, r5, r10)     // Catch: java.lang.Throwable -> L91
        L4d:
            if (r9 == 0) goto L75
            java.lang.String[] r7 = new java.lang.String[r7]     // Catch: java.lang.Throwable -> L91
            r7[r5] = r0     // Catch: java.lang.Throwable -> L91
            boolean r0 = r11.get(r13, r7)     // Catch: java.lang.Throwable -> L91
            if (r0 == 0) goto L75
            com.tencent.mm.plugin.appbrand.launching.f9.a(r13)     // Catch: java.lang.Throwable -> L91
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r9)
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r8)
            long r6 = android.os.SystemClock.elapsedRealtime()
            long r6 = r6 - r3
            java.lang.Long r3 = java.lang.Long.valueOf(r6)
            java.lang.Object[] r12 = new java.lang.Object[]{r12, r0, r5, r3}
            com.tencent.mm.sdk.platformtools.m2.j(r2, r1, r12)
            return r13
        L75:
            com.tencent.mm.plugin.appbrand.launching.f9.a(r6)     // Catch: java.lang.Throwable -> L91
            java.lang.Boolean r13 = java.lang.Boolean.valueOf(r9)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r8)
            long r7 = android.os.SystemClock.elapsedRealtime()
            long r7 = r7 - r3
            java.lang.Long r3 = java.lang.Long.valueOf(r7)
            java.lang.Object[] r12 = new java.lang.Object[]{r12, r13, r0, r3}
            com.tencent.mm.sdk.platformtools.m2.j(r2, r1, r12)
            return r6
        L91:
            r13 = move-exception
            r5 = r9
            goto L96
        L94:
            r13 = move-exception
            r8 = r5
        L96:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r8)
            long r6 = android.os.SystemClock.elapsedRealtime()
            long r6 = r6 - r3
            java.lang.Long r3 = java.lang.Long.valueOf(r6)
            java.lang.Object[] r12 = new java.lang.Object[]{r12, r0, r5, r3}
            com.tencent.mm.sdk.platformtools.m2.j(r2, r1, r12)
            throw r13
        Laf:
            r12 = 0
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.launching.e9.G0(java.lang.String, wq4.lv3):com.tencent.mm.plugin.appbrand.launching.g9");
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: O0, reason: merged with bridge method [inline-methods] */
    public boolean get(g9 g9Var, String... strArr) {
        if (!com.tencent.mm.sdk.platformtools.x8.N0(strArr)) {
            int i16 = 0;
            while (true) {
                if (i16 >= strArr.length) {
                    break;
                }
                if (strArr[i16].equals("appId")) {
                    strArr[i16] = "appIdHash";
                    g9Var.field_appIdHash = g9Var.field_appId.hashCode();
                    break;
                }
                i16++;
            }
        }
        return super.get(g9Var, strArr);
    }

    @Override // ht4.l0
    /* renamed from: R0, reason: merged with bridge method [inline-methods] */
    public boolean insertNotify(g9 g9Var, boolean z16) {
        g9Var.field_appIdHash = g9Var.field_appId.hashCode();
        super.insertNotify(g9Var, z16);
        boolean z17 = get(g9Var, "appId");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LaunchWxaAppCacheStorage", "insertNotify appId %s ret %B", g9Var.field_appId, Boolean.valueOf(z17));
        return z17;
    }

    @Override // ht4.l0
    /* renamed from: S0, reason: merged with bridge method [inline-methods] */
    public boolean updateNotify(g9 g9Var, boolean z16, String... strArr) {
        if (!com.tencent.mm.sdk.platformtools.x8.N0(strArr)) {
            int i16 = 0;
            while (true) {
                if (i16 >= strArr.length) {
                    break;
                }
                if (strArr[i16].equals("appId")) {
                    strArr[i16] = "appIdHash";
                    g9Var.field_appIdHash = g9Var.field_appId.hashCode();
                    break;
                }
                i16++;
            }
        }
        boolean zUpdateNotify = super.updateNotify(g9Var, z16, strArr);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LaunchWxaAppCacheStorage", "updateNotify appId %s, ret %B", g9Var.field_appId, Boolean.valueOf(zUpdateNotify));
        return zUpdateNotify;
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: x0, reason: merged with bridge method [inline-methods] */
    public boolean delete(g9 g9Var, boolean z16, String... strArr) {
        if (!com.tencent.mm.sdk.platformtools.x8.N0(strArr)) {
            int i16 = 0;
            while (true) {
                if (i16 >= strArr.length) {
                    break;
                }
                if (strArr[i16].equals("appId")) {
                    strArr[i16] = "appIdHash";
                    g9Var.field_appIdHash = g9Var.field_appId.hashCode();
                    break;
                }
                i16++;
            }
        }
        return super.delete(g9Var, z16, strArr);
    }
}
