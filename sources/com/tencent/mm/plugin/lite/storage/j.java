package com.tencent.mm.plugin.lite.storage;

import com.tencent.mm.plugin.lite.config.LiteAppConfigMgr;
import ht4.f0;
import ht4.i0;
import ht4.l0;

/* loaded from: classes9.dex */
public class j extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f135621e = {l0.getCreateSQLs(LiteAppConfigInfo.B, LiteAppConfigMgr.KEY_LITE_APP_CONFIG_INFO)};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f135622d;

    public j(i0 i0Var) {
        super(i0Var, LiteAppConfigInfo.B, LiteAppConfigMgr.KEY_LITE_APP_CONFIG_INFO, null);
        this.f135622d = i0Var;
    }

    @Override // ht4.l0, ht4.g0
    public boolean insert(f0 f0Var) {
        this.f135622d.c(LiteAppConfigMgr.KEY_LITE_APP_CONFIG_INFO, "appId", ((LiteAppConfigInfo) f0Var).convertTo());
        return true;
    }

    @Override // ht4.l0
    public boolean replace(f0 f0Var) {
        this.f135622d.d(LiteAppConfigMgr.KEY_LITE_APP_CONFIG_INFO, "appId", ((LiteAppConfigInfo) f0Var).convertTo());
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0035 A[PHI: r9
  0x0035: PHI (r9v8 android.database.Cursor) = (r9v7 android.database.Cursor), (r9v9 android.database.Cursor) binds: [B:22:0x0052, B:15:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0059  */
    /* JADX WARN: Type inference failed for: r3v1, types: [ht4.i0] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v6, types: [android.database.Cursor] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.plugin.lite.storage.LiteAppConfigInfo x0(java.lang.String r9) throws java.lang.Throwable {
        /*
            r8 = this;
            r0 = 0
            if (r9 != 0) goto L4
            return r0
        L4:
            java.lang.String r1 = "LiteAppConfigInfo"
            java.lang.String r2 = "appId"
            java.lang.Object[] r9 = new java.lang.Object[]{r1, r2, r9}
            java.lang.String r1 = "select * from %s where %s='%s'"
            java.lang.String r9 = java.lang.String.format(r1, r9)
            r1 = 0
            java.lang.String[] r2 = new java.lang.String[r1]
            ht4.i0 r3 = r8.f135622d     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3e
            r4 = 2
            android.database.Cursor r9 = r3.a(r9, r2, r4)     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3e
            if (r9 == 0) goto L33
            boolean r2 = r9.moveToFirst()     // Catch: java.lang.Exception -> L31 java.lang.Throwable -> L56
            if (r2 == 0) goto L33
            com.tencent.mm.plugin.lite.storage.LiteAppConfigInfo r2 = new com.tencent.mm.plugin.lite.storage.LiteAppConfigInfo     // Catch: java.lang.Exception -> L31 java.lang.Throwable -> L56
            r2.<init>()     // Catch: java.lang.Exception -> L31 java.lang.Throwable -> L56
            r2.convertFrom(r9)     // Catch: java.lang.Exception -> L31 java.lang.Throwable -> L56
            r9.close()
            return r2
        L31:
            r2 = move-exception
            goto L40
        L33:
            if (r9 == 0) goto L55
        L35:
            r9.close()
            goto L55
        L39:
            r9 = move-exception
            r7 = r0
            r0 = r9
            r9 = r7
            goto L57
        L3e:
            r2 = move-exception
            r9 = r0
        L40:
            java.lang.String r3 = "MicroMsg.LiteAppConfigInfoStorage"
            java.lang.String r4 = "getLiteAppConfigInfo failed. :%s"
            r5 = 1
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> L56
            boolean r6 = com.tencent.mm.sdk.platformtools.x8.f182599a     // Catch: java.lang.Throwable -> L56
            java.lang.String r2 = com.tencent.mm.sdk.platformtools.c4.c(r2)     // Catch: java.lang.Throwable -> L56
            r5[r1] = r2     // Catch: java.lang.Throwable -> L56
            com.tencent.mm.sdk.platformtools.m2.e(r3, r4, r5)     // Catch: java.lang.Throwable -> L56
            if (r9 == 0) goto L55
            goto L35
        L55:
            return r0
        L56:
            r0 = move-exception
        L57:
            if (r9 == 0) goto L5c
            r9.close()
        L5c:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.lite.storage.j.x0(java.lang.String):com.tencent.mm.plugin.lite.storage.LiteAppConfigInfo");
    }
}
