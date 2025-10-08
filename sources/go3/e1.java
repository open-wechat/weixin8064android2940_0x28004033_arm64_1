package go3;

import android.os.Build;

/* loaded from: classes10.dex */
public abstract class e1 {
    public static final void a(boolean z16, boolean z17, String processInfo, int i16, int i17) {
        kotlin.jvm.internal.o.g(processInfo, "processInfo");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(25634, Integer.valueOf(z16 ? 1 : 2), Integer.valueOf(z17 ? 1 : 2), processInfo, Integer.valueOf(i16), com.tencent.mm.sdk.platformtools.z.f182620e, 0, 0, 0, "", "", 0, 0, 0, "", 0, 0, 0, 0, 0, 0, Build.FINGERPRINT, Integer.valueOf(i17));
    }
}
