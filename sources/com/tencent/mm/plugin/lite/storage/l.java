package com.tencent.mm.plugin.lite.storage;

import ht4.f0;
import ht4.i0;
import ht4.l0;

/* loaded from: classes12.dex */
public class l extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f135623e = {l0.getCreateSQLs(k.L, "LiteAppInfo")};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f135624d;

    public l(i0 i0Var) {
        super(i0Var, k.L, "LiteAppInfo", null);
        this.f135624d = i0Var;
    }

    @Override // ht4.l0, ht4.g0
    public boolean insert(f0 f0Var) {
        this.f135624d.c("LiteAppInfo", "appId", ((k) f0Var).convertTo());
        return true;
    }

    @Override // ht4.l0
    public boolean replace(f0 f0Var) {
        this.f135624d.d("LiteAppInfo", "appId", ((k) f0Var).convertTo());
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0034 A[PHI: r9
  0x0034: PHI (r9v9 android.database.Cursor) = (r9v8 android.database.Cursor), (r9v10 android.database.Cursor) binds: [B:22:0x0051, B:15:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.plugin.lite.storage.k x0(java.lang.String r9) throws java.lang.Throwable {
        /*
            r8 = this;
            r0 = 0
            if (r9 != 0) goto L4
            return r0
        L4:
            java.lang.String r1 = "LiteAppInfo"
            java.lang.String r2 = "appId"
            java.lang.Object[] r9 = new java.lang.Object[]{r1, r2, r9}
            java.lang.String r1 = "select * from %s where %s='%s'"
            java.lang.String r9 = java.lang.String.format(r1, r9)
            r1 = 0
            java.lang.String[] r2 = new java.lang.String[r1]
            ht4.i0 r3 = r8.f135624d     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3d
            r4 = 2
            android.database.Cursor r9 = r3.a(r9, r2, r4)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3d
            if (r9 == 0) goto L32
            boolean r2 = r9.moveToFirst()     // Catch: java.lang.Exception -> L30 java.lang.Throwable -> L55
            if (r2 == 0) goto L32
            com.tencent.mm.plugin.lite.storage.k r2 = new com.tencent.mm.plugin.lite.storage.k     // Catch: java.lang.Exception -> L30 java.lang.Throwable -> L55
            r2.<init>()     // Catch: java.lang.Exception -> L30 java.lang.Throwable -> L55
            r2.convertFrom(r9)     // Catch: java.lang.Exception -> L30 java.lang.Throwable -> L55
            r9.close()
            return r2
        L30:
            r2 = move-exception
            goto L3f
        L32:
            if (r9 == 0) goto L54
        L34:
            r9.close()
            goto L54
        L38:
            r9 = move-exception
            r7 = r0
            r0 = r9
            r9 = r7
            goto L56
        L3d:
            r2 = move-exception
            r9 = r0
        L3f:
            java.lang.String r3 = "MicroMsg.LiteAppInfoStorage"
            java.lang.String r4 = "getLiteAppInfo failed. :%s"
            r5 = 1
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> L55
            boolean r6 = com.tencent.mm.sdk.platformtools.x8.f182599a     // Catch: java.lang.Throwable -> L55
            java.lang.String r2 = com.tencent.mm.sdk.platformtools.c4.c(r2)     // Catch: java.lang.Throwable -> L55
            r5[r1] = r2     // Catch: java.lang.Throwable -> L55
            com.tencent.mm.sdk.platformtools.m2.e(r3, r4, r5)     // Catch: java.lang.Throwable -> L55
            if (r9 == 0) goto L54
            goto L34
        L54:
            return r0
        L55:
            r0 = move-exception
        L56:
            if (r9 == 0) goto L5b
            r9.close()
        L5b:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.lite.storage.l.x0(java.lang.String):com.tencent.mm.plugin.lite.storage.k");
    }
}
