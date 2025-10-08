package xl1;

import android.content.ContentValues;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wcdb.Cursor;
import com.tencent.wcdb.database.SQLiteDatabase;
import com.tencent.wcdb.database.SQLiteDirectCursor;
import com.tencent.wcdb.database.SQLiteDoneException;
import com.tencent.wcdb.database.SQLiteStatement;
import com.tencent.wcdb.support.CancellationSignal;
import com.tencent.wcdb.support.OperationCanceledException;
import gl.d4;
import ht4.l0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import rg0.j1;
import xu4.a0;

/* loaded from: classes10.dex */
public class i extends l0 {

    /* renamed from: g */
    public static final String[] f424675g = {l0.getCreateSQLs(h.L, "WxFileIndex3"), "CREATE TABLE IF NOT EXISTS WxFileIndexDirty(msgId INTEGER PRIMARY KEY)", "CREATE TABLE IF NOT EXISTS WxFileIndexRefresh(indexRowId INTEGER PRIMARY KEY)", "CREATE TABLE IF NOT EXISTS WxFileIndexRegistry(id INTEGER PRIMARY KEY, value BLOB)", "CREATE TABLE IF NOT EXISTS WxFileIndexLinkify(id INTEGER PRIMARY KEY, originalPath TEXT, targetPath TEXT, status INT)", "CREATE TABLE IF NOT EXISTS WxFileIndexDownloadMigration(id INTEGER PRIMARY KEY, originalPath TEXT, targetPath TEXT, indexRowId INT, msgId INT, status INT)"};

    /* renamed from: h */
    public static final String[] f424676h = {"CREATE  INDEX IF NOT EXISTS msgid_username_index ON WxFileIndex3 ( msgId,username,msgSubType ) ", "CREATE  INDEX IF NOT EXISTS username_type_index ON WxFileIndex3 ( username,msgtime,msgSubType ) ", "CREATE INDEX IF NOT EXISTS WxFileIndex_uuid ON WxFileIndex3 (linkUUID)"};

    /* renamed from: d */
    public final a0 f424677d;

    /* renamed from: e */
    public volatile long f424678e;

    /* renamed from: f */
    public final HashSet f424679f;

    public i(a0 a0Var) {
        super(a0Var, h.L, "WxFileIndex3", f424676h);
        this.f424678e = -1L;
        this.f424679f = new HashSet();
        this.f424677d = a0Var;
    }

