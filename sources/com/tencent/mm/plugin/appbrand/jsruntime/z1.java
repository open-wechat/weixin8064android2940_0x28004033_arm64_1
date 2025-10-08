package com.tencent.mm.plugin.appbrand.jsruntime;

import com.tencent.mm.plugin.appbrand.appcache.f8;
import com.tencent.mm.vfs.w6;
import com.tencent.wcdb.database.SQLiteDoneException;
import com.tencent.wcdb.database.SQLiteException;
import com.tencent.wcdb.database.SQLiteStatement;

/* loaded from: classes8.dex */
public final class z1 implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final SQLiteStatement f79137d;

    public z1(xu4.a0 db6) {
        kotlin.jvm.internal.o.g(db6, "db");
        this.f79137d = c2.a(c2.f79067a, db6, "SELECT COUNT(*) FROM AppBrandWxaPkgManifestRecord WHERE appId =? AND version=? ;");
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) throws NumberFormatException {
        int i16;
        long jSimpleQueryForLong;
        String appId = (String) obj;
        String rootDir = (String) obj2;
        com.tencent.mm.vfs.x1 dir = (com.tencent.mm.vfs.x1) obj3;
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(rootDir, "rootDir");
        kotlin.jvm.internal.o.g(dir, "dir");
        int i17 = 0;
        SQLiteStatement sQLiteStatement = this.f79137d;
        if (sQLiteStatement == null) {
            return 0;
        }
        Iterable<com.tencent.mm.vfs.x1> iterableT = w6.t(rootDir + '/' + dir.f199918b, false);
        if (iterableT != null) {
            for (com.tencent.mm.vfs.x1 x1Var : iterableT) {
                try {
                    String name = x1Var.f199918b;
                    kotlin.jvm.internal.o.f(name, "name");
                    String strSubstring = name.substring(1);
                    kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                    wk5.a.a(10);
                    i16 = Integer.parseInt(strSubstring, 10);
                } catch (NumberFormatException unused) {
                    i16 = -1;
                }
                if (i16 != -1 && i16 != 0) {
                    int i18 = f8.f71145a;
                    if (i16 != 0 && i16 != f8.f71145a) {
                        sQLiteStatement.bindString(1, appId);
                        sQLiteStatement.bindLong(2, i16);
                        try {
                            jSimpleQueryForLong = sQLiteStatement.simpleQueryForLong();
                        } catch (SQLiteException e16) {
                            boolean z16 = e16 instanceof SQLiteDoneException;
                            jSimpleQueryForLong = 0;
                        }
                        if (jSimpleQueryForLong <= 0) {
                            x1Var.a();
                            i17++;
                        }
                    }
                }
            }
        }
        return Integer.valueOf(i17);
    }
}
