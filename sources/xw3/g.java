package xw3;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.d2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;
import ph5.n0;

/* loaded from: classes4.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final g f427989d = new g();

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig$getAfterMaxToPredict$1");
        m2.j("MicroMsg.SnsKaraOptionConfig", "getAfterMaxToPredict >> " + m.a(), null);
        if (m.a() == 0) {
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig$getAfterMaxToPredict$1");
            return;
        }
        List listA = d2.f156245a.a(m.a());
        StringBuilder sb6 = new StringBuilder("getAfterMaxToPredict getSnsInfoLargeThanCreateTime >> ");
        sb6.append(((ArrayList) listA).size());
        m2.j("MicroMsg.SnsKaraOptionConfig", sb6.toString(), null);
        if (!r6.isEmpty()) {
            int createTime = ((SnsInfo) n0.V(listA)).getCreateTime();
            SnsMethodCalculate.markStartTimeMs("access$setMaxKaraTimeStamp$p", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
            m.f428000f = createTime;
            SnsMethodCalculate.markEndTimeMs("access$setMaxKaraTimeStamp$p", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
            m.c(m.f427995a, (ArrayList) listA, true, c.f427981f);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig$getAfterMaxToPredict$1");
    }
}
