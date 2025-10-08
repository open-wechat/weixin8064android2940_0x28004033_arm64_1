package ah1;

import com.tencent.mm.plugin.backup.roambackup.storage.entity.BackupRangeInfo;
import com.tencent.mm.repairer.config.roambackup.RepairerConfigRoamAutoBackupMsgBeforeTime;
import com.tencent.mm.repairer.config.roambackup.RepairerConfigRoamBackupMsgBeforeTime;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.wcdb.core.Database;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.kc;

/* loaded from: classes7.dex */
public final class g1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.wechat.aff.affroam.g f3364d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t1 f3365e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f3366f;

    public g1(com.tencent.wechat.aff.affroam.g gVar, t1 t1Var, long j16) {
        this.f3364d = gVar;
        this.f3365e = t1Var;
        this.f3366f = j16;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        long j16;
        com.tencent.wechat.aff.affroam.g gVar;
        ArrayList arrayList;
        BackupRangeInfo backupRangeInfo;
        Iterator it;
        long jMin;
        BackupRangeInfo backupRangeInfo2;
        long jA;
        hh1.g gVar2;
        rg1.m mVar = new rg1.m();
        com.tencent.wechat.aff.affroam.g gVar3 = this.f3364d;
        kotlin.jvm.internal.o.d(gVar3);
        oh5.l lVar = null;
        if ((gVar3.f202446m & 1) != 0) {
            j16 = v55.c1.f378898a.j(new RepairerConfigRoamAutoBackupMsgBeforeTime());
            m2.j("RoamBackupExpt", "Exp value of clicfg_roam_autobackup_msg_before_time is " + j16, null);
        } else {
            j16 = v55.c1.f378898a.j(new RepairerConfigRoamBackupMsgBeforeTime());
            m2.j("RoamBackupExpt", "Exp value of clicfg_roam_backup_msg_before_time is " + j16, null);
        }
        ArrayList arrayList2 = new ArrayList();
        ih1.a aVar = BackupRangeInfo.CREATOR;
        com.tencent.wechat.aff.affroam.i iVar = gVar3.f202445i;
        kotlin.jvm.internal.o.f(iVar, "getBackupRange(...)");
        BackupRangeInfo backupRangeInfoA = aVar.a(iVar);
        long jC = kc.c();
        long j17 = backupRangeInfoA.f87307h;
        long jMin2 = jC - (j16 * 1000);
        if (j17 > 0) {
            jMin2 = Math.min(jMin2, j17);
        }
        hh1.g gVar4 = new hh1.g();
        gVar4.c(backupRangeInfoA.f87306g, jMin2);
        String str = "MicroMsg.RoamBackup.RoamProviderImpl";
        m2.j("MicroMsg.RoamBackup.RoamProviderImpl", "prepare media info completed, endTime=" + jMin2 + ", timeInfo=" + mVar, null);
        LinkedList linkedList = com.tencent.mm.plugin.backup.roambackup.u.f87310a.d().e(gVar3.f202440d).f202507e;
        kotlin.jvm.internal.o.f(linkedList, "getConvItem(...)");
        HashMap map = new HashMap();
        Iterator it5 = linkedList.iterator();
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            com.tencent.wechat.aff.affroam.f0 f0Var = (com.tencent.wechat.aff.affroam.f0) it5.next();
            String str2 = f0Var.f202437d;
            if (str2 == null || str2.length() == 0) {
                gVar2 = gVar4;
            } else {
                gVar2 = gVar4;
                lVar = new oh5.l(f0Var.f202437d, Long.valueOf(f0Var.f202438e));
            }
            if (lVar != null) {
                map.put(lVar.f319907d, lVar.f319908e);
            }
            gVar4 = gVar2;
            lVar = null;
        }
        hh1.g gVar5 = gVar4;
        Collection collectionA = backupRangeInfoA.a();
        m2.j("MicroMsg.RoamBackup.RoamProviderImpl", "get all records(" + map.size() + ") and conversations(" + collectionA.size() + ") complete, timeInfo=" + mVar, null);
        Iterator it6 = collectionA.iterator();
        while (it6.hasNext()) {
            String talker = (String) it6.next();
            Long l16 = (Long) map.get(talker);
            if (l16 != null) {
                long jLongValue = l16.longValue();
                long j18 = jLongValue - 1296000000;
                if (j18 <= jMin2) {
                    jA = jLongValue - gVar5.a(talker, j18, jLongValue);
                    backupRangeInfo2 = backupRangeInfoA;
                } else {
                    backupRangeInfo2 = backupRangeInfoA;
                    jA = 0;
                }
                long j19 = gVar3.f202440d;
                kotlin.jvm.internal.o.g(talker, "talker");
                gVar = gVar3;
                arrayList = arrayList2;
                long jP = r4.E("RoamMediaTime", rg0.j1.b().h(), 1).p(j19 + '_' + talker, Database.DictDefaultMatchValue);
                backupRangeInfo = backupRangeInfo2;
                it = it6;
                jMin = (jP < backupRangeInfo.f87306g || jP > jLongValue) ? jA : Math.min(jA, jLongValue - jP);
            } else {
                gVar = gVar3;
                arrayList = arrayList2;
                backupRangeInfo = backupRangeInfoA;
                it = it6;
                jMin = 0;
            }
            long jLongValue2 = ((Number) gVar5.b(talker, backupRangeInfo.f87306g, jMin2).f319915d).longValue();
            if (jLongValue2 <= 0) {
                jLongValue2 = 1024;
            }
            com.tencent.wechat.aff.affroam.s sVar = new com.tencent.wechat.aff.affroam.s();
            sVar.f202574d = talker;
            String str3 = str;
            HashMap map2 = map;
            sVar.f202575e = backupRangeInfo.f87306g;
            sVar.f202576f = jMin2;
            sVar.f202577g = jLongValue2;
            sVar.f202578h = jMin > 0;
            sVar.f202579i = jMin;
            hh1.q qVar = hh1.q.f261632a;
            sVar.f202580m = ((r4) ((oh5.n) hh1.q.f261634c).getValue()).o(talker);
            arrayList.add(sVar);
            backupRangeInfoA = backupRangeInfo;
            arrayList2 = arrayList;
            str = str3;
            map = map2;
            it6 = it;
            gVar3 = gVar;
        }
        ArrayList arrayList3 = arrayList2;
        m2.j(str, "rangeList size = " + arrayList3.size() + ", timeInfo=" + mVar, null);
        com.tencent.wechat.aff.affroam.i0 i0Var = this.f3365e.f3487a;
        if (i0Var != null) {
            i0Var.f(this.f3366f, arrayList3);
        }
    }
}
