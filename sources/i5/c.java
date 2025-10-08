package i5;

import android.database.sqlite.SQLiteDatabase;
import com.tencent.wcdb.database.SQLiteDatabaseConfiguration;
import java.io.File;

/* loaded from: classes11.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public final int f266964a;

    public c(int i16) {
        this.f266964a = i16;
    }

    public final void a(String str) {
        if (str.equalsIgnoreCase(SQLiteDatabaseConfiguration.MEMORY_DB_PATH) || str.trim().length() == 0) {
            return;
        }
        try {
            SQLiteDatabase.deleteDatabase(new File(str));
        } catch (Exception unused) {
        }
    }

    public abstract void b(b bVar, int i16, int i17);
}
