package b61;

import com.tencent.mm.sdk.platformtools.m2;
import uc.f;

/* loaded from: classes8.dex */
public abstract class c {
    public static void a(String str, int i16, int i17) {
        m2.j("MicroMsg.HCEReportManager", "reportStartHCEResult appId: %s, result: %d, diff: %d", str, Integer.valueOf(i16), Integer.valueOf(i17));
        ((q91.d) ((com.tencent.mm.plugin.appbrand.profile.c) f.d(com.tencent.mm.plugin.appbrand.profile.c.class, true))).c(14837, str, Integer.valueOf(i16), Integer.valueOf(i17));
    }
}
