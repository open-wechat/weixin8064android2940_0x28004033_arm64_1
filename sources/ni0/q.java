package ni0;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes3.dex */
public final class q extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final q f311570d = new q();

    public q() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue <= 5) {
            m2.j("MicroMsg.LiveVisitorPerformanceIDKeyStat", "markVisitorLinkVideoRendererFpsLow", null);
            g0.INSTANCE.B(1383L, 30L, 1L);
        } else if (iIntValue <= 10) {
            m2.j("MicroMsg.LiveVisitorPerformanceIDKeyStat", "markVisitorLinkVideoRendererFpsMiddle", null);
            g0.INSTANCE.B(1383L, 31L, 1L);
        } else if (iIntValue > 10) {
            m2.j("MicroMsg.LiveVisitorPerformanceIDKeyStat", "markVisitorLinkVideoRendererFpsHigh", null);
            g0.INSTANCE.B(1383L, 32L, 1L);
        }
        m2.j("MicroMsg.LiveVisitorPerformanceIDKeyStat", "markVisitorLinkVideoRendererFps is " + iIntValue, null);
        g0.INSTANCE.m(1383, 27, 28, iIntValue, false);
        return f0.f319900a;
    }
}
