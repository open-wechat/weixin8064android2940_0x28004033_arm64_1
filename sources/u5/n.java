package u5;

import android.database.SQLException;

/* loaded from: classes11.dex */
public class n extends f5.a {
    @Override // f5.a
    public void a(i5.b bVar) throws SQLException {
        ((j5.c) bVar).c("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
    }
}
