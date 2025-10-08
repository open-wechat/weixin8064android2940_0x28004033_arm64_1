package cs3;

import android.app.Activity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import nr3.q5;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class e1 extends bs3.d {
    @Override // bs3.d
    public void c(bs3.b env, JSONObject data) {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenScanner");
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        String strOptString = data.optString("bgImage");
        String strOptString2 = data.optString("desc");
        String strOptString3 = data.optString("descIcon");
        String strOptString4 = data.optString("detectSucIcon");
        int iOptInt = data.optInt("scanGestureType");
        String strA = fs3.h.a(env.b());
        if (!(strOptString == null || wk5.n0.K(strOptString))) {
            if (!(strOptString3 == null || wk5.n0.K(strOptString3))) {
                if (!(strOptString4 == null || wk5.n0.K(strOptString4)) && iOptInt > 0) {
                    if (env.a() == null) {
                        com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.OpenScanner", "the activity is null", null);
                        b(g("the activity is null"));
                        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenScanner");
                        return;
                    }
                    Activity activityA = env.a();
                    com.tencent.mm.plugin.sns.storage.h hVar = new com.tencent.mm.plugin.sns.storage.h();
                    hVar.f156279a = strOptString2;
                    hVar.bgImageUrl = strOptString;
                    hVar.descIconUrl = strOptString3;
                    hVar.detectSucIconUrl = strOptString4;
                    hVar.f156280b = iOptInt;
                    q5.a(activityA, hVar, strA, 8);
                    b(l());
                    SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenScanner");
                    return;
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.OpenScanner", "the input param is invalid", null);
        b(g("the input param is invalid"));
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenScanner");
    }
}
