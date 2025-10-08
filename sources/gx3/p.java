package gx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Map;

/* loaded from: classes7.dex */
public final class p implements oq1.d {

    /* renamed from: a */
    public final /* synthetic */ long f256889a;

    public p(long j16) {
        this.f256889a = j16;
    }

    @Override // oq1.d
    public final void a(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onObtainInfo", "com.tencent.mm.plugin.sns.report.ShareSnsReporter$updateMsgIdEventCallback$1");
        Map map = kotlin.jvm.internal.m0.h(obj) ? (Map) obj : null;
        if (map != null) {
            q.f256896d.a(this.f256889a, map, new o());
        }
        SnsMethodCalculate.markEndTimeMs("onObtainInfo", "com.tencent.mm.plugin.sns.report.ShareSnsReporter$updateMsgIdEventCallback$1");
    }
}
