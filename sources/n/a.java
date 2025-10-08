package n;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import java.util.Collections;

/* loaded from: classes11.dex */
public class a extends SQLiteOpenHelper {

    /* renamed from: e, reason: collision with root package name */
    public static final Object f307870e = new Object();

    /* renamed from: d, reason: collision with root package name */
    public SQLiteDatabase f307871d;

    public a(Context context) {
        super(context, "LookupResult.db", (SQLiteDatabase.CursorFactory) null, 1);
    }

    public final SQLiteDatabase a() {
        if (this.f307871d == null) {
            try {
                this.f307871d = getWritableDatabase();
            } catch (Exception e16) {
                g.b.c("get db error " + e16, new Object[0]);
            }
        }
        return this.f307871d;
    }

    public void b(String[] strArr) {
        if (strArr.length > 0) {
            synchronized (f307870e) {
                SQLiteDatabase sQLiteDatabaseA = null;
                try {
                    try {
                        sQLiteDatabaseA = a();
                        sQLiteDatabaseA.beginTransaction();
                        StringBuilder sb6 = new StringBuilder("host IN (");
                        sb6.append(TextUtils.join(",", Collections.nCopies(strArr.length, "?")));
                        sb6.append(")");
                        sQLiteDatabaseA.delete("lookupDB", sb6.toString(), strArr);
                        sQLiteDatabaseA.setTransactionSuccessful();
                        try {
                            sQLiteDatabaseA.endTransaction();
                        } catch (Exception e16) {
                            g.b.c("db end transaction error " + e16, new Object[0]);
                        }
                    } catch (Exception e17) {
                        g.b.c("delete by hostname fail" + e17, new Object[0]);
                        if (sQLiteDatabaseA != null) {
                            try {
                                sQLiteDatabaseA.endTransaction();
                            } catch (Exception e18) {
                                g.b.c("db end transaction error " + e18, new Object[0]);
                            }
                        }
                    }
                } catch (Throwable th6) {
                    if (sQLiteDatabaseA == null) {
                        throw th6;
                    }
                    try {
                        sQLiteDatabaseA.endTransaction();
                    } catch (Exception e19) {
                        g.b.c("db end transaction error " + e19, new Object[0]);
                    }
                    throw th6;
                }
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
        try {
            sQLiteDatabase.execSQL("CREATE TABLE lookupDB (host TEXT PRIMARY KEY,result TEXT)");
        } catch (Exception e16) {
            g.b.c("create db fail " + e16, new Object[0]);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i16, int i17) throws SQLException {
        if (i16 != i17) {
            try {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS lookupDB");
                onCreate(sQLiteDatabase);
            } catch (Exception e16) {
                g.b.c("upgrade db fail " + e16, new Object[0]);
            }
        }
    }
}
