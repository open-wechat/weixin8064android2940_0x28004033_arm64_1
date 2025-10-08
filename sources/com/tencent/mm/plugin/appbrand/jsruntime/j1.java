package com.tencent.mm.plugin.appbrand.jsruntime;

import com.tencent.mm.vfs.w6;
import com.tencent.wcdb.database.SQLiteDoneException;
import com.tencent.wcdb.database.SQLiteException;
import com.tencent.wcdb.database.SQLiteStatement;

/* loaded from: classes8.dex */
public final class j1 implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final SQLiteStatement f79080d;

    /* renamed from: e, reason: collision with root package name */
    public final SQLiteStatement f79081e;

    public j1(xu4.a0 db6) {
        kotlin.jvm.internal.o.g(db6, "db");
        k1 k1Var = k1.f79083a;
        this.f79080d = k1.a(k1Var, db6, "SELECT COUNT(*) FROM AppBrandWxaPkgManifestRecord WHERE appId LIKE ? AND versionMd5=? ;");
        this.f79081e = k1.a(k1Var, db6, "SELECT COUNT(*) FROM AppBrandWxaPkgManifestRecord WHERE appId LIKE ? AND NewMd5=? ;");
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        SQLiteStatement sQLiteStatement;
        long jSimpleQueryForLong;
        long jSimpleQueryForLong2;
        String appId = (String) obj;
        String rootDir = (String) obj2;
        com.tencent.mm.vfs.x1 dir = (com.tencent.mm.vfs.x1) obj3;
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(rootDir, "rootDir");
        kotlin.jvm.internal.o.g(dir, "dir");
        int i16 = 0;
        SQLiteStatement sQLiteStatement2 = this.f79080d;
        if (sQLiteStatement2 == null || (sQLiteStatement = this.f79081e) == null) {
            return 0;
        }
        Iterable<com.tencent.mm.vfs.x1> iterableT = w6.t(rootDir + '/' + dir.f199918b, false);
        if (iterableT != null) {
            int i17 = 0;
            for (com.tencent.mm.vfs.x1 x1Var : iterableT) {
                if (!x1Var.f199922f) {
                    String name = x1Var.f199918b;
                    kotlin.jvm.internal.o.f(name, "name");
                    if (wk5.n0.y(name, ".", false)) {
                        name = (String) wk5.n0.b0(name, new String[]{"."}, false, 0, 6, null).get(0);
                    }
                    sQLiteStatement2.bindString(1, appId.concat("%%"));
                    sQLiteStatement2.bindString(2, name);
                    try {
                        jSimpleQueryForLong = sQLiteStatement2.simpleQueryForLong();
                    } catch (SQLiteException e16) {
                        boolean z16 = e16 instanceof SQLiteDoneException;
                        jSimpleQueryForLong = 0;
                    }
                    sQLiteStatement.bindString(1, appId.concat("%%"));
                    sQLiteStatement.bindString(2, name);
                    try {
                        jSimpleQueryForLong2 = sQLiteStatement.simpleQueryForLong();
                    } catch (SQLiteException e17) {
                        boolean z17 = e17 instanceof SQLiteDoneException;
                        jSimpleQueryForLong2 = 0;
                    }
                    if (jSimpleQueryForLong + jSimpleQueryForLong2 <= 0) {
                        x1Var.a();
                        i17++;
                    }
                }
            }
            i16 = i17;
        }
        return Integer.valueOf(i16);
    }
}
