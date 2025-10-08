package bf3;

import com.tencent.mm.plugin.priority.model.PriorityJni;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.wcdb.Cursor;
import com.tencent.wcdb.DatabaseErrorHandler;
import com.tencent.wcdb.database.SQLiteDatabase;
import com.tencent.wcdb.database.SQLiteDirectCursor;
import com.tencent.wcdb.database.SQLiteDoneException;
import com.tencent.wcdb.database.SQLiteStatement;
import java.util.concurrent.ConcurrentHashMap;
import nt0.w1;
import rg0.j1;
import vn.w0;

/* loaded from: classes7.dex */
public class h {

    /* renamed from: a */
    public SQLiteDatabase f15064a;

    /* renamed from: b */
    public final SQLiteStatement f15065b;

    /* renamed from: c */
    public final SQLiteStatement f15066c;

    /* renamed from: d */
    public final SQLiteStatement f15067d;

    public h(String str) {
        if (this.f15064a != null) {
            m2.s("MicroMsg.Priority.PriorityDB", "before initDB, pre DB is not close, why?", null);
            this.f15064a.close();
        }
        String strO = new r6(str, "MicroMsgPriority.db").o();
        long jCurrentTimeMillis = System.currentTimeMillis();
        SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(strO, rj.k.g((j1.b().j() + w1.s() + w0.g(true)).getBytes()).substring(0, 7).getBytes(), (SQLiteDatabase.CursorFactory) null, (DatabaseErrorHandler) null);
        this.f15064a = sQLiteDatabaseOpenOrCreateDatabase;
        xu4.f fVar = new xu4.f();
        fVar.f427815b = sQLiteDatabaseOpenOrCreateDatabase;
        ((ConcurrentHashMap) xu4.f.f427800i).put(fVar.j(), fVar);
        xu4.f.c(fVar);
        SQLiteDatabase sQLiteDatabase = this.f15064a;
        long jAcquireNativeConnectionHandle = sQLiteDatabase.acquireNativeConnectionHandle("initPriority", false, false);
        PriorityJni.nativeInit(jAcquireNativeConnectionHandle);
        sQLiteDatabase.releaseNativeConnection(jAcquireNativeConnectionHandle, null);
        this.f15064a.execSQL(String.format("CREATE TABLE IF NOT EXISTS %s (type INTEGER PRIMARY KEY, version INTEGER);", "PriorityConfig"));
        this.f15065b = this.f15064a.compileStatement(String.format("SELECT version FROM %s WHERE type=?;", "PriorityConfig"));
        this.f15066c = this.f15064a.compileStatement(String.format("INSERT OR REPLACE INTO %s (type, version) VALUES (?, ?);", "PriorityConfig"));
        this.f15067d = this.f15064a.compileStatement(String.format("DELETE FROM %s WHERE type=?", "PriorityConfig"));
        m2.j("MicroMsg.Priority.PriorityDB", "initDB index params %d %s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), x8.h0(w6.l(strO), 100.0d));
    }

    public SQLiteStatement a(String str) {
        return this.f15064a.compileStatement(str);
    }

    public void b(String str) {
        this.f15064a.execSQL(String.format("DROP TABLE %s", str));
    }

    public void c(String str) {
        this.f15064a.execSQL(str);
    }

    public void d(String str, Object[] objArr) {
        this.f15064a.execSQL(str, objArr);
    }

    public long e(long j16, long j17) {
        SQLiteStatement sQLiteStatement = this.f15065b;
        sQLiteStatement.bindLong(1, j16);
        try {
            return sQLiteStatement.simpleQueryForLong();
        } catch (SQLiteDoneException unused) {
            return j17;
        }
    }

    public int f(String str) {
        Cursor cursorRawQuery = this.f15064a.rawQuery(String.format("SELECT count(*) FROM %s;", str), null);
        try {
            if (cursorRawQuery.moveToNext()) {
                return cursorRawQuery.getInt(0);
            }
            return 0;
        } finally {
            cursorRawQuery.close();
        }
    }

    public boolean g(String str) {
        Cursor cursorRawQuery = this.f15064a.rawQuery("SELECT 1 FROM sqlite_master WHERE type='table' AND name=?;", new String[]{str});
        boolean zMoveToNext = cursorRawQuery.moveToNext();
        cursorRawQuery.close();
        return zMoveToNext;
    }

    public android.database.Cursor h(String str, String[] strArr) {
        return this.f15064a.rawQueryWithFactory(SQLiteDirectCursor.FACTORY, str, strArr, null);
    }

    public void i(long j16, long j17) {
        SQLiteStatement sQLiteStatement = this.f15066c;
        sQLiteStatement.bindLong(1, j16);
        sQLiteStatement.bindLong(2, j17);
        sQLiteStatement.execute();
    }
}
