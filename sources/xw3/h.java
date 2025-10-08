package xw3;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.d2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;
import ph5.n0;

/* loaded from: classes4.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final h f427990d = new h();

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig$getBeforeMinToPredict$1");
        m2.j("MicroMsg.SnsKaraOptionConfig", "getBeforeMinToPredict >> " + m.b(), null);
        if (m.b() == 0) {
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig$getBeforeMinToPredict$1");
            return;
        }
        List listB = d2.f156245a.b(m.b(), 50);
        StringBuilder sb6 = new StringBuilder("getBeforeMinToPredict getSnsInfoSmallThanCreateTimeAndLimit >> ");
        sb6.append(((ArrayList) listB).size());
        m2.j("MicroMsg.SnsKaraOptionConfig", sb6.toString(), null);
        if (!r6.isEmpty()) {
            int createTime = ((SnsInfo) n0.g0(listB)).getCreateTime();
            SnsMethodCalculate.markStartTimeMs("access$setMinKaraTimeStamp$p", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
            m.f428001g = createTime;
            SnsMethodCalculate.markEndTimeMs("access$setMinKaraTimeStamp$p", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
            m.c(m.f427995a, (ArrayList) listB, true, c.f427982g);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig$getBeforeMinToPredict$1");
    }
}
