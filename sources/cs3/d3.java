package cs3;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.ka;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class d3 extends bs3.d {
    @Override // bs3.d
    public void c(bs3.b env, JSONObject data) {
        qw3.a aVar;
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.StartAppMarket");
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        JSONArray jSONArrayOptJSONArray = data.optJSONArray("marketTag");
        boolean zOptBoolean = data.optBoolean("prompt", false);
        oh5.f0 f0Var = null;
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.AppMarket", "the market info is empty!!!", null);
            b(g("the market object is empty"));
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.StartAppMarket");
            return;
        }
        Activity activityA = env.a();
        if (activityA == null) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.AppMarket", "the activity is null", null);
            b(g("the activity is null"));
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.StartAppMarket");
            return;
        }
        int i16 = zOptBoolean ? 0 : 2;
        Activity activityA2 = env.a();
        SnsMethodCalculate.markStartTimeMs("newInstance", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketHelper");
        try {
            aVar = new qw3.a(activityA2, jSONArrayOptJSONArray);
            SnsMethodCalculate.markEndTimeMs("newInstance", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketHelper");
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MICROMSG.AdAppMarketHelper", "create aAdAppMarketHelper failed, with json", null);
            SnsMethodCalculate.markEndTimeMs("newInstance", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketHelper");
            aVar = null;
        }
        Intent intentI = aVar != null ? aVar.i() : null;
        if (intentI != null) {
            if (qw3.a.e(intentI)) {
                String strL = com.tencent.mm.sdk.platformtools.c2.l(intentI, "market_app_name");
                if (strL == null) {
                    strL = "";
                }
                ka.d(activityA, intentI.getPackage(), "", intentI, strL, c3.f205753a, i16);
                b(l());
            } else {
                b(bs3.d.k(this, -1, "there is not valid intent!!!", null, 4, null));
            }
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            b(bs3.d.k(this, -1, "there is not valid intent!!!", null, 4, null));
        }
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.StartAppMarket");
    }
}
