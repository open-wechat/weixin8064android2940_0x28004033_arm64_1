package cs3;

import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.tmassistantsdk.openSDK.OpenSDKTool4Assistant;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class z1 extends bs3.d {

    /* renamed from: e, reason: collision with root package name */
    public String f205871e = "";

    @Override // bs3.d
    public void c(bs3.b env, JSONObject data) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryHbCoverState");
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        String strOptString = data.optString("hbCoverId");
        if (TextUtils.isEmpty(strOptString)) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.HBState", "the hb cover id is empty!!", null);
            g("the hb cover id is empty!!");
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryHbCoverState");
            return;
        }
        kotlin.jvm.internal.o.d(strOptString);
        this.f205871e = strOptString;
        if (f()) {
            p(strOptString, new w1(this, strOptString));
        } else {
            Bundle bundle = new Bundle();
            bundle.putString("hbCoverId", strOptString);
            i(bundle);
        }
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryHbCoverState");
    }

    @Override // bs3.d
    public void n(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onClientRun", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryHbCoverState");
        int iF = com.tencent.mm.sdk.platformtools.c2.f(bundle, OpenSDKTool4Assistant.EXTRA_ERROR_CODE, -1);
        int iF2 = com.tencent.mm.sdk.platformtools.c2.f(bundle, "state", -1);
        String strK = com.tencent.mm.sdk.platformtools.c2.k(bundle, "hbCoverId");
        if (strK == null) {
            strK = this.f205871e;
        }
        q(iF, strK, iF2);
        SnsMethodCalculate.markEndTimeMs("onClientRun", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryHbCoverState");
    }

    @Override // bs3.d
    public Bundle o(ut3.b bVar, Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onServerRun", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryHbCoverState");
        String strK = com.tencent.mm.sdk.platformtools.c2.k(bundle, "hbCoverId");
        if (strK == null) {
            strK = "";
        }
        p(strK, new x1(bVar, strK));
        SnsMethodCalculate.markEndTimeMs("onServerRun", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryHbCoverState");
        return null;
    }

    public final void p(String str, di5.p pVar) {
        SnsMethodCalculate.markStartTimeMs("queryHbCoverState", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryHbCoverState");
        rg0.j1.d().g(new vx3.d(str));
        rg0.j1.d().a(2944, new y1(pVar));
        SnsMethodCalculate.markEndTimeMs("queryHbCoverState", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryHbCoverState");
    }

    public final void q(int i16, String str, int i17) {
        SnsMethodCalculate.markStartTimeMs("resultToJS", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryHbCoverState");
        if (i16 != 0 || i17 == -1) {
            b(bs3.d.k(this, 600011, "query hb cover failed!", null, 4, null));
        } else {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("hbCoverId", str);
            jSONObject.put("state", i17);
            m(jSONObject);
            b(jSONObject);
        }
        SnsMethodCalculate.markEndTimeMs("resultToJS", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryHbCoverState");
    }
}
