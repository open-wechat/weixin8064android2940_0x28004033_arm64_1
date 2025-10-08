package com.tencent.mm.plugin.appbrand.appcache;

import android.database.Cursor;
import android.database.sqlite.SQLiteQueryBuilder;
import java.io.IOException;
import java.util.Arrays;

/* loaded from: classes8.dex */
public final class t8 extends gc1.e implements b4 {

    /* renamed from: f, reason: collision with root package name */
    public static final p8 f71568f = new p8(null);

    /* renamed from: g, reason: collision with root package name */
    public static final String[] f71569g;

    /* renamed from: e, reason: collision with root package name */
    public final ht4.i0 f71570e;

    static {
        String createSQLs = ht4.l0.getCreateSQLs(x8.K, "AppBrandWxaPkgManifestRecordWithDesc");
        kotlin.jvm.internal.o.f(createSQLs, "getCreateSQLs(...)");
        f71569g = new String[]{createSQLs};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t8(ht4.i0 db6) {
        super(db6, x8.K, "AppBrandWxaPkgManifestRecordWithDesc", x8.I);
        kotlin.jvm.internal.o.g(db6, "db");
        this.f71570e = db6;
        db6.i("AppBrandWxaPkgManifestRecordForDevPlugin", "DROP TABLE IF EXISTS AppBrandWxaPkgManifestRecordForDevPlugin");
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.b4
    public gl.j0 C(String str, int i16, int i17, String[] columns) {
        kotlin.jvm.internal.o.g(columns, "columns");
        return W(str, i17, (String[]) Arrays.copyOf(columns, columns.length));
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.b4
    /* renamed from: G0, reason: merged with bridge method [inline-methods] */
    public x8 W(String str, int i16, String... columns) throws IOException {
        kotlin.jvm.internal.o.g(columns, "columns");
        if (str == null || str.length() == 0) {
            return null;
        }
        String[] strArr = columns.length == 0 ? null : (String[]) Arrays.copyOf(columns, columns.length);
        String strY = ph5.z.Y(new String[]{"appId", "debugType"}, " AND ", null, null, 0, null, r8.f71541d, 30, null);
        String[] strArr2 = {str, String.valueOf(i16)};
        try {
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("Luggage.WxaPkgIndexedWithDescStorage", "select_keyBy_appId_debugType(appId:" + str + ", versionType:" + i16 + "), exception:" + e16, null);
        }
        synchronized (this) {
            Cursor cursorA = this.f71570e.a(SQLiteQueryBuilder.buildQueryString(false, getTableName(), strArr, strY, null, null, "rowid desc", "1"), strArr2, 2);
            if (cursorA != null) {
                try {
                    if (cursorA.moveToFirst()) {
                        x8 x8Var = new x8();
                        x8Var.convertFrom(cursorA);
                        x8Var.field_appId = str;
                        x8Var.field_debugType = i16;
                        ai5.b.a(cursorA, null);
                        return x8Var;
                    }
                    ai5.b.a(cursorA, null);
                } finally {
                }
            }
            return null;
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.b4
    public gl.j0 w(String str, int i16, String str2, String[] columns) throws IOException {
        kotlin.jvm.internal.o.g(columns, "columns");
        if (!(str == null || str.length() == 0)) {
            if (!(str2 == null || str2.length() == 0)) {
                String[] strArr = columns.length == 0 ? null : (String[]) Arrays.copyOf(columns, columns.length);
                String[] KEYS = x8.f71659J;
                kotlin.jvm.internal.o.f(KEYS, "KEYS");
                String strY = ph5.z.Y(KEYS, " AND ", null, null, 0, null, s8.f71557d, 30, null);
                String[] strArr2 = {str, String.valueOf(i16), str2};
                try {
                    synchronized (this) {
                        Cursor cursorA = this.f71570e.a(SQLiteQueryBuilder.buildQueryString(false, getTableName(), strArr, strY, null, null, null, null), strArr2, 2);
                        if (cursorA != null) {
                            try {
                                if (cursorA.moveToFirst()) {
                                    x8 x8Var = new x8();
                                    x8Var.convertFrom(cursorA);
                                    x8Var.field_appId = str;
                                    x8Var.field_debugType = i16;
                                    x8Var.field_versionDesc = str2;
                                    ai5.b.a(cursorA, null);
                                    return x8Var;
                                }
                                ai5.b.a(cursorA, null);
                            } finally {
                            }
                        }
                        return null;
                    }
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("Luggage.WxaPkgIndexedWithDescStorage", "select_keyBy_appId_versionType_versionDesc(appId:" + str + ", versionType:" + i16 + ", versionDesc:" + str2 + "), exception=" + e16, null);
                    return null;
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("Luggage.WxaPkgIndexedWithDescStorage", "select_keyBy_appId_versionType_versionDesc, invalid appId:" + str + " versionDesc:" + str2, null);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean x0(com.tencent.mm.plugin.appbrand.appcache.x8 r13) throws java.io.IOException {
        /*
            r12 = this;
            java.lang.String r0 = "select count(*) from "
            com.tencent.mm.plugin.appbrand.appcache.p8 r1 = com.tencent.mm.plugin.appbrand.appcache.t8.f71568f
            boolean r1 = com.tencent.mm.plugin.appbrand.appcache.p8.a(r1, r13)
            r2 = 0
            if (r1 != 0) goto Lc
            return r2
        Lc:
            kotlin.jvm.internal.o.d(r13)
            java.lang.String[] r3 = com.tencent.mm.plugin.appbrand.appcache.x8.f71659J
            java.lang.String r1 = "KEYS"
            kotlin.jvm.internal.o.f(r3, r1)
            java.lang.String r4 = " AND "
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            com.tencent.mm.plugin.appbrand.appcache.q8 r9 = com.tencent.mm.plugin.appbrand.appcache.q8.f71525d
            r10 = 30
            r11 = 0
            java.lang.String r1 = ph5.z.Y(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.String r3 = r13.field_appId
            int r4 = r13.field_debugType
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.lang.String r5 = r13.field_versionDesc
            java.lang.String[] r3 = new java.lang.String[]{r3, r4, r5}
            r4 = 1
            r5 = 0
            monitor-enter(r12)     // Catch: java.lang.Exception -> L77
            ht4.i0 r6 = r12.f71570e     // Catch: java.lang.Throwable -> L74
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L74
            r7.<init>(r0)     // Catch: java.lang.Throwable -> L74
            java.lang.String r0 = r12.getTableName()     // Catch: java.lang.Throwable -> L74
            r7.append(r0)     // Catch: java.lang.Throwable -> L74
            java.lang.String r0 = " where "
            r7.append(r0)     // Catch: java.lang.Throwable -> L74
            r7.append(r1)     // Catch: java.lang.Throwable -> L74
            java.lang.String r0 = r7.toString()     // Catch: java.lang.Throwable -> L74
            r1 = 2
            android.database.Cursor r0 = r6.a(r0, r3, r1)     // Catch: java.lang.Throwable -> L74
            if (r0 == 0) goto L72
            boolean r1 = r0.moveToFirst()     // Catch: java.lang.Throwable -> L6b
            if (r1 == 0) goto L65
            int r1 = r0.getInt(r2)     // Catch: java.lang.Throwable -> L6b
            if (r1 <= 0) goto L65
            r1 = r4
            goto L66
        L65:
            r1 = r2
        L66:
            ai5.b.a(r0, r5)     // Catch: java.lang.Throwable -> L74
            monitor-exit(r12)     // Catch: java.lang.Exception -> L77
            return r1
        L6b:
            r1 = move-exception
            throw r1     // Catch: java.lang.Throwable -> L6d
        L6d:
            r3 = move-exception
            ai5.b.a(r0, r1)     // Catch: java.lang.Throwable -> L74
            throw r3     // Catch: java.lang.Throwable -> L74
        L72:
            monitor-exit(r12)     // Catch: java.lang.Exception -> L77
            goto L99
        L74:
            r0 = move-exception
            monitor-exit(r12)     // Catch: java.lang.Exception -> L77
            throw r0     // Catch: java.lang.Exception -> L77
        L77:
            r0 = move-exception
            java.lang.String r1 = "Luggage.WxaPkgIndexedWithDescStorage"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r6 = "hasManifestRecord("
            r3.<init>(r6)
            com.tencent.mm.plugin.appbrand.appcache.p8 r6 = com.tencent.mm.plugin.appbrand.appcache.t8.f71568f
            java.lang.String r13 = com.tencent.mm.plugin.appbrand.appcache.p8.b(r6, r13, r2, r4, r5)
            r3.append(r13)
            java.lang.String r13 = "), exception:"
            r3.append(r13)
            r3.append(r0)
            java.lang.String r13 = r3.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r1, r13, r5)
        L99:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appcache.t8.x0(com.tencent.mm.plugin.appbrand.appcache.x8):boolean");
    }
}
