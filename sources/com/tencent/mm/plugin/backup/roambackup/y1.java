package com.tencent.mm.plugin.backup.roambackup;

import com.tencent.mm.autogen.mmdata.rpt.RoamBackupRecoverReport28098Struct;
import com.tencent.mm.plugin.backup.roambackup.storage.entity.BackupRangeInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedHashMap;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class y1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x1 f87547d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.wechat.aff.affroam.g f87548e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ jh1.j0 f87549f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ih1.d f87550g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ BackupRangeInfo f87551h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.l f87552i;

    public y1(x1 x1Var, com.tencent.wechat.aff.affroam.g gVar, jh1.j0 j0Var, ih1.d dVar, BackupRangeInfo backupRangeInfo, di5.l lVar) {
        this.f87547d = x1Var;
        this.f87548e = gVar;
        this.f87549f = j0Var;
        this.f87550g = dVar;
        this.f87551h = backupRangeInfo;
        this.f87552i = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String message;
        long j16;
        long j17;
        long j18;
        StringBuilder sb6 = new StringBuilder("start report for pageAction=");
        x1 x1Var = this.f87547d;
        sb6.append(x1Var);
        m2.j("MicroMsg.RoamReport28098", sb6.toString(), null);
        RoamBackupRecoverReport28098Struct roamBackupRecoverReport28098Struct = new RoamBackupRecoverReport28098Struct();
        roamBackupRecoverReport28098Struct.f57142d = x1Var.f87536d;
        roamBackupRecoverReport28098Struct.f57143e = x1Var.f87537e;
        com.tencent.wechat.aff.affroam.g gVar = this.f87548e;
        ih1.d dVarA = this.f87550g;
        if (dVarA == null) {
            if (gVar != null) {
                ih1.c cVar = ih1.d.f270020i;
                com.tencent.wechat.aff.affroam.u uVar = gVar.f202443g;
                kotlin.jvm.internal.o.f(uVar, "getTargetDevice(...)");
                dVarA = cVar.a(uVar);
            } else {
                dVarA = null;
            }
        }
        if (dVarA != null) {
            str = dVarA.f270021a;
            roamBackupRecoverReport28098Struct.f57145g = roamBackupRecoverReport28098Struct.b("ToDeviceID", str, true);
            int iOrdinal = dVarA.f270022b.ordinal();
            if (iOrdinal == 0) {
                j18 = 2;
            } else if (iOrdinal == 1) {
                j18 = 3;
            } else if (iOrdinal == 2) {
                j18 = 5;
            } else if (iOrdinal == 3) {
                j18 = 1;
            } else {
                if (iOrdinal != 4) {
                    throw new oh5.j();
                }
                j18 = 0;
            }
            roamBackupRecoverReport28098Struct.f57144f = j18;
        } else {
            str = null;
        }
        if (str != null) {
            q0 q0Var = q0.f87256a;
            n nVar = (n) q0.f87260e.get(str);
            if (nVar == null) {
                nVar = n.f87233d;
            }
            int iOrdinal2 = nVar.ordinal();
            if (iOrdinal2 == 0) {
                j17 = 0;
            } else if (iOrdinal2 == 1) {
                j17 = 1;
            } else if (iOrdinal2 == 2) {
                j17 = 2;
            } else {
                if (iOrdinal2 != 3) {
                    throw new oh5.j();
                }
                j17 = 3;
            }
            roamBackupRecoverReport28098Struct.A = j17;
        }
        BackupRangeInfo backupRangeInfoA = this.f87551h;
        if (gVar != null) {
            roamBackupRecoverReport28098Struct.f57155q = gVar.f202440d;
            roamBackupRecoverReport28098Struct.f57147i = (gVar.f202446m & 1) != 0 ? 1L : 0L;
            roamBackupRecoverReport28098Struct.f57162x = gVar.f202448o.f202451d;
            if (backupRangeInfoA == null) {
                ih1.a aVar = BackupRangeInfo.CREATOR;
                com.tencent.wechat.aff.affroam.i iVar = gVar.f202445i;
                kotlin.jvm.internal.o.f(iVar, "getBackupRange(...)");
                backupRangeInfoA = aVar.a(iVar);
            }
        }
        if (backupRangeInfoA != null) {
            roamBackupRecoverReport28098Struct.f57156r = backupRangeInfoA.f87303d == ih1.b.f270015d ? 1 : 0;
            List list = backupRangeInfoA.f87304e;
            roamBackupRecoverReport28098Struct.f57157s = list.size();
            List list2 = backupRangeInfoA.f87305f;
            roamBackupRecoverReport28098Struct.f57158t = list2.size();
            ih1.b bVar = backupRangeInfoA.f87303d;
            roamBackupRecoverReport28098Struct.f57159u = bVar == ih1.b.f270017f ? 1 : 0;
            long j19 = backupRangeInfoA.f87306g;
            roamBackupRecoverReport28098Struct.f57160v = j19 > 0 ? 1 : 0;
            roamBackupRecoverReport28098Struct.C = j19;
            roamBackupRecoverReport28098Struct.D = backupRangeInfoA.f87307h;
            int iOrdinal3 = bVar.ordinal();
            if (iOrdinal3 == 0) {
                j16 = 0;
            } else if (iOrdinal3 == 1) {
                j16 = ((list2.isEmpty() ^ true) && (list.isEmpty() ^ true)) ? 3L : list2.isEmpty() ^ true ? 2L : 1L;
            } else {
                if (iOrdinal3 != 2) {
                    throw new oh5.j();
                }
                j16 = 4;
            }
            roamBackupRecoverReport28098Struct.B = j16;
        }
        roamBackupRecoverReport28098Struct.f57161w = q0.f87256a.h(false).size();
        com.tencent.wechat.aff.affroam.k0 k0VarG = gVar != null ? u.f87310a.d().g(gVar.f202440d) : null;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        jh1.j0 j0VarD = this.f87549f;
        if (j0VarD == null) {
            j0VarD = gVar != null ? jh1.i1.f279987a.d(gVar.f202440d) : null;
        }
        if (j0VarD != null && (j0VarD instanceof jh1.f0)) {
            if (x1Var == x1.f87525v1) {
                linkedHashMap.put("errno", Long.valueOf(((jh1.i0) ((jh1.f0) j0VarD).d().f319908e).f279986d));
            }
            jh1.f0 f0Var = (jh1.f0) j0VarD;
            com.tencent.wechat.aff.affroam.e2 e2Var = f0Var.f279946e;
            if (e2Var != null) {
                com.tencent.wechat.aff.affroam.p0 p0VarA = e2Var.a();
                com.tencent.wechat.aff.affroam.s0 s0VarC = e2Var.c();
                roamBackupRecoverReport28098Struct.f57146h = roamBackupRecoverReport28098Struct.b("BackupSessionID", p0VarA.f202534d, true);
                roamBackupRecoverReport28098Struct.f57163y = s0VarC.f202586h;
                roamBackupRecoverReport28098Struct.f57164z = f0Var.f279956o;
                if (k0VarG != null) {
                    roamBackupRecoverReport28098Struct.f57151m = k0VarG.f202477m;
                    roamBackupRecoverReport28098Struct.f57153o = k0VarG.f202478n;
                    roamBackupRecoverReport28098Struct.f57148j = k0VarG.f202475h;
                    roamBackupRecoverReport28098Struct.f57149k = k0VarG.f202474g;
                    roamBackupRecoverReport28098Struct.f57152n = k0VarG.f202479o;
                    roamBackupRecoverReport28098Struct.f57150l = k0VarG.f202476i;
                    linkedHashMap.put("beginDuration", Long.valueOf(k0VarG.f202481q));
                    linkedHashMap.put("endDuration", Long.valueOf(k0VarG.f202482r));
                    linkedHashMap.put("fullDiffConvCount", Long.valueOf(k0VarG.f202484t));
                    linkedHashMap.put("limitedFullDiffConvCount", Long.valueOf(k0VarG.f202485u));
                    linkedHashMap.put("importingDuration", Long.valueOf(k0VarG.f202483s));
                    linkedHashMap.put("prevBackupTime", Long.valueOf(gVar.f202448o.f202452e));
                    linkedHashMap.put("uploadMsgSize", Long.valueOf(k0VarG.f202486v));
                    linkedHashMap.put("uploadMediaSize", Long.valueOf(k0VarG.f202487w));
                    linkedHashMap.put("uploadIndexSize", Long.valueOf(k0VarG.f202488x));
                }
            }
            roamBackupRecoverReport28098Struct.f57154p = f0Var.f279943b.f202573d;
        }
        try {
            String string = new JSONObject(linkedHashMap).toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            message = wk5.i0.r(string, ",", ";", false);
        } catch (Exception e16) {
            m2.n("MicroMsg.RoamReport28098", e16, "json error", new Object[0]);
            message = e16.getMessage();
        }
        roamBackupRecoverReport28098Struct.p(message);
        m2.j("MicroMsg.RoamReport28098", "extraInfo = " + roamBackupRecoverReport28098Struct.E, null);
        roamBackupRecoverReport28098Struct.G = !((o1) ((tt.x) bv4.n0.c(tt.x.class))).ya() ? 1 : 0;
        di5.l lVar = this.f87552i;
        if (lVar != null) {
            lVar.invoke(roamBackupRecoverReport28098Struct);
        }
        roamBackupRecoverReport28098Struct.k();
    }
}
