package com.tencent.mm.plugin.fts;

import bv4.n0;
import com.tencent.mm.plugin.fts.jni.FTSJNIUtils;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import com.tencent.tav.coremedia.TimeUtil;
import com.tencent.wcdb.Cursor;
import com.tencent.wcdb.database.SQLiteDatabase;
import com.tencent.wcdb.database.SQLiteDirectCursor;
import com.tencent.wcdb.database.SQLiteDoneException;
import com.tencent.wcdb.database.SQLiteStatement;
import java.util.concurrent.ConcurrentHashMap;
import nt0.w1;
import qp4.m1;
import rg0.j1;
import vn.w0;

/* loaded from: classes9.dex */
public class o implements es2.t {

    /* renamed from: a */
    public SQLiteDatabase f129543a;

    /* renamed from: b */
    public SQLiteStatement f129544b;

    /* renamed from: c */
    public SQLiteStatement f129545c;

    /* renamed from: d */
    public SQLiteStatement f129546d;

    public o(String str) {
        m2.j("MicroMsg.FTS.FTSIndexDB", "Create SearchStorage: %s", str + "FTS5IndexMicroMsg_encrypt.db");
        if (this.f129543a != null) {
            m2.s("MicroMsg.FTS.FTSIndexDB", "before initDB, pre DB is not close, why?", null);
            this.f129543a.close();
        }
        String strO = new r6(str, "FTS5IndexMicroMsg_encrypt.db").o();
        long jCurrentTimeMillis = System.currentTimeMillis();
        j1.i();
        r2 r2VarD = j1.u().d();
        y2 y2Var = y2.USERINFO_FTS_MASTER_DB_ENCRYPT_PWD_STRING_SYNC;
        String strSubstring = (String) r2VarD.m(y2Var, "");
        if (x8.K0(strSubstring)) {
            strSubstring = rj.k.g((j1.b().j() + w0.g(true) + w1.s()).getBytes()).substring(0, 7);
            j1.i();
            j1.u().d().x(y2Var, strSubstring);
        }
        SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(strO, strSubstring.getBytes(), (SQLiteDatabase.CursorFactory) null, ((d0) n0.c(d0.class)).f129190n);
        this.f129543a = sQLiteDatabaseOpenOrCreateDatabase;
        xu4.f fVar = new xu4.f();
        fVar.f427815b = sQLiteDatabaseOpenOrCreateDatabase;
        ((ConcurrentHashMap) xu4.f.f427800i).put(fVar.j(), fVar);
        xu4.f.c(fVar);
        String strG = w0.g(true);
        j1.i();
        byte[] bArrH = rj.k.h((strG + j1.b().h()).getBytes());
        SQLiteDatabase sQLiteDatabase = this.f129543a;
        long jAcquireNativeConnectionHandle = sQLiteDatabase.acquireNativeConnectionHandle("initFTS", false, false);
        r6[] r6VarArrE = new r6(z7.a("/system/usr/icu")).E();
        if (r6VarArrE != null) {
            for (r6 r6Var : r6VarArrE) {
                m2.j("MicroMsg.FTS.FTSIndexDB", "icu file %s", r6Var.getName());
            }
        }
        FTSJNIUtils.nativeInitFts(jAcquireNativeConnectionHandle, bArrH);
        sQLiteDatabase.releaseNativeConnection(jAcquireNativeConnectionHandle, null);
        this.f129543a.rawQuery("PRAGMA journal_mode=WAL;", null).close();
        this.f129543a.execSQL("PRAGMA synchronous=NORMAL;");
        this.f129543a.execSQL(String.format("CREATE TABLE IF NOT EXISTS %s (type INTEGER PRIMARY KEY, version INTEGER);", "FTS5IndexVersion"));
        this.f129544b = this.f129543a.compileStatement(String.format("SELECT version FROM %s WHERE type=?;", "FTS5IndexVersion"));
        this.f129545c = this.f129543a.compileStatement(String.format("INSERT OR REPLACE INTO %s (type, version) VALUES (?, ?);", "FTS5IndexVersion"));
        this.f129546d = this.f129543a.compileStatement(String.format("DELETE FROM %s WHERE type=?", "FTS5IndexVersion"));
        m2.j("MicroMsg.FTS.FTSIndexDB", "initDB index params %d %s %s supportICU %b finalStartBuildMessageTimestamp %s finalStartBuildMessageClientVersion %s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), x8.h0(w6.l(strO), 2.0d), w0.g(true), Boolean.FALSE, m1.d(TimeUtil.YYYY2MM2DD_HH1MM1SS, k(-310L, 0L) / 1000), Integer.toHexString((int) k(-310L, 0L)));
    }

    public static final void f() {
        StringBuilder sb6 = new StringBuilder();
        j1.i();
        sb6.append(j1.u().h());
        sb6.append("FTS5IndexMicroMsg_encrypt.db");
        String string = sb6.toString();
        String[] strArr = {"", "-journal", "-wal", "-shm"};
        for (int i16 = 0; i16 < 4; i16++) {
            String str = string + strArr[i16];
            m2.j("MicroMsg.FTS.FTSIndexDB", "deleteIndexDB %s %s", str, Boolean.valueOf(w6.k(str)));
            w6.h(str);
        }
    }

    public synchronized void a() {
        SQLiteDatabase sQLiteDatabase = this.f129543a;
        if (sQLiteDatabase != null && !sQLiteDatabase.inTransaction()) {
            this.f129543a.beginTransaction();
        }
    }

    public boolean b(int i16, int i17) {
        int iK = (!n("FTS5IndexVersion") || this.f129544b == null) ? 0 : (int) k(i16, 0L);
        m2.j("MicroMsg.FTS.FTSIndexDB", "type=%d | dbVersion=%d | targetVersion=%d", Integer.valueOf(i16), Integer.valueOf(iK), Integer.valueOf(i17));
        return iK == i17;
    }

    public void c() {
        Object[] objArr = new Object[2];
        SQLiteDatabase sQLiteDatabase = this.f129543a;
        objArr[0] = sQLiteDatabase;
        objArr[1] = Boolean.valueOf(sQLiteDatabase != null ? sQLiteDatabase.isOpen() : false);
        m2.s("MicroMsg.FTS.FTSIndexDB", "close db:%s isOpen:%b ", objArr);
        SQLiteDatabase sQLiteDatabase2 = this.f129543a;
        if (sQLiteDatabase2 == null || !sQLiteDatabase2.isOpen()) {
            return;
        }
        m2.s("MicroMsg.FTS.FTSIndexDB", "close in trans :%b ", Boolean.valueOf(this.f129543a.inTransaction()));
        while (this.f129543a.inTransaction()) {
            this.f129543a.endTransaction();
        }
        this.f129544b.close();
        this.f129545c.close();
        this.f129543a.close();
        this.f129543a = null;
    }

    public synchronized void d() {
        SQLiteDatabase sQLiteDatabase = this.f129543a;
        if (sQLiteDatabase != null && sQLiteDatabase.inTransaction()) {
            this.f129543a.setTransactionSuccessful();
            this.f129543a.endTransaction();
        }
    }

    public SQLiteStatement e(String str) {
        return this.f129543a.compileStatement(str);
    }

    public void g(long j16) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f129543a.execSQL(String.format("UPDATE %s SET status=? WHERE entity_id=?;", "FTS5MetaMessage"), new String[]{String.valueOf(-1), String.valueOf(j16)});
        j(String.format("DELETE FROM %s WHERE rowid IN (SELECT docid FROM %s WHERE entity_id=?);", "FTS5IndexMessage", "FTS5MetaMessage"), new String[]{String.valueOf(j16)});
        j(String.format("DELETE FROM %s WHERE entity_id=?", "FTS5MetaMessage"), new String[]{String.valueOf(j16)});
        m2.j("MicroMsg.FTS.FTSIndexDB", "deleteMsgById use time %d msgId %d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), Long.valueOf(j16));
    }

    public void h(String str, long j16) {
        String str2;
        if (!d3.g4(str) && !d3.z3(str)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            j(String.format("DELETE FROM %s WHERE rowid IN (SELECT docid FROM %s WHERE aux_index=? AND timestamp <= ?);", "FTS5IndexMessage", "FTS5MetaMessage"), new String[]{str, String.valueOf(j16)});
            j(String.format("DELETE FROM %s WHERE aux_index=? AND timestamp <= ?", "FTS5MetaMessage"), new String[]{str, String.valueOf(j16)});
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            m2.j("MicroMsg.FTS.FTSIndexDB", "deleteTalkerMsgByTimestamp use time %d talker %s timestamp %s", Long.valueOf(jCurrentTimeMillis2), str, m1.d(TimeUtil.YYYY2MM2DD_HH1MM1SS, j16 / 1000));
            ql3.f fVar = ql3.f.INSTANCE;
            fVar.idkeyStat(729L, 10L, 1L, false);
            if (jCurrentTimeMillis2 > 10000) {
                fVar.idkeyStat(79L, 13L, 1L, false);
                return;
            } else if (jCurrentTimeMillis2 > 1000) {
                fVar.idkeyStat(79L, 12L, 1L, false);
                return;
            } else {
                if (jCurrentTimeMillis2 > 500) {
                    fVar.idkeyStat(79L, 11L, 1L, false);
                    return;
                }
                return;
            }
        }
        if (d3.g4(str)) {
            str2 = "opencustomerservicemsg";
        } else if (!d3.z3(str)) {
            return;
        } else {
            str2 = "appbrandcustomerservicemsg";
        }
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        j(String.format("DELETE FROM %s WHERE rowid IN (SELECT docid FROM %s WHERE aux_index=? AND talker=? AND timestamp <= ?);", "FTS5IndexMessage", "FTS5MetaMessage"), new String[]{str2, str, String.valueOf(j16)});
        j(String.format("DELETE FROM %s WHERE aux_index=? AND talker=? AND timestamp <= ?", "FTS5MetaMessage"), new String[]{str2, str, String.valueOf(j16)});
        long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis3;
        m2.j("MicroMsg.FTS.FTSIndexDB", "deleteKefuTalkerMsgByTimestamp use time %d talker %s timestamp %s", Long.valueOf(jCurrentTimeMillis4), str2, m1.d(TimeUtil.YYYY2MM2DD_HH1MM1SS, j16 / 1000));
        ql3.f fVar2 = ql3.f.INSTANCE;
        fVar2.idkeyStat(729L, 10L, 1L, false);
        if (jCurrentTimeMillis4 > 10000) {
            fVar2.idkeyStat(79L, 13L, 1L, false);
        } else if (jCurrentTimeMillis4 > 1000) {
            fVar2.idkeyStat(79L, 12L, 1L, false);
        } else if (jCurrentTimeMillis4 > 500) {
            fVar2.idkeyStat(79L, 11L, 1L, false);
        }
    }

    public void i(String str) {
        this.f129543a.execSQL(str);
    }

    public void j(String str, Object[] objArr) {
        this.f129543a.execSQL(str, objArr);
    }

    public long k(long j16, long j17) {
        this.f129544b.bindLong(1, j16);
        try {
            return this.f129544b.simpleQueryForLong();
        } catch (SQLiteDoneException unused) {
            return j17;
        }
    }

    public ht4.i0 l() {
        return new ls2.j(this.f129543a);
    }

    public boolean m() {
        SQLiteDatabase sQLiteDatabase = this.f129543a;
        return sQLiteDatabase != null && sQLiteDatabase.inTransaction();
    }

    public boolean n(String str) {
        Cursor cursorRawQuery = this.f129543a.rawQuery("SELECT 1 FROM sqlite_master WHERE type='table' AND name=?;", new String[]{str});
        boolean zMoveToNext = cursorRawQuery.moveToNext();
        cursorRawQuery.close();
        return zMoveToNext;
    }

    public android.database.Cursor o(String str, String[] strArr) {
        return new e(this.f129543a.rawQueryWithFactory(SQLiteDirectCursor.FACTORY, str, strArr, null));
    }

    public void p(long j16, long j17) {
        this.f129545c.bindLong(1, j16);
        this.f129545c.bindLong(2, j17);
        this.f129545c.execute();
    }
}
