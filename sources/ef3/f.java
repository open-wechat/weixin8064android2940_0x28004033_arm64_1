package ef3;

import android.database.Cursor;
import bf3.h;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.database.SQLiteStatement;
import wq4.tb;

/* loaded from: classes7.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public final h f220878a;

    /* renamed from: b, reason: collision with root package name */
    public final SQLiteStatement f220879b;

    /* renamed from: c, reason: collision with root package name */
    public final SQLiteStatement f220880c;

    /* renamed from: d, reason: collision with root package name */
    public final SQLiteStatement f220881d;

    /* renamed from: e, reason: collision with root package name */
    public final SQLiteStatement f220882e;

    /* renamed from: f, reason: collision with root package name */
    public final SQLiteStatement f220883f;

    /* renamed from: g, reason: collision with root package name */
    public final SQLiteStatement f220884g;

    /* renamed from: h, reason: collision with root package name */
    public final SQLiteStatement f220885h;

    public f(h hVar) {
        this.f220878a = hVar;
        if (hVar.e(2L, 0L) != 4) {
            if (hVar.g("C2CMsgAutoDownloadFile")) {
                hVar.b("C2CMsgAutoDownloadFile");
            }
            hVar.c(String.format("CREATE TABLE IF NOT EXISTS %s (id TEXT, fromuser TEXT, realuser TEXT, restype INTEGER, createtime INTEGER, reason INTEGER, status INTEGER, downloadtime INTEGER, msgsvrid LONG, filesize INTEGER, fileext TEXT, opentime INTEGER, priority FLOAT, prioritytype INTEGER, fileid TEXT, PRIMARY KEY(id, msgsvrid));", "C2CMsgAutoDownloadFile"));
            hVar.c(String.format("CREATE INDEX IF NOT EXISTS %s ON %s(priority, createtime);", "C2CMsgAutoDownloadFile_Priority_CreateTime", "C2CMsgAutoDownloadFile"));
            hVar.i(2L, 4L);
        } else {
            m2.j("MicroMsg.Priority.C2CMsgAutoDownloadFileStorage", "Exist Table %s Count %s", "C2CMsgAutoDownloadFile", Integer.valueOf(hVar.f("C2CMsgAutoDownloadFile")));
        }
        this.f220879b = hVar.a(String.format("INSERT OR IGNORE INTO %s (id, fromuser, realuser, restype, createtime, reason, status, downloadtime, msgsvrid, filesize, fileext, opentime, priority, prioritytype, fileid) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?);", "C2CMsgAutoDownloadFile"));
        this.f220880c = hVar.a(String.format("DELETE FROM %s WHERE id = ? AND msgsvrid = ?", "C2CMsgAutoDownloadFile"));
        this.f220881d = hVar.a(String.format("DELETE FROM %s WHERE fromuser = ?;", "C2CMsgAutoDownloadFile"));
        this.f220882e = hVar.a(String.format("UPDATE %s SET status = ? WHERE id = ? AND msgsvrid = ?", "C2CMsgAutoDownloadFile"));
        this.f220883f = hVar.a(String.format("UPDATE %s SET reason = reason | ?, status = ? WHERE id = ? AND msgsvrid = ?", "C2CMsgAutoDownloadFile"));
        this.f220884g = hVar.a(String.format("UPDATE %s SET downloadtime = ?, status = ? WHERE id = ? AND msgsvrid = ? AND downloadtime = 0", "C2CMsgAutoDownloadFile"));
        this.f220885h = hVar.a(String.format("UPDATE %s SET opentime = ? WHERE id = ? AND msgsvrid = ? AND opentime = 0", "C2CMsgAutoDownloadFile"));
    }

    public final tb a(Cursor cursor) {
        tb tbVar = new tb();
        tbVar.f410629d = cursor.getString(0);
        tbVar.f410630e = cursor.getString(1);
        tbVar.f410631f = cursor.getString(2);
        tbVar.f410632g = cursor.getInt(3);
        tbVar.f410633h = cursor.getLong(4);
        tbVar.f410634i = cursor.getInt(5);
        tbVar.f410635m = cursor.getInt(6);
        tbVar.f410636n = cursor.getLong(7);
        tbVar.f410637o = cursor.getLong(8);
        tbVar.f410638p = cursor.getInt(9);
        tbVar.f410639q = cursor.getString(10);
        tbVar.f410640r = cursor.getLong(11);
        tbVar.f410641s = cursor.getFloat(12);
        tbVar.f410642t = cursor.getInt(13);
        tbVar.f410643u = cursor.getString(14);
        return tbVar;
    }

    public tb b(String str, long j16) {
        Cursor cursorH = this.f220878a.h(String.format("SELECT * FROM %s WHERE id = ? AND msgsvrid = ?;", "C2CMsgAutoDownloadFile"), new String[]{str, String.valueOf(j16)});
        try {
            if (cursorH.moveToNext()) {
                return a(cursorH);
            }
            cursorH.close();
            return null;
        } finally {
            cursorH.close();
        }
    }

    public void c(tb tbVar) {
        String str = tbVar.f410629d;
        SQLiteStatement sQLiteStatement = this.f220879b;
        sQLiteStatement.bindString(1, str);
        sQLiteStatement.bindString(2, tbVar.f410630e);
        sQLiteStatement.bindString(3, tbVar.f410631f);
        sQLiteStatement.bindLong(4, tbVar.f410632g);
        sQLiteStatement.bindLong(5, tbVar.f410633h);
        sQLiteStatement.bindLong(6, tbVar.f410634i);
        sQLiteStatement.bindLong(7, tbVar.f410635m);
        sQLiteStatement.bindLong(8, tbVar.f410636n);
        sQLiteStatement.bindLong(9, tbVar.f410637o);
        sQLiteStatement.bindLong(10, tbVar.f410638p);
        sQLiteStatement.bindString(11, tbVar.f410639q);
        sQLiteStatement.bindLong(12, tbVar.f410640r);
        sQLiteStatement.bindDouble(13, tbVar.f410641s);
        sQLiteStatement.bindLong(14, tbVar.f410642t);
        sQLiteStatement.bindString(15, tbVar.f410643u);
        sQLiteStatement.execute();
    }

    public boolean d(String str, long j16) {
        Cursor cursorH = this.f220878a.h(String.format("SELECT 1 FROM %s WHERE id = ? AND msgsvrid = ?", "C2CMsgAutoDownloadFile"), new String[]{str, String.valueOf(j16)});
        try {
            return cursorH.moveToNext();
        } finally {
            cursorH.close();
        }
    }

    public void e(String str, long j16, int i16) {
        SQLiteStatement sQLiteStatement = this.f220882e;
        sQLiteStatement.bindLong(1, i16);
        sQLiteStatement.bindString(2, str);
        sQLiteStatement.bindLong(3, j16);
        m2.j("MicroMsg.Priority.C2CMsgAutoDownloadFileStorage", "updateStatus %s res %s %s %s", Integer.valueOf(sQLiteStatement.executeUpdateDelete()), str, Long.valueOf(j16), Integer.valueOf(i16));
    }
}