    public static String N2(int[] iArr) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append('(');
        for (int i16 : iArr) {
            sb6.append(i16);
            sb6.append(',');
        }
        sb6.setCharAt(sb6.length() - 1, ')');
        return sb6.toString();
    }

    public static i e1() {
        String str = j1.u().h() + "WxFileIndex.db";
        HashMap map = new HashMap();
        map.put(-346501660, new i$$a());
        return new i(yy0.l0.a(i.class.hashCode(), str, map, true));
    }

    public void C3(int i16, Object obj) {
        SQLiteStatement sQLiteStatementCompileStatement = this.f424677d.r().compileStatement("REPLACE INTO WxFileIndexRegistry VALUES (?, ?)");
        try {
            sQLiteStatementCompileStatement.bindAllArgs(new Object[]{Integer.valueOf(i16), obj});
            sQLiteStatementCompileStatement.execute();
            sQLiteStatementCompileStatement.close();
        } catch (Throwable th6) {
            if (sQLiteStatementCompileStatement != null) {
                try {
                    sQLiteStatementCompileStatement.close();
                } catch (Throwable th7) {
                    th6.addSuppressed(th7);
                }
            }
            throw th6;
        }
    }

    public List D2() {
        Cursor cursorRawQuery = this.f424677d.r().rawQuery("SELECT indexRowId, path FROM WxFileIndexRefresh JOIN WxFileIndex3 ON WxFileIndexRefresh.indexRowId = WxFileIndex3.rowId", null);
        try {
            ArrayList arrayList = new ArrayList();
            while (cursorRawQuery.moveToNext()) {
                arrayList.add(Pair.create(Long.valueOf(cursorRawQuery.getLong(0)), cursorRawQuery.getString(1)));
            }
            cursorRawQuery.close();
            return arrayList;
        } catch (Throwable th6) {
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Throwable th7) {
                    th6.addSuppressed(th7);
                }
            }
            throw th6;
        }
    }

    public boolean F3(long j16, int i16) {
        try {
            this.f424677d.r().execSQL("UPDATE WxFileIndexDownloadMigration SET status = ? WHERE id = ?", new Object[]{Integer.valueOf(i16), Long.valueOf(j16)});
            return true;
        } catch (Throwable th6) {
            throw new RuntimeException("updateLinkify failed : " + th6.getMessage());
        }
    }

    public void G0(Collection collection, boolean z16, CancellationSignal cancellationSignal) {
        if (z16) {
            ArrayList arrayList = new ArrayList(collection.size());
            synchronized (this.f424679f) {
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    long jLongValue = ((Long) it.next()).longValue();
                    if (this.f424679f.add(Long.valueOf(jLongValue))) {
                        arrayList.add(Long.valueOf(jLongValue));
                    }
                }
            }
            collection = arrayList;
        } else {
            synchronized (this.f424679f) {
                this.f424679f.removeAll(collection);
            }
        }
        if (collection.isEmpty()) {
            return;
        }
        SQLiteDatabase sQLiteDatabaseR = this.f424677d.r();
        String str = z16 ? "INSERT OR IGNORE INTO WxFileIndexDirty VALUES (?)" : "DELETE FROM WxFileIndexDirty WHERE msgId = ?";
        Object[] objArr = new Object[1];
        sQLiteDatabaseR.beginTransaction();
        try {
            Iterator it5 = collection.iterator();
            while (it5.hasNext()) {
                objArr[0] = Long.valueOf(((Long) it5.next()).longValue());
                sQLiteDatabaseR.execSQL(str, objArr, cancellationSignal);
            }
            sQLiteDatabaseR.setTransactionSuccessful();
        } finally {
            try {
                sQLiteDatabaseR.endTransaction();
            } catch (RuntimeException unused) {
            }
        }
    }

    public android.database.Cursor G1(long j16, long j17, CancellationSignal cancellationSignal) {
        StringBuilder sb6 = new StringBuilder("SELECT username, sum(diskSpace) AS allSize, sum(CASE WHEN msgSubType IN ");
        int[] iArr = h.M;
        sb6.append(N2(iArr));
        sb6.append(" THEN diskSpace ELSE 0 END) AS mediaSize, sum(CASE WHEN msgSubType IN ");
        int[] iArr2 = h.Q;
        sb6.append(N2(iArr2));
        sb6.append(" THEN diskSpace ELSE 0 END) AS imageSize, sum(CASE WHEN msgSubType IN ");
        int[] iArr3 = h.W;
        sb6.append(N2(iArr3));
        sb6.append(" THEN diskSpace ELSE 0 END) AS videoSize, sum(CASE WHEN msgSubType IN ");
        int[] iArr4 = h.f424674y0;
        sb6.append(N2(iArr4));
        sb6.append(" THEN diskSpace ELSE 0 END) AS fileSize, max(msgtime) AS allTime, max(CASE WHEN msgSubType IN ");
        sb6.append(N2(iArr));
        sb6.append(" THEN msgtime ELSE NULL END) AS mediaTime, max(CASE WHEN msgSubType IN ");
        sb6.append(N2(iArr2));
        sb6.append(" THEN msgtime ELSE NULL END) AS imageTime, max(CASE WHEN msgSubType IN ");
        sb6.append(N2(iArr3));
        sb6.append(" THEN msgtime ELSE NULL END) AS videoTime, max(CASE WHEN msgSubType IN ");
        sb6.append(N2(iArr4));
        sb6.append(" THEN msgtime ELSE NULL END) AS fileTime FROM WxFileIndex3 WHERE size > 0 AND msgtime >= ? AND msgtime <= ?  GROUP BY username");
        return this.f424677d.r().rawQueryWithFactory(SQLiteDirectCursor.FACTORY, sb6.toString(), new Object[]{Long.valueOf(j16), Long.valueOf(j17)}, "WxFileIndex3", cancellationSignal);
    }

    public long H2(int i16, long j16) {
        try {
            SQLiteStatement sQLiteStatementCompileStatement = this.f424677d.r().compileStatement("SELECT value FROM WxFileIndexRegistry WHERE id = ?");
            try {
                sQLiteStatementCompileStatement.bindLong(1, i16);
                long jSimpleQueryForLong = sQLiteStatementCompileStatement.simpleQueryForLong();
                sQLiteStatementCompileStatement.close();
                return jSimpleQueryForLong;
            } finally {
            }
        } catch (SQLiteDoneException unused) {
            return j16;
        }
    }

    public boolean I3(long j16, String str) {
        try {
            this.f424677d.r().execSQL("UPDATE WxFileIndex3 SET path=? WHERE rowid = ?", new Object[]{str, Long.valueOf(j16)});
            return true;
        } catch (Throwable th6) {
            throw new RuntimeException("updateFileFullPath failed : " + th6.getMessage());
        }
    }

    public android.database.Cursor J1(int[][] iArr, boolean z16, boolean z17, boolean z18, long j16, long j17, Boolean bool, boolean z19, CancellationSignal cancellationSignal) {
        StringBuilder sb6 = new StringBuilder(1024);
        sb6.append("SELECT username");
        for (int[] iArr2 : iArr) {
            if (iArr2 == null || iArr2.length == 0) {
                sb6.append(", sum(diskSpace)");
            } else {
                sb6.append(", sum(CASE WHEN msgSubType IN ");
                sb6.append(N2(iArr2));
                sb6.append(" THEN diskSpace ELSE 0 END)");
            }
        }
        if (z16) {
            for (int[] iArr3 : iArr) {
                if (iArr3 == null || iArr3.length == 0) {
                    sb6.append(", max(msgtime)");
                } else {
                    sb6.append(", max(CASE WHEN msgSubType IN ");
                    sb6.append(N2(iArr3));
                    sb6.append(" THEN msgtime ELSE NULL END)");
                }
            }
        }
        if (z17) {
            for (int[] iArr4 : iArr) {
                if (iArr4 == null || iArr4.length == 0) {
                    sb6.append(", count(DISTINCT msgId)");
                } else {
                    sb6.append(", count(DISTINCT CASE WHEN msgSubType IN ");
                    sb6.append(N2(iArr4));
                    sb6.append(" THEN msgId ELSE NULL END)");
                }
            }
        }
        if (z18) {
            for (int[] iArr5 : iArr) {
                if (iArr5 == null || iArr5.length == 0) {
                    sb6.append(", group_concat(DISTINCT msgId)");
                } else {
                    sb6.append(", group_concat(DISTINCT CASE WHEN msgSubType IN ");
                    sb6.append(N2(iArr5));
                    sb6.append(" THEN msgId ELSE NULL END)");
                }
            }
        }
        sb6.append(" FROM WxFileIndex3 WHERE size > 0 AND msgtime >= ? AND msgtime <= ?");
        if (bool != null) {
            sb6.append(" AND flags & 1");
            sb6.append(bool.booleanValue() ? " != 0" : " = 0");
        }
        if (z19) {
            sb6.append(" AND flags & 2 = 0");
        }
        sb6.append(" GROUP BY username");
        return this.f424677d.r().rawQueryWithFactory(SQLiteDirectCursor.FACTORY, sb6.toString(), new Object[]{Long.valueOf(j16), Long.valueOf(j17)}, "WxFileIndex3", cancellationSignal);
    }

    public long J2(String str, String str2, int i16) {
        SQLiteDatabase sQLiteDatabaseR = this.f424677d.r();
        ContentValues contentValues = new ContentValues();
        contentValues.put("originalPath", str);
        contentValues.put("targetPath", str2);
        contentValues.put("status", Integer.valueOf(i16));
        return sQLiteDatabaseR.insert("WxFileIndexLinkify", d4.COL_ID, contentValues);
    }

    public SQLiteDatabase K1() {
        return this.f424677d.r();
    }

    public List M1() {
        Cursor cursorRawQuery = this.f424677d.r().rawQuery("SELECT msgId FROM WxFileIndexDirty", null);
        try {
            ArrayList arrayList = new ArrayList();
            while (cursorRawQuery.moveToNext()) {
                arrayList.add(new g73.a(cursorRawQuery.getLong(0), "talker-ignore"));
            }
            cursorRawQuery.close();
            return arrayList;
        } catch (Throwable th6) {
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Throwable th7) {
                    th6.addSuppressed(th7);
                }
            }
            throw th6;
        }
    }

    public void O0(List list) {
        SQLiteDatabase sQLiteDatabaseR = this.f424677d.r();
        Object[] objArr = new Object[1];
        sQLiteDatabaseR.beginTransaction();
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                objArr[0] = Long.valueOf(((Long) it.next()).longValue());
                sQLiteDatabaseR.execSQL("INSERT OR IGNORE INTO WxFileIndexRefresh SELECT rowId FROM WxFileIndex3 WHERE rowId = ?", objArr);
            }
            sQLiteDatabaseR.setTransactionSuccessful();
        } finally {
            try {
                sQLiteDatabaseR.endTransaction();
            } catch (RuntimeException unused) {
            }
        }
    }

    public boolean P3(long j16, int i16) {
        try {
            this.f424677d.r().execSQL("UPDATE WxFileIndexLinkify SET status = ? WHERE id = ?", new Object[]{Integer.valueOf(i16), Long.valueOf(j16)});
            return true;
        } catch (Throwable th6) {
            throw new RuntimeException("updateLinkify failed : " + th6.getMessage());
        }
    }

    public void R0(List list) {
        SQLiteDatabase sQLiteDatabaseR = this.f424677d.r();
        ArrayList arrayList = new ArrayList();
        sQLiteDatabaseR.beginTransaction();
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                h hVar = (h) it.next();
                sQLiteDatabaseR.execSQL("UPDATE WxFileIndex3 SET diskSpace = ?, linkUUID = ? WHERE rowId = ?", new Object[]{Long.valueOf(hVar.field_diskSpace), hVar.field_linkUUID, Long.valueOf(hVar.systemRowid)});
                arrayList.add(Long.valueOf(hVar.systemRowid));
            }
            sQLiteDatabaseR.execSQL("DELETE FROM WxFileIndexRefresh WHERE indexRowId IN " + ("(" + TextUtils.join(",", arrayList) + ")"));
            sQLiteDatabaseR.setTransactionSuccessful();
        } finally {
            try {
                sQLiteDatabaseR.endTransaction();
            } catch (RuntimeException unused) {
            }
        }
    }

    public void S0(List list, List list2, long j16, CancellationSignal cancellationSignal) {
        String str = "(" + TextUtils.join(",", list) + ")";
        synchronized (this.f424679f) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.f424679f.remove((Long) it.next());
            }
        }
        SQLiteDatabase sQLiteDatabaseR = this.f424677d.r();
        sQLiteDatabaseR.beginTransaction();
        try {
            sQLiteDatabaseR.execSQL("INSERT OR IGNORE INTO WxFileIndexRefresh SELECT rowId FROM WxFileIndex3 WHERE linkUUID IN (SELECT linkUUID FROM WxFileIndex3 WHERE msgId IN " + str + " AND linkUUID IS NOT NULL)", null, cancellationSignal);
            sQLiteDatabaseR.execSQL("DELETE FROM WxFileIndexRefresh WHERE indexRowId IN (SELECT rowId FROM WxFileIndex3 WHERE msgId IN " + str + ")", null, cancellationSignal);
            StringBuilder sb6 = new StringBuilder();
            sb6.append("DELETE FROM WxFileIndex3 WHERE msgId IN ");
            sb6.append(str);
            sQLiteDatabaseR.execSQL(sb6.toString(), null, cancellationSignal);
            Iterator it5 = list2.iterator();
            while (it5.hasNext()) {
                h hVar = (h) it5.next();
                if (cancellationSignal != null) {
                    cancellationSignal.throwIfCanceled();
                }
                long jInsert = sQLiteDatabaseR.insert("WxFileIndex3", "msgId", hVar.convertTo());
                byte[] bArr = hVar.field_linkUUID;
                if (bArr != null) {
                    sQLiteDatabaseR.execSQL("INSERT OR IGNORE INTO WxFileIndexRefresh SELECT rowId FROM WxFileIndex3 WHERE linkUUID = ? AND rowId != ?", new Object[]{bArr, Long.valueOf(jInsert)});
                }
            }
            sQLiteDatabaseR.execSQL("DELETE FROM WxFileIndexDirty WHERE msgId IN " + str, null, cancellationSignal);
            if (j16 >= 0) {
                p3(j16);
            }
            sQLiteDatabaseR.setTransactionSuccessful();
            try {
                sQLiteDatabaseR.endTransaction();
            } catch (RuntimeException e16) {
                m2.n("MicroMsg.WxFileIndexStorage", e16, "Cannot end transaction", new Object[0]);
            }
        } catch (Throwable th6) {
            try {
                sQLiteDatabaseR.endTransaction();
            } catch (RuntimeException e17) {
                m2.n("MicroMsg.WxFileIndexStorage", e17, "Cannot end transaction", new Object[0]);
            }
            throw th6;
        }
    }

    public android.database.Cursor W2(String[] strArr, int[] iArr, CancellationSignal cancellationSignal) {
        SQLiteDatabase sQLiteDatabaseR = this.f424677d.r();
        String strJoin = TextUtils.join(",", strArr);
        return sQLiteDatabaseR.rawQueryWithFactory(SQLiteDirectCursor.FACTORY, "SELECT " + strJoin + " FROM WxFileIndex3 WHERE msgSubType IN " + N2(iArr), null, "WxFileIndex3", cancellationSignal);
    }

    public android.database.Cursor X1() {
        return this.f424677d.r().rawQueryWithFactory(SQLiteDirectCursor.FACTORY, "SELECT group_concat(path, '|'), group_concat(rowid, '|'), group_concat(msgId, '|'), count(path), size, hash FROM WxFileIndex3 WHERE hash IS NOT NULL GROUP BY size,hash HAVING count(path) > 1 ORDER BY size DESC", null, "WxFileIndex3");
    }

    public long c2() {
        long j16 = this.f424678e;
        if (j16 >= 0) {
            return j16;
        }
        try {
            Cursor cursorRawQueryWithFactory = this.f424677d.r().rawQueryWithFactory(SQLiteDirectCursor.FACTORY, "SELECT value FROM WxFileIndexRegistry WHERE id = ?", new Object[]{1}, "WxFileIndexRegistry");
            try {
                if (!cursorRawQueryWithFactory.moveToFirst()) {
                    cursorRawQueryWithFactory.close();
                    return -1L;
                }
                long j17 = cursorRawQueryWithFactory.getLong(0);
                this.f424678e = j17;
                cursorRawQueryWithFactory.close();
                return j17;
            } finally {
            }
        } catch (RuntimeException e16) {
            m2.n("MicroMsg.WxFileIndexStorage", e16, "Cannot read LinearScanCursor", new Object[0]);
            return -1L;
        }
    }

    public void d1(CancellationSignal cancellationSignal) {
        this.f424677d.r().execSQL("DELETE FROM WxFileIndexRefresh WHERE indexRowId NOT IN (SELECT msgId FROM WxFileIndex3)", null, cancellationSignal);
    }

    public void g1(CancellationSignal cancellationSignal) {
        SQLiteDatabase sQLiteDatabaseR = this.f424677d.r();
        sQLiteDatabaseR.execSQL("DROP TABLE IF EXISTS WxFileIndex", null, cancellationSignal);
        sQLiteDatabaseR.execSQL("DROP TABLE IF EXISTS WxFileIndex2", null, cancellationSignal);
    }

    public android.database.Cursor i2(long j16, long j17) {
        return this.f424677d.r().rawQueryWithFactory(SQLiteDirectCursor.FACTORY, "SELECT username, sum(size) AS allSize, min(msgtime) AS firstTime, max(msgtime) AS lastTime FROM WxFileIndex3 WHERE size > 0 AND msgtime >= ? AND msgtime <= ?  GROUP BY username", new Object[]{Long.valueOf(j16), Long.valueOf(j17)}, "WxFileIndex3");
    }

    public void i3(int[] iArr, CancellationSignal cancellationSignal) {
        this.f424677d.r().execSQL("INSERT OR IGNORE INTO WxFileIndexDirty SELECT DISTINCT msgId FROM WxFileIndex3 WHERE msgSubType IN " + N2(iArr), null, cancellationSignal);
    }

    public void k3(long j16, boolean z16, CancellationSignal cancellationSignal) {
        if (z16) {
            synchronized (this.f424679f) {
                if (this.f424679f.contains(Long.valueOf(j16))) {
                    return;
                }
            }
        }
        this.f424677d.r().execSQL(z16 ? "INSERT OR IGNORE INTO WxFileIndexDirty VALUES (?)" : "DELETE FROM WxFileIndexDirty WHERE msgId = ?", new Object[]{Long.valueOf(j16)}, cancellationSignal);
        synchronized (this.f424679f) {
            if (z16) {
                this.f424679f.add(Long.valueOf(j16));
            } else {
                this.f424679f.remove(Long.valueOf(j16));
            }
        }
    }

    public android.database.Cursor m1(CancellationSignal cancellationSignal) {
        return this.f424677d.r().rawQueryWithFactory(SQLiteDirectCursor.FACTORY, "SELECT sum(size), sum(diskSpace) FROM WxFileIndex3", null, "WxFileIndex3", cancellationSignal);
    }

    public void m3(boolean z16, long j16, int i16, CancellationSignal cancellationSignal) {
        boolean z17;
        boolean z18;
        SQLiteDatabase sQLiteDatabaseR = this.f424677d.r();
        sQLiteDatabaseR.beginTransaction();
        try {
            try {
                int iH2 = (int) H2(2, 0L);
                long jH2 = H2(3, 0L);
                m2.j("MicroMsg.WxFileIndexStorage", "Check DB version: %d, code version: %d, rescan old: %d, rescan new: %d", Integer.valueOf(iH2), 2, Long.valueOf(jH2), Long.valueOf(j16));
                z18 = jH2 < j16;
                z17 = iH2 != 2 || z18 || z16;
            } catch (RuntimeException e16) {
                try {
                    try {
                        m2.n("MicroMsg.WxFileIndexStorage", e16, "Cannot get DB VERSION, force update", new Object[0]);
                        z17 = true;
                        z18 = true;
                    } catch (OperationCanceledException unused) {
                        m2.s("MicroMsg.WxFileIndexStorage", "Check for update cancelled.", null);
                    }
                } catch (RuntimeException e17) {
                    m2.n("MicroMsg.WxFileIndexStorage", e17, "Check for update failed.", new Object[0]);
                }
            }
            if (z17) {
                this.f424678e = -1L;
                m2.j("MicroMsg.WxFileIndexStorage", "Flush DB and update", null);
                sQLiteDatabaseR.execSQL("DELETE FROM WxFileIndex3", null, cancellationSignal);
                sQLiteDatabaseR.execSQL("DELETE FROM WxFileIndexDirty", null, cancellationSignal);
                sQLiteDatabaseR.execSQL("DELETE FROM WxFileIndexRefresh", null, cancellationSignal);
                sQLiteDatabaseR.execSQL("DELETE FROM WxFileIndexRegistry WHERE id = ?", new Object[]{1});
                C3(2, 2);
                C3(5, Integer.valueOf(i16));
                if (z18) {
                    sQLiteDatabaseR.execSQL("REPLACE INTO WxFileIndexRegistry VALUES (?, ?)", new Object[]{3, Long.valueOf(j16)});
                }
                synchronized (this.f424679f) {
                    this.f424679f.clear();
                }
                sQLiteDatabaseR.setTransactionSuccessful();
            }
        } finally {
            try {
                sQLiteDatabaseR.endTransaction();
            } catch (RuntimeException unused2) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v0, types: [xl1.i] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public List o2(String str, long j16, long j17, int[] iArr, boolean z16, boolean z17, boolean z18) throws Throwable {
        boolean z19 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ArrayList arrayList = new ArrayList();
        int i16 = str;
        try {
            android.database.Cursor cursorV2 = v2(i16, j16, j17, iArr, z16, z17, z18 ? new String[]{"msgId, path, diskSpace, linkUUID"} : null, null);
            while (cursorV2.moveToNext()) {
                try {
                    try {
                        h hVar = new h();
                        if (z18) {
                            i16 = 0;
                            i16 = 0;
                            try {
                                hVar.field_msgId = cursorV2.getLong(0);
                                hVar.field_path = cursorV2.getString(1);
                                hVar.field_diskSpace = cursorV2.getLong(2);
                                hVar.field_linkUUID = cursorV2.getBlob(3);
                                hVar.systemRowid = cursorV2.getLong(4);
                                hVar.field_username = str;
                            } catch (Throwable th6) {
                                th = th6;
                                Throwable th7 = th;
                                if (cursorV2 == null) {
                                    throw th7;
                                }
                                try {
                                    cursorV2.close();
                                    throw th7;
                                } catch (Throwable th8) {
                                    th7.addSuppressed(th8);
                                    throw th7;
                                }
                            }
                        } else {
                            i16 = 0;
                            hVar.convertFrom(cursorV2);
                        }
                        arrayList.add(hVar);
                    } catch (Exception e16) {
                        e = e16;
                        m2.n("MicroMsg.WxFileIndexStorage", e, "getMediaWxFileIndex failed", new Object[i16]);
                        m2.j("MicroMsg.WxFileIndexStorage", "getMediaWxFileIndex [%s] size[%d] cost[%d] ", str, Integer.valueOf(arrayList.size()), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
                        return arrayList;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    i16 = 0;
                }
            }
            cursorV2.close();
        } catch (Exception e17) {
            e = e17;
            i16 = 0;
        }
        m2.j("MicroMsg.WxFileIndexStorage", "getMediaWxFileIndex [%s] size[%d] cost[%d] ", str, Integer.valueOf(arrayList.size()), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        return arrayList;
    }

    public void p3(long j16) {
        try {
            this.f424677d.r().execSQL("REPLACE INTO WxFileIndexRegistry VALUES(?, ?)", new Object[]{1, Long.valueOf(j16)});
            this.f424678e = j16;
        } catch (RuntimeException e16) {
            m2.n("MicroMsg.WxFileIndexStorage", e16, "Cannot write LinearScanCursor", new Object[0]);
            this.f424678e = -1L;
        }
    }

    public h r1(long j16, int i16) {
        String str = "select *, rowid from WxFileIndex3  where msgId=" + j16 + " AND msgSubType=" + i16;
        h hVar = new h();
        android.database.Cursor cursorA = null;
        try {
            cursorA = this.f424677d.a(str, null, 0);
        } catch (Throwable unused) {
            if (cursorA != null) {
            }
        }
        if (cursorA != null && cursorA.getCount() != 0) {
            cursorA.moveToNext();
            hVar.convertFrom(cursorA);
            cursorA.close();
            return hVar;
        }
        if (cursorA != null) {
            cursorA.close();
        }
        return hVar;
    }

    public android.database.Cursor v1(long j16, String[] strArr) {
        try {
            return this.f424677d.l("WxFileIndex3", strArr, "msgId=?", new String[]{"" + j16}, null, null, null);
        } catch (Exception unused) {
            return null;
        }
    }

    public android.database.Cursor v2(String str, long j16, long j17, int[] iArr, boolean z16, boolean z17, String[] strArr, CancellationSignal cancellationSignal) {
        int[] iArrCopyOf;
        String str2 = iArr != null ? " AND msgSubType IN " + N2(iArr) : "";
        if (z16) {
            if (iArr == null) {
                iArrCopyOf = h.M;
            } else {
                int[] iArr2 = new int[iArr.length];
                int i16 = 0;
                for (int i17 : iArr) {
                    if (Arrays.binarySearch(h.M, i17) >= 0) {
                        iArr2[i16] = i17;
                        i16++;
                    }
                }
                iArrCopyOf = Arrays.copyOf(iArr2, i16);
            }
            str2 = str2 + " AND msgId IN (SELECT msgId FROM WxFileIndex3 WHERE msgSubType IN " + N2(iArrCopyOf) + ")";
        }
        return this.f424677d.r().rawQueryWithFactory(SQLiteDirectCursor.FACTORY, "SELECT " + (strArr == null ? "*" : TextUtils.join(",", strArr)) + ", rowid FROM WxFileIndex3" + (str == null ? " WHERE" : " WHERE username = ?3 AND") + " msgtime > ?1 AND msgtime <= ?2" + str2 + (z17 ? " ORDER BY msgtime DESC, msgSubType ASC" : ""), str == null ? new Object[]{Long.valueOf(j17), Long.valueOf(j16)} : new Object[]{Long.valueOf(j17), Long.valueOf(j16), str}, "WxFileIndex3", cancellationSignal);
    }

    public void x0(List list, CancellationSignal cancellationSignal) {
        SQLiteDatabase sQLiteDatabaseR = this.f424677d.r();
        Object[] objArr = new Object[1];
        sQLiteDatabaseR.beginTransaction();
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                h hVar = (h) it.next();
                objArr[0] = Long.valueOf(hVar.systemRowid);
                if (hVar.field_linkUUID != null) {
                    sQLiteDatabaseR.execSQL("INSERT OR IGNORE INTO WxFileIndexRefresh SELECT rowId FROM WxFileIndex3 WHERE linkUUID IN (SELECT linkUUID FROM WxFileIndex3 WHERE rowId = ? AND linkUUID IS NOT NULL)", objArr, cancellationSignal);
                    sQLiteDatabaseR.execSQL("DELETE FROM WxFileIndexRefresh WHERE indexRowId = ?", objArr);
                }
                sQLiteDatabaseR.execSQL("DELETE FROM WxFileIndex3 WHERE rowId = ?", objArr);
            }
            sQLiteDatabaseR.setTransactionSuccessful();
        } finally {
            try {
                sQLiteDatabaseR.endTransaction();
            } catch (RuntimeException unused) {
            }
        }
    }
}
