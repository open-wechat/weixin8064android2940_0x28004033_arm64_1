package qu3;

import android.content.Context;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;

/* loaded from: classes4.dex */
public abstract class y1 {
    /* JADX WARN: Removed duplicated region for block: B:109:0x0167  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(int r16, com.tencent.mm.plugin.sns.storage.ADXml r17, com.tencent.mm.protocal.protobuf.TimeLineObject r18) {
        /*
            Method dump skipped, instructions count: 453
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qu3.y1.a(int, com.tencent.mm.plugin.sns.storage.ADXml, com.tencent.mm.protocal.protobuf.TimeLineObject):void");
    }

    public static void b(int i16) {
        SnsMethodCalculate.markStartTimeMs("reportNetType", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineStaticHelper");
        try {
            Context context = a3.f181960a;
            if (w4.y(context)) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1697, 27);
            } else if (w4.r(context)) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1697, 28);
            } else if (w4.q(context)) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1697, 29);
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1697, 30);
            }
        } catch (Throwable th6) {
            m2.e("TimeLineStaticHelper", "reportNetType, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("reportNetType", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineStaticHelper");
    }
}
