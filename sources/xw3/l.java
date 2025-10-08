package xw3;

import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.d2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import gl.na;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import lt4.d0;
import ph5.n0;

/* loaded from: classes4.dex */
public final class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final l f427994d = new l();

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig$startKaraPredict$1");
        Object[] objArr = null;
        m2.j("MicroMsg.SnsKaraOptionConfig", "startKaraPredict >> " + m.a() + ", " + m.b(), null);
        if (m.a() == 0 || m.a() == 0) {
            SnsMethodCalculate.markStartTimeMs("getSnsInfoLimit", "com.tencent.mm.plugin.sns.storage.SnsInfoStorageKt");
            d0 d0VarI = na.TABLE.i();
            d0VarI.e(na.CREATETIME.u());
            d0VarI.c(100, 0);
            List listK = d0VarI.a().k(l4.Fa(), SnsInfo.class);
            StringBuilder sb6 = new StringBuilder("getSnsInfoLimit >>  size: ");
            ArrayList arrayList = (ArrayList) listK;
            sb6.append(arrayList.size());
            sb6.append(", limit: 100");
            m2.j("MicroMsg.SnsInfoStorageKt", sb6.toString(), null);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                SnsInfo snsInfo = (SnsInfo) it.next();
                m2.j("MicroMsg.SnsInfoStorageKt", "getSnsInfoLimit >> " + snsInfo.getCreateTime() + ", " + snsInfo.getSnsId() + ". " + snsInfo.localid, null);
                objArr = null;
            }
            SnsMethodCalculate.markEndTimeMs("getSnsInfoLimit", "com.tencent.mm.plugin.sns.storage.SnsInfoStorageKt");
            m2.j("MicroMsg.SnsKaraOptionConfig", "startKaraPredict getSnsInfoLimit >> " + arrayList.size(), objArr);
            if (!arrayList.isEmpty()) {
                m mVar = m.f427995a;
                int createTime = ((SnsInfo) n0.V(listK)).getCreateTime();
                SnsMethodCalculate.markStartTimeMs("access$setMaxKaraTimeStamp$p", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
                m.f428000f = createTime;
                SnsMethodCalculate.markEndTimeMs("access$setMaxKaraTimeStamp$p", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
                int createTime2 = ((SnsInfo) n0.g0(listK)).getCreateTime();
                SnsMethodCalculate.markStartTimeMs("access$setMinKaraTimeStamp$p", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
                m.f428001g = createTime2;
                SnsMethodCalculate.markEndTimeMs("access$setMinKaraTimeStamp$p", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
                m.c(m.f427995a, (ArrayList) listK, true, c.f427980e);
            }
        } else {
            d2 d2Var = d2.f156245a;
            List listA = d2Var.a(m.a());
            List listB = d2Var.b(m.b(), 50);
            StringBuilder sb7 = new StringBuilder("startKaraPredict getSnsInfoLargeThanCreateTime >> ");
            sb7.append(((ArrayList) listA).size());
            m2.j("MicroMsg.SnsKaraOptionConfig", sb7.toString(), null);
            StringBuilder sb8 = new StringBuilder("startKaraPredict getSnsInfoSmallThanCreateTimeAndLimit >> ");
            sb8.append(((ArrayList) listB).size());
            m2.j("MicroMsg.SnsKaraOptionConfig", sb8.toString(), null);
            if (!r11.isEmpty()) {
                int createTime3 = ((SnsInfo) n0.V(listA)).getCreateTime();
                SnsMethodCalculate.markStartTimeMs("access$setMaxKaraTimeStamp$p", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
                m.f428000f = createTime3;
                SnsMethodCalculate.markEndTimeMs("access$setMaxKaraTimeStamp$p", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
                m.c(m.f427995a, (ArrayList) listA, true, c.f427981f);
            }
            if (!r12.isEmpty()) {
                int createTime4 = ((SnsInfo) n0.g0(listB)).getCreateTime();
                SnsMethodCalculate.markStartTimeMs("access$setMinKaraTimeStamp$p", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
                m.f428001g = createTime4;
                SnsMethodCalculate.markEndTimeMs("access$setMinKaraTimeStamp$p", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
                m.c(m.f427995a, (ArrayList) listB, true, c.f427982g);
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig$startKaraPredict$1");
    }
}
