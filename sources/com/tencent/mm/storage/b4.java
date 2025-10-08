package com.tencent.mm.storage;

import android.content.ContentValues;
import com.tencent.wcdb.DatabaseUtils;
import com.tencent.wcdb.core.Database;
import com.tencent.wcdb.database.SQLiteDatabase;
import com.tencent.wcdb.database.SQLiteDoneException;

/* loaded from: classes7.dex */
public class b4 extends ht4.q0 implements s53.p {

    /* renamed from: f */
    public static final String[] f183250f = {"CREATE TABLE IF NOT EXISTS DeletedConversationInfo ( userName TEXT  PRIMARY KEY , lastSeq LONG  , reserved1 INT  , reserved2 LONG  , reserved3 TEXT  ) ", "CREATE INDEX IF NOT EXISTS createTimeIndex  ON DeletedConversationInfo ( reserved2 )"};

    /* renamed from: d */
    public final rj.j f183251d = new mn0.i(50);

    /* renamed from: e */
    public final xu4.a0 f183252e;

    public b4(xu4.a0 a0Var) {
        this.f183252e = a0Var;
    }

    public long e0(String str) {
        if (str == null) {
            return 0L;
        }
        rj.j jVar = this.f183251d;
        Long l16 = (Long) ((on0.f) jVar).get(str);
        if (l16 != null) {
            return l16.longValue();
        }
        long jS0 = s0("SELECT max(reserved2) FROM DeletedConversationInfo WHERE userName=? OR userName=''", new String[]{str});
        long j16 = jS0 != Database.DictDefaultMatchValue ? jS0 : 0L;
        ((on0.f) jVar).put(str, Long.valueOf(j16));
        return j16;
    }

    public boolean q0() {
        return s0("SELECT reserved2 FROM DeletedConversationInfo WHERE reserved2 > 0 LIMIT 1", null) > 0;
    }

    public final long s0(String str, String[] strArr) {
        try {
            return DatabaseUtils.longForQuery(this.f183252e.r(), str, strArr);
        } catch (SQLiteDoneException unused) {
            return 0L;
        } catch (IllegalStateException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.DeletedConversationInfoStorage", e16, "longForQuery failed", new Object[0]);
            return 0L;
        }
    }

    public boolean t0(String str, long j16) {
        SQLiteDatabase sQLiteDatabaseR = this.f183252e.r();
        try {
            try {
                sQLiteDatabaseR.beginTransaction();
                ContentValues contentValues = new ContentValues();
                contentValues.put("reserved2", Long.valueOf(j16));
                if (!(sQLiteDatabaseR.update("DeletedConversationInfo", contentValues, "userName=?", new String[]{str}) > 0)) {
                    contentValues.put("userName", str);
                    contentValues.put("lastSeq", (Integer) 0);
                    contentValues.put("reserved2", Long.valueOf(j16));
                    sQLiteDatabaseR.replace("DeletedConversationInfo", "userName", contentValues);
                }
                sQLiteDatabaseR.setTransactionSuccessful();
                rj.j jVar = this.f183251d;
                if (str == null || !str.isEmpty()) {
                    ((on0.f) jVar).put(str, Long.valueOf(j16));
                } else {
                    ((on0.f) jVar).clear();
                }
                if (sQLiteDatabaseR.isOpen() && sQLiteDatabaseR.inTransaction()) {
                    sQLiteDatabaseR.endTransaction();
                }
                doNotify(str);
                return true;
            } catch (IllegalStateException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.DeletedConversationInfoStorage", e16, "replaceCreateTime failed", new Object[0]);
                if (sQLiteDatabaseR.isOpen() && sQLiteDatabaseR.inTransaction()) {
                    sQLiteDatabaseR.endTransaction();
                }
                return false;
            }
        } catch (Throwable th6) {
            if (sQLiteDatabaseR.isOpen() && sQLiteDatabaseR.inTransaction()) {
                sQLiteDatabaseR.endTransaction();
            }
            throw th6;
        }
    }

    public boolean x0(String str, long j16) {
        if (str == null) {
            return false;
        }
        SQLiteDatabase sQLiteDatabaseR = this.f183252e.r();
        try {
            try {
                sQLiteDatabaseR.beginTransaction();
                ContentValues contentValues = new ContentValues();
                contentValues.put("lastSeq", Long.valueOf(j16));
                if (!(sQLiteDatabaseR.update("DeletedConversationInfo", contentValues, "userName=?", new String[]{str}) > 0)) {
                    contentValues.put("userName", str);
                    contentValues.put("lastSeq", Long.valueOf(j16));
                    contentValues.put("reserved2", (Integer) 0);
                    sQLiteDatabaseR.replace("DeletedConversationInfo", "userName", contentValues);
                }
                sQLiteDatabaseR.setTransactionSuccessful();
                if (sQLiteDatabaseR.inTransaction()) {
                    sQLiteDatabaseR.endTransaction();
                }
                doNotify(str);
                return true;
            } catch (IllegalStateException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.DeletedConversationInfoStorage", e16, "replaceLastSeq failed", new Object[0]);
                if (sQLiteDatabaseR.inTransaction()) {
                    sQLiteDatabaseR.endTransaction();
                }
                return false;
            }
        } catch (Throwable th6) {
            if (sQLiteDatabaseR.inTransaction()) {
                sQLiteDatabaseR.endTransaction();
            }
            throw th6;
        }
    }
}
