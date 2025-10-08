package com.tencent.mm.repairer.config.roambackup;

import com.tencent.mm.repairer.group.RepairerGroupRoamBackup;
import kotlin.Metadata;
import ur4.h;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/roambackup/RepairerConfigEnableRoamBackup;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class RepairerConfigEnableRoamBackup extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_EnableRoamBackup";
    }

    @Override // ur4.g
    public String c() {
        return "\u662f\u5426\u5f00\u542fRoam\u5907\u4efd";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupRoamBackup.class;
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
        return "clicfg_unify_enable_new_roam_backup";
    }
}
