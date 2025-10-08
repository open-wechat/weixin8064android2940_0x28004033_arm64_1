package cs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class f extends bs3.d {
    @Override // bs3.d
    public void c(bs3.b env, JSONObject data) {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.BackToThirdApp");
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        String strOptString = data.optString("appId");
        if (strOptString == null || strOptString.length() == 0) {
            b(g("the app id is empty!!!"));
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.BackToThirdApp");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("SnsAdJs.BackToThirdApp", "it is going to back to " + strOptString, null);
        if (((cs.s0) ((ds.r0) bv4.n0.c(ds.r0.class))).da("nativeOpenAdCanvas", "", strOptString, 0, "")) {
            b(l());
        } else {
            b(bs3.d.k(this, -1, "launchBackApp failed!!", null, 4, null));
        }
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.BackToThirdApp");
    }
}
