package i91;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public abstract class b {
    public static final void a(int i16) {
        m2.j("MicroMsg.AppBrandParallelTaskReporter", "report: key = [%d]", Integer.valueOf(i16));
        if (i16 < 0 || i16 > 255) {
            return;
        }
        g0.INSTANCE.y(1248, i16);
    }
}
