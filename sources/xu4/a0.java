package xu4;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.z9;
import com.tencent.mm.vfs.w6;
import com.tencent.wcdb.database.SQLiteCursor;
import com.tencent.wcdb.database.SQLiteDatabase;
import com.tencent.wcdb.database.SQLiteDirectCursor;
import com.tencent.wcdb.database.SQLiteException;
import ht4.i0;
import java.util.HashMap;
import java.util.LinkedList;
import rg0.f0;

/* loaded from: classes10.dex */
public class a0 implements i0 {

    /* renamed from: a */
    public String f427744a;

    /* renamed from: b */
    public f f427745b;

    /* renamed from: c */
    public final b0 f427746c;

    /* renamed from: d */
    public a f427747d;

    /* renamed from: e */
    public String f427748e;

    /* renamed from: f */
    public d0 f427749f;
    public int field_MARK_CURSOR_CHECK_IGNORE;

    /* renamed from: g */
    public String f427750g;

    /* renamed from: h */
    public long f427751h;

    public a0(b0 b0Var) {
        this.field_MARK_CURSOR_CHECK_IGNORE = 1;
        this.f427744a = "MicroMsg.SqliteDB";
        this.f427745b = null;
        this.f427746c = null;
        this.f427747d = new a();
        this.f427748e = "";
        this.f427749f = null;
        this.f427750g = "";
        new LinkedList();
        this.f427751h = 0L;
        this.f427746c = b0Var;
    }

    public static String q(String str) {
        return x8.K0(str) ? "" : DatabaseUtils.sqlEscapeString(str);
    }

    @Override // ht4.i0
    public Cursor a(String str, String[] strArr, int i16) {
        nh5.a.g("sql is null ", !x8.K0(str));
        if (!z()) {
            m2.e(this.f427744a, "DB IS CLOSED ! {%s}", new c4());
            return d.a();
        }
        try {
            return this.f427745b.t(str, strArr, i16, false);
        } catch (Exception e16) {
            ql3.f.INSTANCE.idkeyStat(181L, 10L, 1L, false);
            m2.e(this.f427744a, "execSQL Error :" + e16.getMessage(), null);
            return d.a();
        }
    }

    @Override // ht4.i0
    public synchronized long b(long j16) {
        long id6 = Thread.currentThread().getId();
        m2.j(this.f427744a, "beginTransaction thr:(%d,%d) ticket:%d db:%b", Long.valueOf(j16), Long.valueOf(id6), Long.valueOf(this.f427751h), Boolean.valueOf(z()));
        if (!z()) {
            String str = this.f427744a;
            boolean z16 = x8.f182599a;
            m2.e(str, "DB IS CLOSED ! {%s}", new c4());
            return -4L;
        }
        if (this.f427751h > 0) {
            m2.e(this.f427744a, "ERROR beginTransaction transactionTicket:" + this.f427751h, null);
            return -1L;
        }
        if (!x3.e() && j16 == -1) {
            m2.e(this.f427744a, "FORBID: beginTrans UNKNOW_THREAD ParamID:%d nowThr:%d", Long.valueOf(j16), Long.valueOf(id6));
            return -2L;
        }
        try {
            this.f427745b.a();
            boolean z17 = x8.f182599a;
            this.f427751h = ((id6 & 2147483647L) << 32) | (System.currentTimeMillis() & 2147483647L);
            b0 b0Var = this.f427746c;
            if (b0Var != null) {
                b0Var.e();
            }
            return this.f427751h;
        } catch (Exception e16) {
            ql3.f.INSTANCE.idkeyStat(181L, 8L, 1L, false);
            m2.e(this.f427744a, "beginTransaction Error :" + e16.getMessage(), null);
            return -3L;
        }
    }

    @Override // ht4.i0
    public long c(String str, String str2, ContentValues contentValues) {
        return y(str, str2, contentValues, false);
    }

