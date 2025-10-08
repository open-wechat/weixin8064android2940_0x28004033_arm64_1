package u5;

import android.database.SQLException;

/* loaded from: classes11.dex */
public class q extends f5.a {
    @Override // f5.a
    public void a(i5.b bVar) throws SQLException {
        ((j5.c) bVar).c("ALTER TABLE workspec ADD COLUMN `out_of_quota_policy` INTEGER NOT NULL DEFAULT 0");
    }
}
