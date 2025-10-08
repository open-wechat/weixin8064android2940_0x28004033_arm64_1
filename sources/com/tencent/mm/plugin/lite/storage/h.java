package com.tencent.mm.plugin.lite.storage;

import com.tencent.liteapp.storage.WxaLiteAppBaselibInfo;
import ht4.f0;
import ht4.i0;
import ht4.l0;

/* loaded from: classes12.dex */
public class h extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f135619e = {l0.getCreateSQLs(g.H, "LiteAppBaselibInfo")};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f135620d;

    public h(i0 i0Var) {
        super(i0Var, g.H, "LiteAppBaselibInfo", null);
        this.f135620d = i0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0034 A[PHI: r9
  0x0034: PHI (r9v9 android.database.Cursor) = (r9v8 android.database.Cursor), (r9v10 android.database.Cursor) binds: [B:22:0x0051, B:15:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.plugin.lite.storage.g G0(java.lang.String r9) throws java.lang.Throwable {
        /*
            r8 = this;
            r0 = 0
            if (r9 != 0) goto L4
            return r0
        L4:
            java.lang.String r1 = "LiteAppBaselibInfo"
            java.lang.String r2 = "majorVersion"
            java.lang.Object[] r9 = new java.lang.Object[]{r1, r2, r9}
            java.lang.String r1 = "select * from %s where %s='%s'"
            java.lang.String r9 = java.lang.String.format(r1, r9)
            r1 = 0
            java.lang.String[] r2 = new java.lang.String[r1]
            ht4.i0 r3 = r8.f135620d     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3d
            r4 = 2
            android.database.Cursor r9 = r3.a(r9, r2, r4)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3d
            if (r9 == 0) goto L32
            boolean r2 = r9.moveToFirst()     // Catch: java.lang.Exception -> L30 java.lang.Throwable -> L55
            if (r2 == 0) goto L32
            com.tencent.mm.plugin.lite.storage.g r2 = new com.tencent.mm.plugin.lite.storage.g     // Catch: java.lang.Exception -> L30 java.lang.Throwable -> L55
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
            java.lang.String r3 = "MicroMsg.LiteAppBaselibInfoStorage"
            java.lang.String r4 = "getLiteAppBaselibInfo failed. :%s"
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
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.lite.storage.h.G0(java.lang.String):com.tencent.mm.plugin.lite.storage.g");
    }

    @Override // ht4.l0, ht4.g0
    public boolean insert(f0 f0Var) {
        this.f135620d.c("LiteAppBaselibInfo", WxaLiteAppBaselibInfo.KEY_MAJOR_VERSION, ((g) f0Var).convertTo());
        return true;
    }

    @Override // ht4.l0
    public boolean replace(f0 f0Var) {
        this.f135620d.d("LiteAppBaselibInfo", WxaLiteAppBaselibInfo.KEY_MAJOR_VERSION, ((g) f0Var).convertTo());
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.plugin.lite.storage.g x0() throws java.lang.Throwable {
        /*
            r9 = this;
            java.lang.String r0 = "LiteAppBaselibInfo"
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "select * from %s"
            java.lang.String r0 = java.lang.String.format(r1, r0)
            r1 = 0
            java.lang.String[] r2 = new java.lang.String[r1]
            r3 = 1
            r4 = 0
            ht4.i0 r5 = r9.f135620d     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4a
            r6 = 2
            android.database.Cursor r0 = r5.a(r0, r2, r6)     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4a
            boolean r2 = r0.moveToFirst()     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L43
            if (r2 == 0) goto L3c
            r2 = r3
        L1f:
            com.tencent.mm.plugin.lite.storage.g r5 = new com.tencent.mm.plugin.lite.storage.g     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L43
            r5.<init>()     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L43
            r5.convertFrom(r0)     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L43
            java.lang.String r6 = r5.field_majorVersion     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L43
            int r6 = java.lang.Integer.parseInt(r6)     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L43
            if (r6 < r2) goto L36
            java.lang.String r2 = r5.field_majorVersion     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L43
            int r2 = java.lang.Integer.parseInt(r2)     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L43
            r4 = r5
        L36:
            boolean r5 = r0.moveToNext()     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L43
            if (r5 != 0) goto L1f
        L3c:
            r0.close()
            goto L63
        L40:
            r1 = move-exception
            r4 = r0
            goto L68
        L43:
            r2 = move-exception
            r8 = r4
            r4 = r0
            r0 = r8
            goto L4c
        L48:
            r1 = move-exception
            goto L68
        L4a:
            r2 = move-exception
            r0 = r4
        L4c:
            java.lang.String r5 = "MicroMsg.LiteAppBaselibInfoStorage"
            java.lang.String r6 = "getLatestLiteAppBaselibInfo failed. :%s"
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L48
            boolean r7 = com.tencent.mm.sdk.platformtools.x8.f182599a     // Catch: java.lang.Throwable -> L66
            java.lang.String r2 = com.tencent.mm.sdk.platformtools.c4.c(r2)     // Catch: java.lang.Throwable -> L66
            r3[r1] = r2     // Catch: java.lang.Throwable -> L48
            com.tencent.mm.sdk.platformtools.m2.e(r5, r6, r3)     // Catch: java.lang.Throwable -> L48
            if (r4 == 0) goto L62
            r4.close()
        L62:
            r4 = r0
        L63:
            return r4
        L64:
            r1 = r0
            goto L68
        L66:
            r0 = move-exception
            goto L64
        L68:
            if (r4 == 0) goto L6d
            r4.close()
        L6d:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.lite.storage.h.x0():com.tencent.mm.plugin.lite.storage.g");
    }
}
