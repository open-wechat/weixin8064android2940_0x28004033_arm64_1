package cs3;

import com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class e0 extends bs3.d {
    @Override // bs3.d
    public void c(bs3.b env, JSONObject data) {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.HalfScreenExpandToTop");
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        if (env.a() instanceof HalfScreenVangoghPageUI) {
            s65.a1.f(new d0(env, this));
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.HalfScreenExpandToTop");
        } else {
            pw3.p.c("SnsAdJs.HalfScreenExpandToTop failed, activity is not HalfScreenVangoghPageUI", new Throwable());
            b(g("SnsAdJs.HalfScreenExpandToTop failed, activity is not HalfScreenVangoghPageUI"));
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.HalfScreenExpandToTop");
        }
    }
}
