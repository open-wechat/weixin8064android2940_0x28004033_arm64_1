package gx3;

import com.tencent.mm.autogen.mmdata.rpt.SnsFPSReportStruct;
import com.tencent.mm.plugin.sns.ui.SnsTimeLineUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public class r implements qi.e {

    /* renamed from: a */
    public static final r f256898a = new r();

    /* renamed from: b */
    public static boolean f256899b;

    @Override // qi.e
    public void a(String str, long[] jArr, int[] iArr, int[] iArr2, float f16, float f17, float f18) {
        SnsMethodCalculate.markStartTimeMs("onFrameMetricsAvailable", "com.tencent.mm.plugin.sns.report.SnsDropFrameReporter");
        try {
            int i16 = vi.d.e(a3.f181960a).f381907d;
            int i17 = iArr[0];
            int i18 = iArr[1];
            int i19 = iArr[2];
            int i26 = iArr[3];
            int i27 = iArr[4];
            float f19 = i18 + i19 + i26 + i27;
            SnsFPSReportStruct snsFPSReportStruct = new SnsFPSReportStruct();
            snsFPSReportStruct.f57625d = (int) (100.0f * f18);
            snsFPSReportStruct.f57626e = i16;
            snsFPSReportStruct.f57627f = i17;
            snsFPSReportStruct.f57628g = i18;
            snsFPSReportStruct.f57629h = i19;
            snsFPSReportStruct.f57630i = i26;
            snsFPSReportStruct.f57631j = i27;
            snsFPSReportStruct.f57632k = (int) ((((i18 * 1.0f) / f19) + ((i19 * 14.0f) / f19) + ((i26 * 25.0f) / f19) + ((i27 * 60.0f) / f19)) * 100.0d);
            snsFPSReportStruct.k();
        } catch (Exception e16) {
            m2.n("SnsDropFrameReporter", e16, "avgDroppedFrame: %d, avgRefreshRate: %.2f, avgFps: %.2f", Float.valueOf(f16), Float.valueOf(f17), Float.valueOf(f18));
        }
        SnsMethodCalculate.markEndTimeMs("onFrameMetricsAvailable", "com.tencent.mm.plugin.sns.report.SnsDropFrameReporter");
    }

    @Override // qi.e
    public boolean b() {
        SnsMethodCalculate.markStartTimeMs("skipFirstFrame", "com.tencent.mm.plugin.sns.report.SnsDropFrameReporter");
        SnsMethodCalculate.markEndTimeMs("skipFirstFrame", "com.tencent.mm.plugin.sns.report.SnsDropFrameReporter");
        return false;
    }

    @Override // qi.e
    public int c() {
        SnsMethodCalculate.markStartTimeMs("getIntervalMs", "com.tencent.mm.plugin.sns.report.SnsDropFrameReporter");
        SnsMethodCalculate.markEndTimeMs("getIntervalMs", "com.tencent.mm.plugin.sns.report.SnsDropFrameReporter");
        return 10000;
    }

    @Override // qi.e
    public int d() {
        SnsMethodCalculate.markStartTimeMs("getThreshold", "com.tencent.mm.plugin.sns.report.SnsDropFrameReporter");
        SnsMethodCalculate.markEndTimeMs("getThreshold", "com.tencent.mm.plugin.sns.report.SnsDropFrameReporter");
        return 0;
    }

    @Override // qi.e
    public String getName() {
        SnsMethodCalculate.markStartTimeMs("getName", "com.tencent.mm.plugin.sns.report.SnsDropFrameReporter");
        String name = SnsTimeLineUI.class.getName();
        SnsMethodCalculate.markEndTimeMs("getName", "com.tencent.mm.plugin.sns.report.SnsDropFrameReporter");
        return name;
    }
}
