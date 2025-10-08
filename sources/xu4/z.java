package xu4;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteQueryBuilder;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.base.WCDBCorruptOrIOException;
import com.tencent.wcdb.base.WCDBException;
import com.tencent.wcdb.compat.SQLiteDatabase;
import com.tencent.wcdb.compat.ValueCursorCompat;
import com.tencent.wcdb.core.Database;
import ht4.i0;
import java.util.HashSet;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public class z implements i0 {

    /* renamed from: c */
    public static final Pattern f427854c = Pattern.compile("^[\\s]*CREATE[\\s]+TABLE[\\s]*", 2);

    /* renamed from: d */
    public static final HashSet f427855d = new HashSet();

    /* renamed from: a */
    public final SQLiteDatabase f427856a;

    /* renamed from: b */
    public final boolean f427857b;

    public z(Database database, boolean z16) {
        this.f427856a = SQLiteDatabase.wrap(database);
        this.f427857b = z16;
    }

    public static Cursor n(Cursor cursor, String str) {
        if (ValueCursorCompat.isValueCursor(cursor) && cursor.getCount() > 10000 && f427855d.add(str)) {
            m2.s("MicroMsg.SQLiteWrapper", "Returned cursor is too big: %d, sql: %s", Integer.valueOf(cursor.getCount()), str);
            ql3.f.INSTANCE.c(21019, 0, Integer.valueOf(cursor.getCount()), 66030, "", str.replace(',', ';'));
        }
        return cursor;
    }

    @Override // ht4.i0
    public Cursor a(String str, String[] strArr, int i16) {
        return j(str, strArr);
    }

    @Override // ht4.i0
    public long b(long j16) {
        try {
            this.f427856a.beginTransaction();
            return System.currentTimeMillis();
        } catch (RuntimeException e16) {
            o(e16);
            m2.n("MicroMsg.SQLiteWrapper", e16, "Begin transaction failed.", new Object[0]);
            return -1L;
        }
    }

    @Override // ht4.i0
    public long c(String str, String str2, ContentValues contentValues) {
        try {
            return this.f427856a.insertOrThrow(str, str2, contentValues);
        } catch (RuntimeException e16) {
            o(e16);
            m2.e("MicroMsg.SQLiteWrapper", "Insert failed: " + e16.getMessage(), null);
            return -1L;
        }
    }

    @Override // ht4.i0
    public void close() {
        this.f427856a.close();
    }

    @Override // ht4.i0
    public long d(String str, String str2, ContentValues contentValues) {
        try {
            return this.f427856a.replaceOrThrow(str, str2, contentValues);
        } catch (RuntimeException e16) {
            o(e16);
            m2.e("MicroMsg.SQLiteWrapper", "Replace failed: " + e16.getMessage(), null);
            return -1L;
        }
    }

    @Override // ht4.i0
    public int delete(String str, String str2, String[] strArr) {
        try {
            return this.f427856a.delete(str, str2, strArr);
        } catch (RuntimeException e16) {
            o(e16);
            m2.n("MicroMsg.SQLiteWrapper", e16, "Delete failed.", new Object[0]);
            return -1;
        }
    }

    @Override // ht4.i0
    public int e(String str, ContentValues contentValues, String str2, String[] strArr) {
        try {
            return this.f427856a.update(str, contentValues, str2, strArr);
        } catch (RuntimeException e16) {
            o(e16);
            m2.e("MicroMsg.SQLiteWrapper", "Update failed: " + e16.getMessage(), null);
            return -1;
        }
    }

    @Override // ht4.i0
    public Cursor f(String str, String[] strArr) {
        return new y(new z$$a(this, str, strArr));
    }

    @Override // ht4.i0
    public long g(String str, String str2, ContentValues contentValues) {
        return this.f427856a.insertOrThrow(str, str2, contentValues);
    }

    @Override // ht4.i0
    public int h(long j16) {
        SQLiteDatabase sQLiteDatabase = this.f427856a;
        try {
            sQLiteDatabase.setTransactionSuccessful();
            sQLiteDatabase.endTransaction();
            return 0;
        } catch (RuntimeException e16) {
            o(e16);
            m2.n("MicroMsg.SQLiteWrapper", e16, "End transaction failed.", new Object[0]);
            return -1;
        }
    }

    @Override // ht4.i0
    public boolean i(String str, String str2) {
        try {
            this.f427856a.execSQL(str2);
            return true;
        } catch (RuntimeException e16) {
            o(e16);
            m2.n("MicroMsg.SQLiteWrapper", e16, "Execute failed.", new Object[0]);
            return false;
        }
    }

    @Override // ht4.i0
    public Cursor j(String str, String[] strArr) {
        try {
            Cursor cursorRawQuery = this.f427856a.rawQuery(str, strArr);
            n(cursorRawQuery, str);
            return cursorRawQuery;
        } catch (RuntimeException e16) {
            o(e16);
            m2.n("MicroMsg.SQLiteWrapper", e16, "Query failed.", new Object[0]);
            return d.a();
        }
    }

    @Override // ht4.i0
    public Cursor k(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, int i16) {
        return j(SQLiteQueryBuilder.buildQueryString(false, str, strArr, str2, str3, str4, str5, null), strArr2);
    }

    @Override // ht4.i0
    public Cursor l(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
        return j(SQLiteQueryBuilder.buildQueryString(false, str, strArr, str2, str3, str4, str5, null), strArr2);
    }

    @Override // ht4.i0
    public boolean m() {
        return !this.f427856a.isOpen();
    }

    public final void o(RuntimeException runtimeException) {
        if (this.f427857b && (runtimeException instanceof WCDBCorruptOrIOException)) {
            WCDBCorruptOrIOException wCDBCorruptOrIOException = (WCDBCorruptOrIOException) runtimeException;
            WCDBException.Code code = wCDBCorruptOrIOException.code;
            if (code == WCDBException.Code.Corrupt || code == WCDBException.Code.NotADatabase) {
                throw wCDBCorruptOrIOException;
            }
        }
    }
}
