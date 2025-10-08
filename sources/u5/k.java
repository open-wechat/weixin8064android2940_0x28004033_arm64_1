package u5;

import android.database.SQLException;

/* loaded from: classes11.dex */
public class k extends f5.a {
    @Override // f5.a
    public void a(i5.b bVar) throws SQLException {
        j5.c cVar = (j5.c) bVar;
        cVar.c("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        cVar.c("INSERT INTO SystemIdInfo(work_spec_id, system_id) SELECT work_spec_id, alarm_id AS system_id FROM alarmInfo");
        cVar.c("DROP TABLE IF EXISTS alarmInfo");
        cVar.c("INSERT OR IGNORE INTO worktag(tag, work_spec_id) SELECT worker_class_name AS tag, id AS work_spec_id FROM workspec");
    }
}