    @Override // ht4.i0
    public void close() {
        this.f427745b.b();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [xu4.a0$$b] */
    @Override // ht4.i0
    public long d(final String str, final String str2, final ContentValues contentValues) {
        if (z()) {
            return ((Long) new Object() { // from class: xu4.a0$$b
                public final Object a() {
                    String str3 = str2;
                    ContentValues contentValues2 = contentValues;
                    a0 a0Var = this.f427762a;
                    a0Var.getClass();
                    try {
                        f fVar = a0Var.f427745b;
                        SQLiteDatabase sQLiteDatabase = fVar.f427814a;
                        if (sQLiteDatabase == null) {
                            sQLiteDatabase = fVar.f427815b;
                        }
                        boolean zM = f.m();
                        String str4 = str;
                        if (zM) {
                            f.f427805n.a(sQLiteDatabase, 32769, str4);
                        }
                        return Long.valueOf(sQLiteDatabase.replace(str4, str3, contentValues2));
                    } catch (Exception e16) {
                        ql3.f.INSTANCE.idkeyStat(181L, 11L, 1L, false);
                        m2.e(a0Var.f427744a, "repalce  Error :" + e16.getMessage(), null);
                        return -1L;
                    }
                }
            }.a()).longValue();
        }
        String str3 = this.f427744a;
        boolean z16 = x8.f182599a;
        m2.e(str3, "DB IS CLOSED ! {%s}", new c4());
        return -2L;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [xu4.a0$$c] */
    @Override // ht4.i0
    public int delete(final String str, final String str2, final String[] strArr) {
        if (z()) {
            return ((Integer) new Object() { // from class: xu4.a0$$c
                public final Object a() {
                    String str3 = str2;
                    String[] strArr2 = strArr;
                    a0 a0Var = this.f427766a;
                    a0Var.getClass();
                    try {
                        f fVar = a0Var.f427745b;
                        SQLiteDatabase sQLiteDatabase = fVar.f427814a;
                        if (sQLiteDatabase == null) {
                            sQLiteDatabase = fVar.f427815b;
                        }
                        boolean zM = f.m();
                        String str4 = str;
                        if (zM) {
                            f.f427805n.a(sQLiteDatabase, 32769, str4);
                        }
                        return Integer.valueOf(sQLiteDatabase.delete(str4, str3, strArr2));
                    } catch (Exception e16) {
                        ql3.f.INSTANCE.idkeyStat(181L, 11L, 1L, false);
                        m2.e(a0Var.f427744a, "delete Error :" + e16.getMessage(), null);
                        return -1;
                    }
                }
            }.a()).intValue();
        }
        String str3 = this.f427744a;
        boolean z16 = x8.f182599a;
        m2.e(str3, "DB IS CLOSED ! {%s}", new c4());
        return -2;
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [xu4.a0$$d] */
    @Override // ht4.i0
    public int e(final String str, final ContentValues contentValues, final String str2, final String[] strArr) {
        if (z()) {
            return ((Integer) new Object() { // from class: xu4.a0$$d
                public final Object a() {
                    ContentValues contentValues2 = contentValues;
                    String str3 = str2;
                    String[] strArr2 = strArr;
                    a0 a0Var = this.f427770a;
                    a0Var.getClass();
                    try {
                        f fVar = a0Var.f427745b;
                        SQLiteDatabase sQLiteDatabase = fVar.f427814a;
                        if (sQLiteDatabase == null) {
                            sQLiteDatabase = fVar.f427815b;
                        }
                        boolean zM = f.m();
                        String str4 = str;
                        if (zM) {
                            f.f427805n.a(sQLiteDatabase, 32769, str4);
                        }
                        return Integer.valueOf(sQLiteDatabase.update(str4, contentValues2, str3, strArr2));
                    } catch (Exception e16) {
                        ql3.f.INSTANCE.idkeyStat(181L, 11L, 1L, false);
                        m2.e(a0Var.f427744a, "update Error :" + e16.getMessage(), null);
                        return -1;
                    }
                }
            }.a()).intValue();
        }
        String str3 = this.f427744a;
        boolean z16 = x8.f182599a;
        m2.e(str3, "DB IS CLOSED ! {%s}", new c4());
        return -2;
    }

    @Override // ht4.i0
    public Cursor f(String str, String[] strArr) {
        nh5.a.g("sql is null ", !x8.K0(str));
        if (!z()) {
            m2.e(this.f427744a, "DB IS CLOSED ! {%s}", new c4());
            return d.a();
        }
        try {
            return this.f427745b.t(str, strArr, 0, true);
        } catch (Exception e16) {
            ql3.f.INSTANCE.idkeyStat(181L, 10L, 1L, false);
            m2.e(this.f427744a, "execSQL Error: %s, SQL: %s", e16.getMessage(), str);
            return d.a();
        }
    }

    public void finalize() {
        p(null);
    }

    @Override // ht4.i0
    public long g(String str, String str2, ContentValues contentValues) {
        return y(str, str2, contentValues, true);
    }

    @Override // ht4.i0
    public int h(long j16) {
        synchronized (this) {
            boolean z16 = x8.f182599a;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long id6 = Thread.currentThread().getId();
            m2.j(this.f427744a, "endTransaction thr:%d ticket:(%d,%d) db:%b, success=%b", Long.valueOf(id6), Long.valueOf(j16), Long.valueOf(this.f427751h), Boolean.valueOf(z()), Boolean.TRUE);
            if (!z()) {
                m2.e(this.f427744a, "DB IS CLOSED ! {%s}", new c4());
                return -4;
            }
            if (j16 != this.f427751h) {
                m2.e(this.f427744a, "ERROR endTransaction ticket:" + j16 + " transactionTicket:" + this.f427751h, null);
                return -1;
            }
            long j17 = (j16 >> 32) & 2147483647L;
            if (j17 != id6) {
                m2.e(this.f427744a, "FORBID: endTrans UNKNOW_THREAD ticket:%s ParamID:%d nowThr:%d", Long.toHexString(j16), Long.valueOf(j17), Long.valueOf(id6));
                return -2;
            }
            try {
                this.f427745b.d();
                m2.j(this.f427744a, "endTransaction Succ Time:%d thr:%d ticket:(%d,%d) db:%b", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), Long.valueOf(id6), Long.valueOf(j16), Long.valueOf(this.f427751h), Boolean.valueOf(z()));
                this.f427751h = 0L;
                b0 b0Var = this.f427746c;
                if (b0Var != null) {
                    b0Var.w();
                }
                return 0;
            } catch (Exception e16) {
                m2.e(this.f427744a, "endTransaction Error :" + e16.getMessage(), null);
                ql3.f.INSTANCE.idkeyStat(181L, 9L, 1L, false);
                return -3;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [xu4.a0$$f] */
    @Override // ht4.i0
    public boolean i(String str, final String str2) {
        nh5.a.g("sql is null ", !x8.K0(str2));
        if (z()) {
            return ((Boolean) new Object() { // from class: xu4.a0$$f
                public final Object a() throws Exception {
                    String str3 = str2;
                    a0 a0Var = this.f427780a;
                    a0Var.getClass();
                    try {
                        a0Var.f427745b.e(str3);
                        return Boolean.TRUE;
                    } catch (Exception e16) {
                        ql3.f.INSTANCE.idkeyStat(181L, 11L, 1L, false);
                        String message = e16.getMessage();
                        m2.e(a0Var.f427744a, "execSQL Error :" + message, null);
                        if (message == null || !message.contains("no such table")) {
                            return Boolean.FALSE;
                        }
                        w6.h(a0Var.f427747d.f427739c);
                        d0 d0Var = a0Var.f427749f;
                        if (d0Var != null) {
                            z9 z9Var = ((f0) d0Var).f345489a.f345462i;
                            if (z9Var != null) {
                                z9Var.f184830d.i("TablesVersion", "delete from TablesVersion");
                            } else {
                                m2.e("MMKernel.CoreStorage", "tablesVersionStorage is null", null);
                            }
                        }
                        throw e16;
                    }
                }
            }.a()).booleanValue();
        }
        m2.e(this.f427744a, "DB IS CLOSED ! {%s}", new c4());
        return false;
    }

    @Override // ht4.i0
    public Cursor j(String str, String[] strArr) {
        return a(str, strArr, 0);
    }

    /* JADX WARN: Type inference failed for: r12v0, types: [xu4.a0$$a] */
    @Override // ht4.i0
    public Cursor k(final String str, final String[] strArr, final String str2, final String[] strArr2, final String str3, final String str4, final String str5, final int i16) {
        final String str6 = null;
        if (z()) {
            return (Cursor) new Object() { // from class: xu4.a0$$a
                public final Object a() {
                    SQLiteDatabase.CursorFactory cursorFactory;
                    String str7 = str;
                    String[] strArr3 = strArr;
                    String str8 = str2;
                    String[] strArr4 = strArr2;
                    String str9 = str3;
                    String str10 = str4;
                    String str11 = str5;
                    String str12 = str6;
                    a0 a0Var = this.f427752a;
                    a0Var.getClass();
                    try {
                        f fVar = a0Var.f427745b;
                        SQLiteDatabase sQLiteDatabase = fVar.f427814a;
                        SQLiteDatabase sQLiteDatabase2 = sQLiteDatabase != null ? sQLiteDatabase : fVar.f427815b;
                        boolean z16 = (f.f427802k & 2) != 0;
                        int i17 = i16;
                        if (i17 == 4) {
                            cursorFactory = yu4.k.f439817r;
                        } else if (i17 == 100) {
                            cursorFactory = SQLiteDirectCursor.FACTORY;
                        } else if ((vs4.c.a() || z16) && i17 != 0) {
                            cursorFactory = i17 != 1 ? i17 != 2 ? null : SQLiteDirectCursor.FACTORY : SQLiteCursor.FACTORY;
                        }
                        if (f.m()) {
                            f.f427805n.a(sQLiteDatabase2, 1, str7);
                        }
                        com.tencent.wcdb.Cursor cursorQueryWithFactory = sQLiteDatabase2.queryWithFactory(cursorFactory, false, str7, strArr3, str8, strArr4, str9, str10, str11, str12);
                        return i17 != 4 ? new q(cursorQueryWithFactory, str7) : cursorQueryWithFactory;
                    } catch (Exception e16) {
                        ql3.f.INSTANCE.idkeyStat(181L, 10L, 1L, false);
                        m2.e(a0Var.f427744a, "execSQL Error :" + e16.getMessage(), null);
                        return d.a();
                    }
                }
            }.a();
        }
        String str7 = this.f427744a;
        boolean z16 = x8.f182599a;
        m2.e(str7, "DB IS CLOSED ! {%s}", new c4());
        return d.a();
    }

    @Override // ht4.i0
    public Cursor l(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
        return k(str, strArr, str2, strArr2, str3, str4, str5, 0);
    }

    @Override // ht4.i0
    public boolean m() {
        f fVar = this.f427745b;
        return fVar == null || !fVar.n();
    }

    public long n() {
        return b(-1L);
    }

    public void o() {
        p(null);
    }

    public void p(String str) {
        if (this.f427745b == null) {
            return;
        }
        b0 b0Var = this.f427746c;
        if (b0Var != null) {
            b0Var.s();
        }
        String str2 = this.f427744a;
        Boolean boolValueOf = Boolean.valueOf(v());
        String hexString = Long.toHexString(this.f427751h);
        Long lValueOf = Long.valueOf(Thread.currentThread().getId());
        boolean z16 = x8.f182599a;
        m2.s(str2, "begin close db, inTrans:%b ticket:%s  thr:%d {%s}", boolValueOf, hexString, lValueOf, new c4());
        eo.j jVar = new eo.j();
        if (str != null) {
            this.f427748e = str;
        }
        this.f427745b.b();
        this.f427745b = null;
        jVar.a();
    }

    public SQLiteDatabase r() {
        f fVar = this.f427745b;
        SQLiteDatabase sQLiteDatabase = fVar.f427814a;
        return sQLiteDatabase != null ? sQLiteDatabase : fVar.f427815b;
    }

    public long s() {
        return this.f427745b.i();
    }

    public String t() {
        if (z()) {
            return this.f427745b.j();
        }
        String str = this.f427744a;
        boolean z16 = x8.f182599a;
        m2.e(str, "DB IS CLOSED ! {%s}", new c4());
        return null;
    }

    public final void u(String str) {
        String str2 = com.tencent.mm.app.z.f51272c;
        String str3 = a3.f181961b;
        m2.j(this.f427744a, "check process :[%s] [%s] path[%s]", str2, str3, str);
        if (str2 == null || str3 == null || str3.equals(str2)) {
            return;
        }
        nh5.a.g("processName:" + str2 + "  packagename:" + str3, false);
    }

    public synchronized boolean v() {
        if (z()) {
            return this.f427751h > 0;
        }
        String str = this.f427744a;
        boolean z16 = x8.f182599a;
        m2.e(str, "DB IS CLOSED ! {%s}", new c4());
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:123:0x00f7, code lost:
    
        r25 = r14;
     */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x024f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean w(java.lang.String r35, java.lang.String r36, java.lang.String r37, long r38, java.lang.String r40, java.util.HashMap r41, boolean r42) {
        /*
            Method dump skipped, instructions count: 719
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xu4.a0.w(java.lang.String, java.lang.String, java.lang.String, long, java.lang.String, java.util.HashMap, boolean):boolean");
    }

    public boolean x(String str, HashMap map, boolean z16, boolean z17) {
        boolean z18;
        f fVar;
        int iLastIndexOf = str.lastIndexOf("/");
        if (iLastIndexOf != -1) {
            this.f427744a += "." + str.substring(iLastIndexOf + 1);
        }
        u(str);
        a aVar = this.f427747d;
        f fVar2 = aVar.f427737a;
        if (fVar2 != null) {
            fVar2.b();
            aVar.f427737a = null;
        }
        boolean zK = w6.k(str);
        try {
            m2.j("MicroMsg.DBInit", "initSysDB checkini:%b exist:%b db:%s ", Boolean.valueOf(z16), Boolean.valueOf(zK), str);
            aVar.f427737a = f.s(str, z17);
        } catch (SQLiteException unused) {
        }
        if (aVar.c(map, z16, !zK)) {
            z18 = true;
            if (!z18) {
            }
            this.f427745b = null;
            this.f427747d = null;
            m2.e(this.f427744a, "initDB failed.", null);
            return false;
        }
        f fVar3 = aVar.f427737a;
        if (fVar3 != null) {
            fVar3.b();
            aVar.f427737a = null;
        }
        z18 = false;
        if (!z18 && (fVar = this.f427747d.f427737a) != null) {
            this.f427745b = fVar;
            m2.j(this.f427744a, "SqliteDB db %s", fVar);
            return true;
        }
        this.f427745b = null;
        this.f427747d = null;
        m2.e(this.f427744a, "initDB failed.", null);
        return false;
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [xu4.a0$$e] */
    public long y(final String str, final String str2, final ContentValues contentValues, final boolean z16) {
        if (z()) {
            return ((Long) new Object() { // from class: xu4.a0$$e
                public final Object a() throws Exception {
                    String str3 = str2;
                    ContentValues contentValues2 = contentValues;
                    a0 a0Var = this.f427775a;
                    a0Var.getClass();
                    try {
                        f fVar = a0Var.f427745b;
                        SQLiteDatabase sQLiteDatabase = fVar.f427814a;
                        if (sQLiteDatabase == null) {
                            sQLiteDatabase = fVar.f427815b;
                        }
                        boolean zM = f.m();
                        String str4 = str;
                        if (zM) {
                            f.f427805n.a(sQLiteDatabase, 32769, str4);
                        }
                        return Long.valueOf(sQLiteDatabase.insert(str4, str3, contentValues2));
                    } catch (Exception e16) {
                        ql3.f.INSTANCE.idkeyStat(181L, 11L, 1L, false);
                        m2.e(a0Var.f427744a, "insert Error :" + e16.getMessage(), null);
                        if (z16) {
                            throw e16;
                        }
                        return -1L;
                    }
                }
            }.a()).longValue();
        }
        String str3 = this.f427744a;
        boolean z17 = x8.f182599a;
        m2.e(str3, "DB IS CLOSED ! {%s}", new c4());
        return -2L;
    }

    public boolean z() {
        f fVar = this.f427745b;
        if (fVar != null && fVar.n()) {
            return true;
        }
        m2.e(this.f427744a, "DB has been closed :[%s]", Boolean.valueOf(x8.K0(this.f427748e)));
        return false;
    }

    public a0() {
        this.field_MARK_CURSOR_CHECK_IGNORE = 1;
        this.f427744a = "MicroMsg.SqliteDB";
        this.f427745b = null;
        this.f427746c = null;
        this.f427747d = new a();
        this.f427748e = "";
        this.f427749f = null;
        this.f427750g = "";
        new LinkedList();
        this.f427751h = 0L;
    }
}
