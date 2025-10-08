package com.tencent.mm.plugin.appbrand.jsruntime;

import com.tencent.mm.vfs.w6;
import com.tencent.wcdb.database.SQLiteDoneException;
import com.tencent.wcdb.database.SQLiteException;
import com.tencent.wcdb.database.SQLiteStatement;

/* loaded from: classes8.dex */
public final class p1 implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final SQLiteStatement f79113d;

    /* renamed from: e, reason: collision with root package name */
    public final SQLiteStatement f79114e;

    public p1(xu4.a0 db6) {
        kotlin.jvm.internal.o.g(db6, "db");
        r1 r1Var = r1.f79122a;
        this.f79113d = r1.a(r1Var, db6, "SELECT COUNT(*) FROM AppBrandWxaPkgManifestRecord WHERE appId LIKE ? AND versionMd5=? ;");
        this.f79114e = r1.a(r1Var, db6, "SELECT COUNT(*) FROM AppBrandWxaPkgManifestRecord WHERE appId LIKE ? AND NewMd5=? ;");
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SQLiteStatement sQLiteStatement;
        long jSimpleQueryForLong;
        long jSimpleQueryForLong2;
        String rootDir = (String) obj;
        com.tencent.mm.vfs.x1 dir = (com.tencent.mm.vfs.x1) obj2;
        kotlin.jvm.internal.o.g(rootDir, "rootDir");
        kotlin.jvm.internal.o.g(dir, "dir");
        int i16 = 0;
        SQLiteStatement sQLiteStatement2 = this.f79113d;
        if (sQLiteStatement2 == null || (sQLiteStatement = this.f79114e) == null) {
            return 0;
        }
        String str = dir.f199918b;
        String[] strArrP = ym5.l.p(str, '_');
        String str2 = null;
        if (strArrP != null) {
            if (!(strArrP.length == 0)) {
                str2 = strArrP[strArrP.length - 1];
            }
        }
        if (str2 == null || str2.length() == 0) {
            return 0;
        }
        Iterable<com.tencent.mm.vfs.x1> iterableT = w6.t(rootDir + '/' + str, false);
        if (iterableT != null) {
            for (com.tencent.mm.vfs.x1 x1Var : iterableT) {
                if (!x1Var.f199922f) {
                    sQLiteStatement2.bindString(1, str2 + "%%");
                    String str3 = x1Var.f199918b;
                    sQLiteStatement2.bindString(2, str3);
                    try {
                        jSimpleQueryForLong = sQLiteStatement2.simpleQueryForLong();
                    } catch (SQLiteException e16) {
                        boolean z16 = e16 instanceof SQLiteDoneException;
                        jSimpleQueryForLong = 0;
                    }
                    sQLiteStatement.bindString(1, str2 + "%%");
                    sQLiteStatement.bindString(2, str3);
                    try {
                        jSimpleQueryForLong2 = sQLiteStatement.simpleQueryForLong();
                    } catch (SQLiteException e17) {
                        boolean z17 = e17 instanceof SQLiteDoneException;
                        jSimpleQueryForLong2 = 0;
                    }
                    if (jSimpleQueryForLong + jSimpleQueryForLong2 <= 0) {
                        x1Var.a();
                        i16++;
                    }
                }
            }
        }
        return Integer.valueOf(i16);
    }
}
