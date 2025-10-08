package cs3;

import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class z2 extends bs3.d {
    @Override // bs3.d
    public void c(bs3.b env, JSONObject data) {
        String strOptString;
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ShowPhoneNumberMenu");
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        JSONArray jSONArrayOptJSONArray = data.optJSONArray("phoneNumList");
        int length = jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.length() : 0;
        if (length <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.PhoneMenu", "the phone count is 0", null);
            b(g(": there is no phone number!!"));
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ShowPhoneNumberMenu");
            return;
        }
        if (env.a() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.PhoneMenu", "the activity is null", null);
            b(g("the activity is null!!"));
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ShowPhoneNumberMenu");
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i16 = 0; i16 < length; i16++) {
            if (jSONArrayOptJSONArray != null && (strOptString = jSONArrayOptJSONArray.optString(i16)) != null) {
                arrayList.add(strOptString);
            }
        }
        if (arrayList.size() > 1) {
            com.tencent.mm.pluginsdk.ui.span.o oVar = com.tencent.mm.pluginsdk.ui.span.n.f180799a;
            if ((oVar != null ? ((rd5.t0) rd5.t0.f344539d).B(new y2(oVar, env, arrayList)) : null) == null) {
                b(bs3.d.k(this, 600002, "fail: show phone menu failed!", null, 4, null));
                SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ShowPhoneNumberMenu");
                return;
            }
            b(l());
        } else if (arrayList.size() > 0) {
            AdLandingPagesProxy.getInstance().confirmDialPhoneNum(env.a(), (String) arrayList.get(0));
            b(l());
        } else {
            b(g("there is no phone number!!"));
        }
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ShowPhoneNumberMenu");
    }
}
