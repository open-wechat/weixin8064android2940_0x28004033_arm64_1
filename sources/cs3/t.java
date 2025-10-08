package cs3;

import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gl.d4;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class t extends bs3.d {
    @Override // bs3.d
    public void c(bs3.b env, JSONObject data) {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FollowFinderUser");
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        String strOptString = data.optString("finderUsername");
        int iOptInt = data.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 102);
        if (f()) {
            kotlin.jvm.internal.o.d(strOptString);
            fr3.j.a(strOptString, iOptInt, new r(this));
        } else {
            Bundle bundle = new Bundle();
            bundle.putString(d4.COL_USERNAME, strOptString);
            bundle.putInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, iOptInt);
            i(bundle);
        }
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FollowFinderUser");
    }

    @Override // bs3.d
    public void n(Bundle bundle) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("onClientRun", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FollowFinderUser");
        if (bundle == null) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.FollowFinder", "the result is null", null);
            b(bs3.d.h(this, null, 1, null));
            SnsMethodCalculate.markEndTimeMs("onClientRun", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FollowFinderUser");
            return;
        }
        if (com.tencent.mm.sdk.platformtools.c2.f(bundle, "error", -1) == 0) {
            boolean zB = com.tencent.mm.sdk.platformtools.c2.b(bundle, "followed", false);
            com.tencent.mm.sdk.platformtools.m2.j("SnsAdJs.FollowFinder", "follow finder user result is " + zB, null);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("followed", zB);
            m(jSONObject);
            b(jSONObject);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.FollowFinder", "follow finder user error", null);
            b(bs3.d.k(this, 600006, "fail:follow finder user failed!", null, 4, null));
        }
        SnsMethodCalculate.markEndTimeMs("onClientRun", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FollowFinderUser");
    }

    @Override // bs3.d
    public Bundle o(ut3.b bVar, Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onServerRun", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FollowFinderUser");
        String strK = com.tencent.mm.sdk.platformtools.c2.k(bundle, d4.COL_USERNAME);
        int iF = com.tencent.mm.sdk.platformtools.c2.f(bundle, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 102);
        if (!(strK == null || wk5.n0.K(strK))) {
            kotlin.jvm.internal.o.d(strK);
            fr3.j.a(strK, iF, new s(bVar));
        } else if (bVar != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("error", -1);
            ((vt3.b) bVar).e(bundle2);
        }
        SnsMethodCalculate.markEndTimeMs("onServerRun", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FollowFinderUser");
        return null;
    }
}
