package u5;

import android.database.SQLException;

/* loaded from: classes11.dex */
public class m extends f5.a {
    @Override // f5.a
    public void a(i5.b bVar) throws SQLException {
        j5.c cVar = (j5.c) bVar;
        cVar.c("ALTER TABLE workspec ADD COLUMN `trigger_content_update_delay` INTEGER NOT NULL DEFAULT -1");
        cVar.c("ALTER TABLE workspec ADD COLUMN `trigger_max_content_delay` INTEGER NOT NULL DEFAULT -1");
    }
}
