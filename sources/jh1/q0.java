package jh1;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.wechat.aff.affroam.l1;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes7.dex */
public final /* synthetic */ class q0 extends kotlin.jvm.internal.m implements di5.a {
    public q0(Object obj) {
        super(0, obj, v0.class, "buildRoamTaskInfo", "buildRoamTaskInfo()I", 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // di5.a
    public Object invoke() {
        int i16;
        v0 v0Var = (v0) this.receiver;
        int i17 = v0.f280021y;
        Object obj = v0Var.f279959r;
        HashMap map = obj instanceof HashMap ? (HashMap) obj : null;
        if (map == null) {
            i16 = 256;
        } else {
            Collection collectionValues = map.values();
            kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
            Iterator it = collectionValues.iterator();
            long j16 = 0;
            while (it.hasNext()) {
                j16 += ((zg1.a) it.next()).f444637d;
            }
            StringBuilder sb6 = new StringBuilder("buildRoamTaskInfo, sumSize = ");
            sb6.append(j16);
            sb6.append(", taskType = ");
            com.tencent.wechat.aff.affroam.r0 r0Var = v0Var.f279943b;
            sb6.append(r0Var);
            m2.j("MicroMsg.RoamBackupTask", sb6.toString(), null);
            com.tencent.wechat.aff.affroam.o oVar = new com.tencent.wechat.aff.affroam.o();
            oVar.f202517e = r0Var == com.tencent.wechat.aff.affroam.r0.AFFROAM_TASK_TYPE_AUTO_BACKUP;
            oVar.f202518f = j16;
            boolean z16 = r4.G().getBoolean("modifyTimeOrderMode", false);
            m2.j("MicroMsg.RoamBackupTask", "modifyTimeOrder = " + z16, null);
            Set setEntrySet = map.entrySet();
            kotlin.jvm.internal.o.f(setEntrySet, "<get-entries>(...)");
            Set<Map.Entry> set = setEntrySet;
            if (!z16) {
                List listS0 = ph5.n0.S0(setEntrySet);
                Collections.shuffle(listS0);
                set = listS0;
            }
            for (Map.Entry entry : set) {
                kotlin.jvm.internal.o.d(entry);
                String str = (String) entry.getKey();
                zg1.a aVar = (zg1.a) entry.getValue();
                hh1.q qVar = hh1.q.f261632a;
                kotlin.jvm.internal.o.d(str);
                long jO = ((r4) ((oh5.n) hh1.q.f261634c).getValue()).o(str);
                m2.j("MicroMsg.RoamBackupTask", "recoverTime=" + jO + ", convInfo=" + aVar, null);
                com.tencent.wechat.aff.affroam.s sVar = new com.tencent.wechat.aff.affroam.s();
                sVar.f202574d = str;
                sVar.f202575e = aVar.f444635b;
                sVar.f202576f = aVar.f444636c;
                sVar.f202577g = aVar.f444637d;
                long j17 = aVar.f444638e;
                sVar.f202578h = j17 > 0;
                sVar.f202579i = j17;
                sVar.f202580m = jO;
                oVar.f202516d.add(sVar);
            }
            com.tencent.mm.plugin.backup.roambackup.u uVar = com.tencent.mm.plugin.backup.roambackup.u.f87310a;
            long j18 = v0Var.f279950i;
            l1 l1VarB = uVar.b(j18);
            if (l1VarB == null) {
                i16 = CdnLogic.kAppTypeFestivalImage;
            } else {
                com.tencent.wechat.aff.affroam.p0 p0VarF = l1VarB.f(oVar);
                m2.j("MicroMsg.RoamBackupTask", "[+] New backup task, packageId = " + j18 + ", taskInfo = " + p0VarF.f202534d, null);
                v0Var.f279959r = p0VarF;
                v0Var.f279958q = new l0(v0Var);
                i16 = 0;
            }
        }
        return Integer.valueOf(i16);
    }
}
