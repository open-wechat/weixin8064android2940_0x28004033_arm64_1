package ls2;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import com.tencent.wcdb.database.SQLiteDatabase;
import ht4.i0;

/* loaded from: classes10.dex */
public class j implements i0 {

    /* renamed from: a, reason: collision with root package name */
    public final SQLiteDatabase f300255a;

    public j(SQLiteDatabase sQLiteDatabase) {
        this.f300255a = sQLiteDatabase;
    }

    @Override // ht4.i0
    public Cursor a(String str, String[] strArr, int i16) {
        return this.f300255a.rawQuery(str, strArr);
    }

    @Override // ht4.i0
    public long b(long j16) {
        this.f300255a.beginTransaction();
        return j16;
    }

    @Override // ht4.i0
    public long c(String str, String str2, ContentValues contentValues) {
        return this.f300255a.insert(str, str2, contentValues);
    }

    @Override // ht4.i0
    public void close() {
        this.f300255a.close();
    }

    @Override // ht4.i0
    public long d(String str, String str2, ContentValues contentValues) {
        return this.f300255a.replace(str, str2, contentValues);
    }

    @Override // ht4.i0
    public int delete(String str, String str2, String[] strArr) {
        return this.f300255a.delete(str, str2, strArr);
    }

    @Override // ht4.i0
    public int e(String str, ContentValues contentValues, String str2, String[] strArr) {
        return this.f300255a.update(str, contentValues, str2, strArr);
    }

    @Override // ht4.i0
    public Cursor f(String str, String[] strArr) {
        return this.f300255a.rawQuery(str, strArr);
    }

    @Override // ht4.i0
    public long g(String str, String str2, ContentValues contentValues) {
        return this.f300255a.insertOrThrow(str, str2, contentValues);
    }

    @Override // ht4.i0
    public int h(long j16) {
        SQLiteDatabase sQLiteDatabase = this.f300255a;
        sQLiteDatabase.setTransactionSuccessful();
        sQLiteDatabase.endTransaction();
        return 0;
    }

    @Override // ht4.i0
    public boolean i(String str, String str2) {
        try {
            this.f300255a.execSQL(str2);
            return true;
        } catch (SQLException unused) {
            return false;
        }
    }

    @Override // ht4.i0
    public Cursor j(String str, String[] strArr) {
        return this.f300255a.rawQuery(str, strArr);
    }

    @Override // ht4.i0
    public Cursor k(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, int i16) {
        return this.f300255a.query(str, strArr, str2, strArr2, str3, str4, str5);
    }

    @Override // ht4.i0
    public Cursor l(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
        return this.f300255a.query(str, strArr, str2, strArr2, str3, str4, str5);
    }

    @Override // ht4.i0
    public boolean m() {
        return !this.f300255a.isOpen();
    }
}
