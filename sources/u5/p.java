package u5;

import android.database.SQLException;

/* loaded from: classes11.dex */
public class p extends f5.a {
    @Override // f5.a
    public void a(i5.b bVar) throws SQLException {
        ((j5.c) bVar).c("ALTER TABLE workspec ADD COLUMN `run_in_foreground` INTEGER NOT NULL DEFAULT 0");
    }
}
