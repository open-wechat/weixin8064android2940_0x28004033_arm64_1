package qu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class w implements i40.f0 {
    @Override // i40.f0
    public void fail() {
        SnsMethodCalculate.markStartTimeMs("fail", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdJumpLiteAppHelper$jumpLiteApp$1$2");
        m2.j("AdJumpLiteAppHelper", "OpenLiteApp fail", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1612, e41.t.CTRL_INDEX);
        SnsMethodCalculate.markEndTimeMs("fail", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdJumpLiteAppHelper$jumpLiteApp$1$2");
    }

    @Override // i40.f0
    public void success() {
        SnsMethodCalculate.markStartTimeMs(oa.b.SUCCESS, "com.tencent.mm.plugin.sns.ad.timeline.helper.AdJumpLiteAppHelper$jumpLiteApp$1$2");
        m2.j("AdJumpLiteAppHelper", "OpenLiteApp success", null);
        SnsMethodCalculate.markEndTimeMs(oa.b.SUCCESS, "com.tencent.mm.plugin.sns.ad.timeline.helper.AdJumpLiteAppHelper$jumpLiteApp$1$2");
    }
}
