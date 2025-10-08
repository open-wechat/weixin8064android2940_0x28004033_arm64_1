package cs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class r1 extends bs3.d {
    @Override // bs3.d
    public void c(bs3.b env, JSONObject data) {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryFinderLivingState");
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        String strOptString = data.optString("finderUsername");
        if (strOptString == null) {
            strOptString = "";
        }
        String strOptString2 = data.optString("finderLiveId");
        String str = strOptString2 != null ? strOptString2 : "";
        if (!(strOptString.length() == 0)) {
            if (!(str.length() == 0)) {
                String strJ = env.b().j();
                if (strJ == null) {
                    strJ = "0";
                }
                fr3.h.d(strJ, strOptString, str, new q1(this));
                SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryFinderLivingState");
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.QueryFinderLivingState", "finderUsername or finderLiveId is empty!!!", null);
        b(g("finderUsername or finderLiveId is empty!!!"));
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryFinderLivingState");
    }
}
