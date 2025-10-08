package com.tencent.mm.repairer.config.migration;

import com.tencent.mm.repairer.group.RepairerGroupMigration;
import kotlin.Metadata;
import ur4.h;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/migration/RepairerConfigEnablePureOfflineMigration;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class RepairerConfigEnablePureOfflineMigration extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_EnablePureOfflineMigration";
    }

    @Override // ur4.g
    public String c() {
        return "\u662f\u5426\u5f00\u542f\u7eaf\u79bb\u7ebf\u6001\u8fc1\u79fb";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupMigration.class;
    }

    @Override // ur4.d
    public String g() {
        return "Int";
    }

    @Override // ur4.d
    public Object h() {
        return 0;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_enable_pure_offline_migration";
    }
}
