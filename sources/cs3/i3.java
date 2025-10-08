package cs3;

import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.tmassistantsdk.openSDK.OpenSDKTool4Assistant;
import gl.d4;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class i3 extends bs3.d {
    @Override // bs3.d
    public void c(bs3.b env, JSONObject data) {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.SubscribeFinderLivingNotice");
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        String strOptString = data.optString("finderUsername");
        String strOptString2 = data.optString("finderLiveNoticeId");
        if (!(strOptString == null || wk5.n0.K(strOptString))) {
            if (!(strOptString2 == null || wk5.n0.K(strOptString2))) {
                if (f()) {
                    kotlin.jvm.internal.o.d(strOptString);
                    kotlin.jvm.internal.o.d(strOptString2);
                    f3 f3Var = new f3(this);
                    SnsMethodCalculate.markStartTimeMs("subscribeLivingNotice", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.SubscribeFinderLivingNotice");
                    fr3.h.f(String.valueOf(System.currentTimeMillis()), strOptString, strOptString2, new h3(f3Var));
                    SnsMethodCalculate.markEndTimeMs("subscribeLivingNotice", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.SubscribeFinderLivingNotice");
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putString(d4.COL_USERNAME, strOptString);
                    bundle.putString("noticeId", strOptString2);
                    i(bundle);
                }
                SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.SubscribeFinderLivingNotice");
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("SnsAdJs.FinderNotice", "finder user name or notice id are empty!!!", null);
        b(g("finder user name or notice id are empty!!!"));
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.SubscribeFinderLivingNotice");
    }

    @Override // bs3.d
    public void n(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onClientRun", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.SubscribeFinderLivingNotice");
        p(com.tencent.mm.sdk.platformtools.c2.f(bundle, OpenSDKTool4Assistant.EXTRA_ERROR_CODE, -1));
        SnsMethodCalculate.markEndTimeMs("onClientRun", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.SubscribeFinderLivingNotice");
    }

    @Override // bs3.d
    public Bundle o(ut3.b bVar, Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onServerRun", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.SubscribeFinderLivingNotice");
        String strK = com.tencent.mm.sdk.platformtools.c2.k(bundle, d4.COL_USERNAME);
        String strK2 = com.tencent.mm.sdk.platformtools.c2.k(bundle, "noticeId");
        kotlin.jvm.internal.o.d(strK);
        kotlin.jvm.internal.o.d(strK2);
        g3 g3Var = new g3(bVar);
        SnsMethodCalculate.markStartTimeMs("subscribeLivingNotice", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.SubscribeFinderLivingNotice");
        fr3.h.f(String.valueOf(System.currentTimeMillis()), strK, strK2, new h3(g3Var));
        SnsMethodCalculate.markEndTimeMs("subscribeLivingNotice", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.SubscribeFinderLivingNotice");
        SnsMethodCalculate.markEndTimeMs("onServerRun", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.SubscribeFinderLivingNotice");
        return null;
    }

    public final void p(int i16) {
        SnsMethodCalculate.markStartTimeMs("resultToJS", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.SubscribeFinderLivingNotice");
        if (i16 == -1) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("noticeResult", i16);
            b(j(600004, "fail: jump finder profile ui: errorCode is " + i16, jSONObject));
        } else {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("noticeResult", i16);
            m(jSONObject2);
            b(jSONObject2);
        }
        SnsMethodCalculate.markEndTimeMs("resultToJS", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.SubscribeFinderLivingNotice");
    }
}
