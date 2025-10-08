package sy3;

import com.tencent.mm.autogen.mmdata.rpt.SnsVideoPublishLogStruct;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import r90.u4;

@cv4.b
/* loaded from: classes4.dex */
public final class h0 extends bv4.w implements u4 {

    /* renamed from: d, reason: collision with root package name */
    public final String f359605d = "MicroMsg.SnsFakeVideoPublishReportApi";

    public void aa(int i16, String sessionId, long j16, long j17) {
        SnsMethodCalculate.markStartTimeMs("reportFakeVideoResult", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPublishReportApi");
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        vc5.g.c(this.f359605d, "reportFakeVideoResult >> action: " + i16 + ", sessionId: " + sessionId + ", fakePublishTime: " + j16 + ", muxTime: " + j17);
        com.tencent.mm.plugin.sns.statistics.p0 p0Var = com.tencent.mm.plugin.sns.statistics.p0.f155223a;
        SnsMethodCalculate.markStartTimeMs("reportFakeVideoResultAction", "com.tencent.mm.plugin.sns.statistics.SnsVideoPublishReporter");
        HashMap map = com.tencent.mm.plugin.sns.statistics.p0.f155228f;
        SnsVideoPublishLogStruct snsVideoPublishLogStruct = (SnsVideoPublishLogStruct) map.get(sessionId);
        StringBuilder sb6 = new StringBuilder("reportFakeVideoResultAction >> action: ");
        sb6.append(i16);
        sb6.append(", sessionId: ");
        sb6.append(sessionId);
        sb6.append(", fakePublishTime: ");
        sb6.append(j16);
        sb6.append(", muxTime: ");
        sb6.append(j17);
        sb6.append(", isContainStruct: ");
        sb6.append(snsVideoPublishLogStruct != null);
        m2.j("MicroMsg.SnsVideoPublishReporter", sb6.toString(), null);
        if (snsVideoPublishLogStruct != null) {
            snsVideoPublishLogStruct.f57874e = i16;
            snsVideoPublishLogStruct.f57881l = j16;
            snsVideoPublishLogStruct.f57880k = j17;
            snsVideoPublishLogStruct.f57875f = p0Var.a();
            snsVideoPublishLogStruct.k();
        }
        p0Var.c();
        SnsMethodCalculate.markEndTimeMs("reportFakeVideoResultAction", "com.tencent.mm.plugin.sns.statistics.SnsVideoPublishReporter");
        SnsMethodCalculate.markEndTimeMs("reportFakeVideoResult", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPublishReportApi");
    }
}
