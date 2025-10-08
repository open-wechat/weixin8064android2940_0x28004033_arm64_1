package o7;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import l7.u;

/* loaded from: classes11.dex */
public class a extends SQLiteOpenHelper implements b {

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f316995d = {"_id", "url", "length", "mime"};

    public a(Context context) {
        super(context, "AndroidVideoCache.db", (SQLiteDatabase.CursorFactory) null, 1);
        context.getClass();
    }

    public u a(String str) throws Throwable {
        Throwable th6;
        Cursor cursorQuery;
        str.getClass();
        u uVar = null;
        try {
            cursorQuery = getReadableDatabase().query("SourceInfo", f316995d, "url=?", new String[]{str}, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        uVar = new u(cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("url")), cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("length")), cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("mime")));
                    }
                } catch (Throwable th7) {
                    th6 = th7;
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    throw th6;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return uVar;
        } catch (Throwable th8) {
            th6 = th8;
            cursorQuery = null;
        }
    }

    public void b(String str, u uVar) {
        Object[] objArr = {str, uVar};
        for (int i16 = 0; i16 < 2; i16++) {
            objArr[i16].getClass();
        }
        boolean z16 = a(str) != null;
        ContentValues contentValues = new ContentValues();
        contentValues.put("url", uVar.f296322a);
        contentValues.put("length", Long.valueOf(uVar.f296323b));
        contentValues.put("mime", uVar.f296324c);
        if (z16) {
            getWritableDatabase().update("SourceInfo", contentValues, "url=?", new String[]{str});
        } else {
            getWritableDatabase().insert("SourceInfo", null, contentValues);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.getClass();
        sQLiteDatabase.execSQL("CREATE TABLE SourceInfo (_id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,url TEXT NOT NULL,mime TEXT,length INTEGER);");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i16, int i17) {
        throw new IllegalStateException("Should not be called. There is no any migration");
    }
}
