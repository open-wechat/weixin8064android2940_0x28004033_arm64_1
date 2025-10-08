package uw3;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public abstract class b {
    public static void a(int i16) {
        SnsMethodCalculate.markStartTimeMs("report", "com.tencent.mm.plugin.sns.lucky.model.ConstantsLuckyIDKEY");
        g0.INSTANCE.idkeyStat(270L, i16, 1L, true);
        SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.lucky.model.ConstantsLuckyIDKEY");
    }
}
