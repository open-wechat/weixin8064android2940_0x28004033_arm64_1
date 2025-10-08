package ri0;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public final class v1 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w1 f346249d;

    public v1(w1 w1Var) {
        this.f346249d = w1Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        w1 w1Var = this.f346249d;
        int i16 = w1Var.f346262g;
        if (i16 <= 5) {
            m2.j("MicroMsg.LiveVisitorPerformanceIDKeyStat", "markVisitorRendererAnchorFpsLow", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1383L, 0L, 1L);
        } else if (i16 <= 10) {
            m2.j("MicroMsg.LiveVisitorPerformanceIDKeyStat", "markVisitorRendererAnchorFpsMiddle", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1383L, 1L, 1L);
        } else if (i16 > 10) {
            m2.j("MicroMsg.LiveVisitorPerformanceIDKeyStat", "markVisitorRendererAnchorFpsHigh", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1383L, 2L, 1L);
        }
        int i17 = w1Var.f346262g;
        m2.j("MicroMsg.LiveVisitorPerformanceIDKeyStat", "markVisitorRendererAnchorFps value is " + i17, null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.m(1383, 3, 4, i17, false);
        w1Var.f346262g = 0;
        return true;
    }
}
