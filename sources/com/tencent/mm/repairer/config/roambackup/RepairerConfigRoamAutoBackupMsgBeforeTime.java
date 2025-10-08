package com.tencent.mm.repairer.config.roambackup;

import com.tencent.mm.repairer.group.RepairerGroupRoamBackup;
import kotlin.Metadata;
import ur4.e;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/roambackup/RepairerConfigRoamAutoBackupMsgBeforeTime;", "Lur4/e;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class RepairerConfigRoamAutoBackupMsgBeforeTime extends e {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_RoamAutoBackupMsgBeforeTime";
    }

    @Override // ur4.g
    public String c() {
        return "\u4fdd\u7559\u6700\u8fd1\u6d88\u606f\u4e0d\u5907\u4efd(\u79d2)(\u81ea\u52a8)";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupRoamBackup.class;
    }

    @Override // ur4.e, ur4.d
    public String g() {
        return "Long";
    }

    @Override // ur4.d
    public Object h() {
        return 120L;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_roam_autobackup_msg_before_time";
    }
}
