package u5;

import android.content.Context;
import android.database.SQLException;

/* loaded from: classes11.dex */
public class r extends f5.a {

    /* renamed from: c, reason: collision with root package name */
    public final Context f369949c;

    public r(Context context, int i16, int i17) {
        super(i16, i17);
        this.f369949c = context;
    }

    @Override // f5.a
    public void a(i5.b bVar) throws SQLException {
        if (this.f225902b < 10) {
            this.f369949c.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
        } else {
            ((j5.c) bVar).f276855d.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", 1});
        }
    }
}
