package gv;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class w0 {
    public w0(kotlin.jvm.internal.i iVar) {
    }

    public final x0 a(String jsonStr) {
        kotlin.jvm.internal.o.g(jsonStr, "jsonStr");
        try {
            lf0.g gVar = new lf0.g(jsonStr);
            return new x0(gVar.getLong("disconnect_as_crash_frequency_threshold_in_microseconds"), gVar.getInt("max_crash_limit_before_close_feature"), gVar.getLong("recover_feature_switch_after_in_seconds"));
        } catch (lf0.f e16) {
            m2.n("MicroMsg.MagicBrandBaseFeatureService", e16, "hy: json parse failed!! use default config, ori json is ".concat(jsonStr), new Object[0]);
            return a("\n            {\"disconnect_as_crash_frequency_threshold_in_microseconds\": 30000,\n            \"max_crash_limit_before_close_feature\": 3,\n            \"recover_feature_switch_after_in_seconds\": 86400}\n        ");
        }
    }
}
