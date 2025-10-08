package com.tencent.mm.repairer.config.backup;

import com.tencent.mm.repairer.group.RepairerGroupBackup;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/backup/RepairerConfigBackupConvCalcuDelay;", "Lur4/c;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class RepairerConfigBackupConvCalcuDelay extends c {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_Backup_ConvCalcuDelay";
    }

    @Override // ur4.g
    public String c() {
        return "\u4f1a\u8bdd\u8ba1\u7b97\u5ef6\u8fdf";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupBackup.class;
    }

    @Override // ur4.d
    public Object h() {
        return 0;
    }

    @Override // ur4.c
    public List m() {
        return c0.i("0", "5s", "10s");
    }

    @Override // ur4.c
    public List n() {
        return c0.i("0", "5000", "10000");
    }
}
