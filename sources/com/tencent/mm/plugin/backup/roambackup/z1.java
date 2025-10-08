package com.tencent.mm.plugin.backup.roambackup;

import com.tencent.mm.autogen.mmdata.rpt.RoamBackupRecoverReport28098Struct;
import com.tencent.mm.plugin.backup.roambackup.storage.entity.BackupRangeInfo;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class z1 {

    /* renamed from: a */
    public static final z1 f87555a = new z1();

    public static void a(z1 z1Var, x1 pageAction, com.tencent.wechat.aff.affroam.g gVar, jh1.j0 j0Var, ih1.d dVar, BackupRangeInfo backupRangeInfo, di5.l lVar, int i16, Object obj) {
        com.tencent.wechat.aff.affroam.g gVar2 = (i16 & 2) != 0 ? null : gVar;
        jh1.j0 j0Var2 = (i16 & 4) != 0 ? null : j0Var;
        ih1.d dVar2 = (i16 & 8) != 0 ? null : dVar;
        BackupRangeInfo backupRangeInfo2 = (i16 & 16) != 0 ? null : backupRangeInfo;
        di5.l lVar2 = (i16 & 32) == 0 ? lVar : null;
        z1Var.getClass();
        kotlin.jvm.internal.o.g(pageAction, "pageAction");
        ((rd5.t0) rd5.t0.f344539d).p(new y1(pageAction, gVar2, j0Var2, dVar2, backupRangeInfo2, lVar2));
    }

    public static void b(z1 z1Var, long j16, long j17, di5.l lVar, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            lVar = null;
        }
        z1Var.getClass();
        m2.j("MicroMsg.RoamReport28098", "start simple report for pageId=" + j16 + ", actionId=" + j17, null);
        RoamBackupRecoverReport28098Struct roamBackupRecoverReport28098Struct = new RoamBackupRecoverReport28098Struct();
        roamBackupRecoverReport28098Struct.f57142d = j16;
        roamBackupRecoverReport28098Struct.f57143e = j17;
        if (lVar != null) {
            lVar.invoke(roamBackupRecoverReport28098Struct);
        }
        roamBackupRecoverReport28098Struct.k();
    }
}
