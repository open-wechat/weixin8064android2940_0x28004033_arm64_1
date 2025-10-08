package xw3;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;
import rd5.t0;

/* loaded from: classes4.dex */
public final class i implements pf0.a {
    @Override // pf0.a
    public void a(of0.b item) {
        SnsMethodCalculate.markStartTimeMs("start", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig$karaPredictCallback$1");
        kotlin.jvm.internal.o.g(item, "item");
        m2.j("MicroMsg.SnsKaraOptionConfig", "start", null);
        Object objB = ((yf0.e) item).b();
        SnsInfo snsInfo = objB instanceof SnsInfo ? (SnsInfo) objB : null;
        if (snsInfo != null) {
            m2.j("MicroMsg.SnsKaraOptionConfig", "start >> snsId: " + snsInfo.getSnsId(), null);
            SnsMethodCalculate.markStartTimeMs("access$getPredictMap$p", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
            ConcurrentHashMap concurrentHashMap = m.f427997c;
            SnsMethodCalculate.markEndTimeMs("access$getPredictMap$p", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
        }
        SnsMethodCalculate.markEndTimeMs("start", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig$karaPredictCallback$1");
    }

    @Override // pf0.a
    public void b(of0.b item, long j16, boolean z16, float f16) {
        String str;
        String str2;
        SnsMethodCalculate.markStartTimeMs("finish", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig$karaPredictCallback$1");
        kotlin.jvm.internal.o.g(item, "item");
        m2.j("MicroMsg.SnsKaraOptionConfig", "finish >> " + z16 + ", " + j16, null);
        Object objB = ((yf0.e) item).b();
        SnsInfo snsInfo = objB instanceof SnsInfo ? (SnsInfo) objB : null;
        if (snsInfo != null) {
            StringBuilder sb6 = new StringBuilder("finish >> ");
            sb6.append(snsInfo.getSnsId());
            sb6.append(", ");
            sb6.append(snsInfo.getCreateTime());
            sb6.append(", ");
            SnsMethodCalculate.markStartTimeMs("access$getMaxKaraVideoTimeStamp$p", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
            int i16 = m.f428002h;
            SnsMethodCalculate.markEndTimeMs("access$getMaxKaraVideoTimeStamp$p", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
            sb6.append(i16);
            sb6.append(", ");
            SnsMethodCalculate.markStartTimeMs("access$getMinKaraVideoTimestamp$p", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
            int i17 = m.f428003i;
            SnsMethodCalculate.markEndTimeMs("access$getMinKaraVideoTimestamp$p", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
            sb6.append(i17);
            sb6.append(", ");
            SnsMethodCalculate.markStartTimeMs("access$getKaraIsGoToStart$p", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
            boolean z17 = m.f428004j;
            SnsMethodCalculate.markEndTimeMs("access$getKaraIsGoToStart$p", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
            sb6.append(z17);
            m2.j("MicroMsg.SnsKaraOptionConfig", sb6.toString(), null);
            SnsMethodCalculate.markStartTimeMs("access$getPredictMap$p", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
            ConcurrentHashMap concurrentHashMap = m.f427997c;
            SnsMethodCalculate.markEndTimeMs("access$getPredictMap$p", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
            a aVar = (a) concurrentHashMap.get(snsInfo.getSnsId());
            if (aVar != null) {
                b bVar = z16 ? b.f427976g : b.f427977h;
                SnsMethodCalculate.markStartTimeMs("setPredictType", "com.tencent.mm.plugin.sns.model.config.KaraPredictItem");
                aVar.f427971a = bVar;
                SnsMethodCalculate.markEndTimeMs("setPredictType", "com.tencent.mm.plugin.sns.model.config.KaraPredictItem");
                SnsMethodCalculate.markStartTimeMs("setPredictCost", "com.tencent.mm.plugin.sns.model.config.KaraPredictItem");
                aVar.f427973c = j16;
                SnsMethodCalculate.markEndTimeMs("setPredictCost", "com.tencent.mm.plugin.sns.model.config.KaraPredictItem");
                str2 = "finish";
            } else {
                m2.s("MicroMsg.SnsKaraOptionConfig", "when finish but no have sns info " + snsInfo.getSnsId(), null);
                SnsMethodCalculate.markStartTimeMs("access$getPredictMap$p", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
                SnsMethodCalculate.markEndTimeMs("access$getPredictMap$p", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
                str2 = "finish";
            }
            int createTime = snsInfo.getCreateTime();
            SnsMethodCalculate.markStartTimeMs("access$getMaxKaraVideoTimeStamp$p", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
            int i18 = m.f428002h;
            SnsMethodCalculate.markEndTimeMs("access$getMaxKaraVideoTimeStamp$p", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
            if (createTime == i18) {
                SnsMethodCalculate.markStartTimeMs("access$getKaraIsGoToStart$p", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
                boolean z18 = m.f428004j;
                SnsMethodCalculate.markEndTimeMs("access$getKaraIsGoToStart$p", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
                if (z18) {
                    m2.j("MicroMsg.SnsKaraOptionConfig", "is reach max", null);
                    SnsMethodCalculate.markStartTimeMs("getAfterMaxToPredict", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
                    ((t0) t0.f344539d).h(g.f427989d, "THREAD_SNS_KARA_OPTION");
                    SnsMethodCalculate.markEndTimeMs("getAfterMaxToPredict", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
                }
            }
            int createTime2 = snsInfo.getCreateTime();
            SnsMethodCalculate.markStartTimeMs("access$getMinKaraVideoTimestamp$p", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
            int i19 = m.f428003i;
            SnsMethodCalculate.markEndTimeMs("access$getMinKaraVideoTimestamp$p", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
            if (createTime2 == i19) {
                SnsMethodCalculate.markStartTimeMs("access$getKaraIsGoToStart$p", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
                boolean z19 = m.f428004j;
                SnsMethodCalculate.markEndTimeMs("access$getKaraIsGoToStart$p", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
                if (z19) {
                    m2.j("MicroMsg.SnsKaraOptionConfig", "is reach min", null);
                    SnsMethodCalculate.markStartTimeMs("getBeforeMinToPredict", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
                    ((t0) t0.f344539d).h(h.f427990d, "THREAD_SNS_KARA_OPTION");
                    SnsMethodCalculate.markEndTimeMs("getBeforeMinToPredict", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
                }
            }
            str = str2;
        } else {
            str = "finish";
        }
        SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig$karaPredictCallback$1");
    }
}
