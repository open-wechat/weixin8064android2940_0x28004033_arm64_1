package u5;

import android.database.SQLException;
import androidx.work.impl.WorkDatabase_Impl;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gl.d4;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes11.dex */
public class v extends e5.r {

    /* renamed from: b */
    public final /* synthetic */ WorkDatabase_Impl f369960b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(WorkDatabase_Impl workDatabase_Impl, int i16) {
        super(i16);
        this.f369960b = workDatabase_Impl;
    }

    @Override // e5.r
    public void a(i5.b bVar) throws SQLException {
        j5.c cVar = (j5.c) bVar;
        cVar.c("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        cVar.c("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
        cVar.c("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
        cVar.c("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `period_start_time` INTEGER NOT NULL, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `required_network_type` INTEGER, `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB, PRIMARY KEY(`id`))");
        cVar.c("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
        cVar.c("CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `WorkSpec` (`period_start_time`)");
        cVar.c("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        cVar.c("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
        cVar.c("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        cVar.c("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        cVar.c("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
        cVar.c("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        cVar.c("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
        cVar.c("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        cVar.c("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'c103703e120ae8cc73c9248622f3cd1e')");
    }

    @Override // e5.r
    public e5.s b(i5.b bVar) {
        HashMap map = new HashMap(2);
        map.put("work_spec_id", new g5.c("work_spec_id", "TEXT", true, 1, null, 1));
        map.put("prerequisite_id", new g5.c("prerequisite_id", "TEXT", true, 2, null, 1));
        HashSet hashSet = new HashSet(2);
        hashSet.add(new g5.d("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList(d4.COL_ID)));
        hashSet.add(new g5.d("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("prerequisite_id"), Arrays.asList(d4.COL_ID)));
        HashSet hashSet2 = new HashSet(2);
        hashSet2.add(new g5.f("index_Dependency_work_spec_id", false, Arrays.asList("work_spec_id")));
        hashSet2.add(new g5.f("index_Dependency_prerequisite_id", false, Arrays.asList("prerequisite_id")));
        g5.g gVar = new g5.g("Dependency", map, hashSet, hashSet2);
        g5.g gVarA = g5.g.a(bVar, "Dependency");
        if (!gVar.equals(gVarA)) {
            return new e5.s(false, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + gVar + "\n Found:\n" + gVarA);
        }
        HashMap map2 = new HashMap(25);
        map2.put(d4.COL_ID, new g5.c(d4.COL_ID, "TEXT", true, 1, null, 1));
        map2.put("state", new g5.c("state", "INTEGER", true, 0, null, 1));
        map2.put("worker_class_name", new g5.c("worker_class_name", "TEXT", true, 0, null, 1));
        map2.put("input_merger_class_name", new g5.c("input_merger_class_name", "TEXT", false, 0, null, 1));
        map2.put("input", new g5.c("input", "BLOB", true, 0, null, 1));
        map2.put("output", new g5.c("output", "BLOB", true, 0, null, 1));
        map2.put("initial_delay", new g5.c("initial_delay", "INTEGER", true, 0, null, 1));
        map2.put("interval_duration", new g5.c("interval_duration", "INTEGER", true, 0, null, 1));
        map2.put("flex_duration", new g5.c("flex_duration", "INTEGER", true, 0, null, 1));
        map2.put("run_attempt_count", new g5.c("run_attempt_count", "INTEGER", true, 0, null, 1));
        map2.put("backoff_policy", new g5.c("backoff_policy", "INTEGER", true, 0, null, 1));
        map2.put("backoff_delay_duration", new g5.c("backoff_delay_duration", "INTEGER", true, 0, null, 1));
        map2.put("period_start_time", new g5.c("period_start_time", "INTEGER", true, 0, null, 1));
        map2.put("minimum_retention_duration", new g5.c("minimum_retention_duration", "INTEGER", true, 0, null, 1));
        map2.put("schedule_requested_at", new g5.c("schedule_requested_at", "INTEGER", true, 0, null, 1));
        map2.put("run_in_foreground", new g5.c("run_in_foreground", "INTEGER", true, 0, null, 1));
        map2.put("out_of_quota_policy", new g5.c("out_of_quota_policy", "INTEGER", true, 0, null, 1));
        map2.put("required_network_type", new g5.c("required_network_type", "INTEGER", false, 0, null, 1));
        map2.put("requires_charging", new g5.c("requires_charging", "INTEGER", true, 0, null, 1));
        map2.put("requires_device_idle", new g5.c("requires_device_idle", "INTEGER", true, 0, null, 1));
        map2.put("requires_battery_not_low", new g5.c("requires_battery_not_low", "INTEGER", true, 0, null, 1));
        map2.put("requires_storage_not_low", new g5.c("requires_storage_not_low", "INTEGER", true, 0, null, 1));
        map2.put("trigger_content_update_delay", new g5.c("trigger_content_update_delay", "INTEGER", true, 0, null, 1));
        map2.put("trigger_max_content_delay", new g5.c("trigger_max_content_delay", "INTEGER", true, 0, null, 1));
        map2.put("content_uri_triggers", new g5.c("content_uri_triggers", "BLOB", false, 0, null, 1));
        HashSet hashSet3 = new HashSet(0);
        HashSet hashSet4 = new HashSet(2);
        hashSet4.add(new g5.f("index_WorkSpec_schedule_requested_at", false, Arrays.asList("schedule_requested_at")));
        hashSet4.add(new g5.f("index_WorkSpec_period_start_time", false, Arrays.asList("period_start_time")));
        g5.g gVar2 = new g5.g("WorkSpec", map2, hashSet3, hashSet4);
        g5.g gVarA2 = g5.g.a(bVar, "WorkSpec");
        if (!gVar2.equals(gVarA2)) {
            return new e5.s(false, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + gVar2 + "\n Found:\n" + gVarA2);
        }
        HashMap map3 = new HashMap(2);
        map3.put("tag", new g5.c("tag", "TEXT", true, 1, null, 1));
        map3.put("work_spec_id", new g5.c("work_spec_id", "TEXT", true, 2, null, 1));
        HashSet hashSet5 = new HashSet(1);
        hashSet5.add(new g5.d("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList(d4.COL_ID)));
        HashSet hashSet6 = new HashSet(1);
        hashSet6.add(new g5.f("index_WorkTag_work_spec_id", false, Arrays.asList("work_spec_id")));
        g5.g gVar3 = new g5.g("WorkTag", map3, hashSet5, hashSet6);
        g5.g gVarA3 = g5.g.a(bVar, "WorkTag");
        if (!gVar3.equals(gVarA3)) {
            return new e5.s(false, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + gVar3 + "\n Found:\n" + gVarA3);
        }
        HashMap map4 = new HashMap(2);
        map4.put("work_spec_id", new g5.c("work_spec_id", "TEXT", true, 1, null, 1));
        map4.put("system_id", new g5.c("system_id", "INTEGER", true, 0, null, 1));
        HashSet hashSet7 = new HashSet(1);
        hashSet7.add(new g5.d("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList(d4.COL_ID)));
        g5.g gVar4 = new g5.g("SystemIdInfo", map4, hashSet7, new HashSet(0));
        g5.g gVarA4 = g5.g.a(bVar, "SystemIdInfo");
        if (!gVar4.equals(gVarA4)) {
            return new e5.s(false, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + gVar4 + "\n Found:\n" + gVarA4);
        }
        HashMap map5 = new HashMap(2);
        map5.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, new g5.c(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "TEXT", true, 1, null, 1));
        map5.put("work_spec_id", new g5.c("work_spec_id", "TEXT", true, 2, null, 1));
        HashSet hashSet8 = new HashSet(1);
        hashSet8.add(new g5.d("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList(d4.COL_ID)));
        HashSet hashSet9 = new HashSet(1);
        hashSet9.add(new g5.f("index_WorkName_work_spec_id", false, Arrays.asList("work_spec_id")));
        g5.g gVar5 = new g5.g("WorkName", map5, hashSet8, hashSet9);
        g5.g gVarA5 = g5.g.a(bVar, "WorkName");
        if (!gVar5.equals(gVarA5)) {
            return new e5.s(false, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + gVar5 + "\n Found:\n" + gVarA5);
        }
        HashMap map6 = new HashMap(2);
        map6.put("work_spec_id", new g5.c("work_spec_id", "TEXT", true, 1, null, 1));
        map6.put("progress", new g5.c("progress", "BLOB", true, 0, null, 1));
        HashSet hashSet10 = new HashSet(1);
        hashSet10.add(new g5.d("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList(d4.COL_ID)));
        g5.g gVar6 = new g5.g("WorkProgress", map6, hashSet10, new HashSet(0));
        g5.g gVarA6 = g5.g.a(bVar, "WorkProgress");
        if (!gVar6.equals(gVarA6)) {
            return new e5.s(false, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + gVar6 + "\n Found:\n" + gVarA6);
        }
        HashMap map7 = new HashMap(2);
        map7.put("key", new g5.c("key", "TEXT", true, 1, null, 1));
        map7.put("long_value", new g5.c("long_value", "INTEGER", false, 0, null, 1));
        g5.g gVar7 = new g5.g("Preference", map7, new HashSet(0), new HashSet(0));
        g5.g gVarA7 = g5.g.a(bVar, "Preference");
        if (gVar7.equals(gVarA7)) {
            return new e5.s(true, null);
        }
        return new e5.s(false, "Preference(androidx.work.impl.model.Preference).\n Expected:\n" + gVar7 + "\n Found:\n" + gVarA7);
    }
}
