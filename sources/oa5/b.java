package oa5;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public abstract class b {
    public static void a(int i16) {
        m2.j("BigImageReporter", "alvinluo reportLoadError errCode: %d", Integer.valueOf(i16));
        if (i16 == 4) {
            g0.INSTANCE.B(896L, 2L, 1L);
        } else if (i16 == 5) {
            g0.INSTANCE.B(896L, 3L, 1L);
        }
    }
}
