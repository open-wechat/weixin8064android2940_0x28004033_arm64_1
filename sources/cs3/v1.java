package cs3;

import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import gl.d4;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.i5;

/* loaded from: classes4.dex */
public final class v1 extends bs3.d {
    @Override // bs3.d
    public void c(bs3.b env, JSONObject data) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryFinderUserInfo");
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        String strOptString = data.optString("finderUsername");
        if (TextUtils.isEmpty(strOptString)) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.FinderUser", "the user name is empty!", null);
            b(g("the user name is empty!"));
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryFinderUserInfo");
            return;
        }
        if (f()) {
            kotlin.jvm.internal.o.d(strOptString);
            p(strOptString, new s1(this));
        } else {
            Bundle bundle = new Bundle();
            bundle.putString(d4.COL_USERNAME, strOptString);
            i(bundle);
        }
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryFinderUserInfo");
    }

    @Override // bs3.d
    public void n(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onClientRun", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryFinderUserInfo");
        String strK = com.tencent.mm.sdk.platformtools.c2.k(bundle, "result");
        if (strK == null) {
            strK = "";
        }
        try {
            JSONObject jSONObject = new JSONObject(strK);
            if (jSONObject.optInt("errCode", 1) != 0) {
                b(bs3.d.k(this, 600005, "fail: query finder user info failed!", null, 4, null));
            } else {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("followType", 1);
                jSONObject2.put("followFlag", jSONObject.optInt("followFlg"));
                jSONObject2.put("followerCount", jSONObject.optInt("followNum"));
                jSONObject2.put("feedCount", jSONObject.optInt("feedNum"));
                m(jSONObject2);
                b(jSONObject2);
            }
        } catch (Throwable unused) {
            b(bs3.d.k(this, 600005, "fail: query finder user info failed!", null, 4, null));
        }
        SnsMethodCalculate.markEndTimeMs("onClientRun", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryFinderUserInfo");
    }

    @Override // bs3.d
    public Bundle o(ut3.b bVar, Bundle bundle) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("onServerRun", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryFinderUserInfo");
        String strK = com.tencent.mm.sdk.platformtools.c2.k(bundle, d4.COL_USERNAME);
        if (strK == null) {
            strK = "";
        }
        p(strK, new t1(bVar));
        SnsMethodCalculate.markEndTimeMs("onServerRun", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryFinderUserInfo");
        return null;
    }

    public final void p(String str, di5.l lVar) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("queryFinderContact", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryFinderUserInfo");
        i5 i5Var = (i5) bv4.n0.c(i5.class);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errCode", 1);
        if (i5Var != null) {
            ((com.tencent.mm.plugin.finder.service.t1) i5Var).ya(str, new u1(jSONObject, lVar), 4);
        }
        SnsMethodCalculate.markEndTimeMs("queryFinderContact", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryFinderUserInfo");
    }
}
