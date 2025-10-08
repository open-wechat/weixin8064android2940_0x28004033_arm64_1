package u5;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

/* loaded from: classes11.dex */
public class s extends f5.a {

    /* renamed from: c, reason: collision with root package name */
    public final Context f369950c;

    public s(Context context) {
        super(9, 10);
        this.f369950c = context;
    }

    @Override // f5.a
    public void a(i5.b bVar) throws SQLException {
        j5.c cVar = (j5.c) bVar;
        cVar.c("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
        Context context = this.f369950c;
        SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.preferences", 0);
        boolean zContains = sharedPreferences.contains("reschedule_needed");
        SQLiteDatabase sQLiteDatabase = cVar.f276855d;
        if (zContains || sharedPreferences.contains("last_cancel_all_time_ms")) {
            long j16 = sharedPreferences.getLong("last_cancel_all_time_ms", 0L);
            long j17 = sharedPreferences.getBoolean("reschedule_needed", false) ? 1L : 0L;
            cVar.a();
            try {
                sQLiteDatabase.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"last_cancel_all_time_ms", Long.valueOf(j16)});
                sQLiteDatabase.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", Long.valueOf(j17)});
                sharedPreferences.edit().clear().apply();
                cVar.j();
            } finally {
            }
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("androidx.work.util.id", 0);
        if (sharedPreferences2.contains("next_job_scheduler_id") || sharedPreferences2.contains("next_job_scheduler_id")) {
            int i16 = sharedPreferences2.getInt("next_job_scheduler_id", 0);
            int i17 = sharedPreferences2.getInt("next_alarm_manager_id", 0);
            cVar.a();
            try {
                sQLiteDatabase.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_job_scheduler_id", Integer.valueOf(i16)});
                sQLiteDatabase.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_alarm_manager_id", Integer.valueOf(i17)});
                sharedPreferences2.edit().clear().apply();
                cVar.j();
            } finally {
            }
        }
    }
}
