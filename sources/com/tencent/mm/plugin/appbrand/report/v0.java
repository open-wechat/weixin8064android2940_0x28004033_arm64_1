package com.tencent.mm.plugin.appbrand.report;

import com.tencent.mm.plugin.appbrand.appusage.LocalUsageInfo;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public final class v0 {

    /* renamed from: a */
    public static final v0 f83321a = new v0();

    /* renamed from: b */
    public static String f83322b;

    public static final String a() {
        StringBuilder sb6 = new StringBuilder("SceneId@");
        sb6.append(f83321a.hashCode());
        sb6.append('#');
        sb6.append(rj.v.a(rg0.j1.b().h()));
        sb6.append('#');
        boolean z16 = x8.f182599a;
        sb6.append(System.currentTimeMillis());
        return sb6.toString();
    }

    public static final void b(LocalUsageInfo localUsageInfo, int i16, int i17, String str) {
        if (localUsageInfo != null) {
            int i18 = localUsageInfo.f71956f + 1;
            String str2 = localUsageInfo.f71955e;
            if (str2 != null) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13801, str2, Integer.valueOf(localUsageInfo.f71957g), Integer.valueOf(i18), Long.valueOf(x8.i1()), Integer.valueOf(i16), Integer.valueOf(i17), str, Integer.valueOf(s0.d(str2)));
            }
        }
    }
}
