package rq3;

import bv4.w;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import cw3.b0;
import java.util.HashMap;
import java.util.Map;

@cv4.b
/* loaded from: classes3.dex */
public class p extends w implements b0 {

    /* renamed from: d, reason: collision with root package name */
    public final Map f348636d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public volatile boolean f348637e = false;

    public final void aa() {
        SnsMethodCalculate.markStartTimeMs("initOnDemand", "com.tencent.mm.plugin.sns.ad.SnsAdReportService");
        if (this.f348637e) {
            SnsMethodCalculate.markEndTimeMs("initOnDemand", "com.tencent.mm.plugin.sns.ad.SnsAdReportService");
            return;
        }
        synchronized (this) {
            try {
                if (!this.f348637e) {
                    ma();
                }
                this.f348637e = true;
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("initOnDemand", "com.tencent.mm.plugin.sns.ad.SnsAdReportService");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("initOnDemand", "com.tencent.mm.plugin.sns.ad.SnsAdReportService");
    }

    public void da(int i16, Object... objArr) {
        SnsMethodCalculate.markStartTimeMs("kvStat", "com.tencent.mm.plugin.sns.ad.SnsAdReportService");
        aa();
        es3.a aVar = (es3.a) ((HashMap) this.f348636d).get(Integer.valueOf(i16));
        if (aVar == null) {
            m2.s("SnsAdReportService", "can not find %s implementation for kv %d", es3.a.class, Integer.valueOf(i16));
        } else {
            aVar.d(objArr);
        }
        SnsMethodCalculate.markEndTimeMs("kvStat", "com.tencent.mm.plugin.sns.ad.SnsAdReportService");
    }

    public void fa(int i16, int i17, Object... objArr) {
        SnsMethodCalculate.markStartTimeMs("kvStatWithRecSrc", "com.tencent.mm.plugin.sns.ad.SnsAdReportService");
        aa();
        es3.a aVar = (es3.a) ((HashMap) this.f348636d).get(Integer.valueOf(i16));
        if (aVar == null) {
            m2.s("SnsAdReportService", "can not find %s implementation for kv %d", es3.a.class, Integer.valueOf(i16));
        } else {
            aVar.c(i17, objArr);
        }
        SnsMethodCalculate.markEndTimeMs("kvStatWithRecSrc", "com.tencent.mm.plugin.sns.ad.SnsAdReportService");
    }

    public void ga(es3.a aVar) {
        SnsMethodCalculate.markStartTimeMs("registeKvReporter", "com.tencent.mm.plugin.sns.ad.SnsAdReportService");
        if (aVar == null) {
            m2.s("SnsAdReportService", "registing null %s", es3.a.class);
            SnsMethodCalculate.markEndTimeMs("registeKvReporter", "com.tencent.mm.plugin.sns.ad.SnsAdReportService");
        } else {
            ((HashMap) this.f348636d).put(Integer.valueOf(aVar.getKey()), aVar);
            SnsMethodCalculate.markEndTimeMs("registeKvReporter", "com.tencent.mm.plugin.sns.ad.SnsAdReportService");
        }
    }

    public final void ma() {
        SnsMethodCalculate.markStartTimeMs("registerAllKvReporter", "com.tencent.mm.plugin.sns.ad.SnsAdReportService");
        ga(new es3.e());
        ga(new es3.d());
        ga(new es3.b());
        ga(new es3.c());
        SnsMethodCalculate.markEndTimeMs("registerAllKvReporter", "com.tencent.mm.plugin.sns.ad.SnsAdReportService");
    }
}
