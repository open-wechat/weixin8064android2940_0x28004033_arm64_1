package j5;

import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

/* loaded from: classes11.dex */
public class c implements i5.b {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f276854e = new String[0];

    /* renamed from: d, reason: collision with root package name */
    public final SQLiteDatabase f276855d;

    public c(SQLiteDatabase sQLiteDatabase) {
        this.f276855d = sQLiteDatabase;
    }

    public void a() {
        this.f276855d.beginTransaction();
    }

    public void b() {
        this.f276855d.endTransaction();
    }

    public void c(String str) throws SQLException {
        this.f276855d.execSQL(str);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f276855d.close();
    }

    public Cursor f(i5.h hVar) {
        return this.f276855d.rawQueryWithFactory(new a(this, hVar), hVar.a(), f276854e, null);
    }

    public Cursor i(String str) {
        return f(new i5.a(str));
    }

    public void j() {
        this.f276855d.setTransactionSuccessful();
    }
}
