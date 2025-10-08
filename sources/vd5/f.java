package vd5;

import android.content.ContentValues;
import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.Collection;
import java.util.Iterator;
import rd5.o;

/* loaded from: classes11.dex */
public class f extends SQLiteOpenHelper implements h {

    /* renamed from: d, reason: collision with root package name */
    public final SQLiteDatabase f381177d;

    public f(Context context) {
        super(context, "Scheduler.db", (SQLiteDatabase.CursorFactory) null, 1);
        try {
            this.f381177d = getWritableDatabase();
        } catch (Exception e16) {
            o.f344523c.e("ExperienceStorage", "%s", e16.toString());
        }
    }

    public static ContentValues a(c cVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("taskName", cVar.f381167a);
        contentValues.put("threadTime", Long.valueOf(cVar.f381168b));
        contentValues.put("time", Long.valueOf(cVar.f381169c));
        contentValues.put(AppMeasurement.Param.TIMESTAMP, Long.valueOf(cVar.f381171e));
        contentValues.put(TPReportKeys.Common.COMMON_MEDIA_RATE, Float.valueOf(cVar.f381172f));
        contentValues.put("scheduler", cVar.f381170d);
        return contentValues;
    }

    public void b(Collection collection) {
        SQLiteDatabase sQLiteDatabase = this.f381177d;
        if (sQLiteDatabase != null) {
            try {
                if (collection.size() <= 0) {
                    return;
                }
                try {
                    sQLiteDatabase.beginTransaction();
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        b bVar = (b) it.next();
                        c cVar = new c(bVar.f381157a, bVar.f381160d, bVar.f381161e, "");
                        cVar.f381171e = System.currentTimeMillis();
                        sQLiteDatabase.insert("DisposedTask", null, a(cVar));
                    }
                } catch (Exception e16) {
                    o.f344523c.e("ExperienceStorage", "%s", e16.toString());
                }
            } finally {
                sQLiteDatabase.setTransactionSuccessful();
                sQLiteDatabase.endTransaction();
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
        if (sQLiteDatabase == null) {
            return;
        }
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS DisposedTask(_ID INTEGER PRIMARY KEY AUTOINCREMENT  NOT NULL, taskName TEXT NOT NULL, threadTime LONG NOT NULL, time LONG NOT NULL, rate REAL NOT NULL, timestamp LONG NOT NULL, scheduler TEXT NOT NULL )");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS timestampIndex ON DisposedTask(timestamp)");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS taskNameIndex ON DisposedTask(taskName)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i16, int i17) {
    }
}
