package com.tencent.mm.matrix;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public final class o0 implements gb5.a {

    /* renamed from: a, reason: collision with root package name */
    public final r4 f64832a = r4.G();

    public int a(String str, int i16) {
        int i17;
        if (!str.equals("clicfg_matrix_trace_evil_method_threshold") || (i17 = this.f64832a.getInt("clicfg_matrix_trace_evil_method_threshold", -1)) == -1) {
            String strB = b(str, "");
            return x8.K0(strB) ? i16 : x8.O(strB, i16);
        }
        m2.j("MicroMsg.XDynamicConfig", "[get] local! key=%s value=%s", str, Integer.valueOf(i17));
        return i17;
    }

    public String b(String str, String str2) {
        if ("clicfg_matrix_resource_detect_interval_millis".equals(str) || "clicfg_matrix_resource_detect_interval_millis_bg".equals(str)) {
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (vs4.c.a()) {
                return String.valueOf(TimeUnit.SECONDS.toMillis(10L));
            }
        }
        String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
        return (vs4.c.a() && "clicfg_matrix_resource_max_detect_times".equals(str)) ? String.valueOf(10) : qy1.d.g().j(str, str2, false, false);
    }
}
