package com.tencent.mm.plugin.appbrand.jsruntime;

import com.tencent.mm.plugin.appbrand.appcache.f8;
import com.tencent.mm.vfs.w6;
import com.tencent.wcdb.database.SQLiteDoneException;
import com.tencent.wcdb.database.SQLiteException;
import com.tencent.wcdb.database.SQLiteStatement;

/* loaded from: classes8.dex */
public final class o1 implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final SQLiteStatement f79108d;

    public o1(xu4.a0 db6) {
        kotlin.jvm.internal.o.g(db6, "db");
        this.f79108d = r1.a(r1.f79122a, db6, "SELECT COUNT(*) FROM AppBrandWxaPkgManifestRecord WHERE appId =? AND version=? ;");
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws NumberFormatException {
        int i16;
        long jSimpleQueryForLong;
        String rootDir = (String) obj;
        com.tencent.mm.vfs.x1 dir = (com.tencent.mm.vfs.x1) obj2;
        kotlin.jvm.internal.o.g(rootDir, "rootDir");
        kotlin.jvm.internal.o.g(dir, "dir");
        int i17 = 0;
        SQLiteStatement sQLiteStatement = this.f79108d;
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
                        sQLiteStatement.bindString(1, "@LibraryAppId");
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
