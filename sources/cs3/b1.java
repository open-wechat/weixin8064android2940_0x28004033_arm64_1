package cs3;

import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class b1 extends bs3.d {
    @Override // bs3.d
    public void c(bs3.b env, JSONObject data) {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenFinderProfileUI");
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        String strOptString = data.optString("finderUsername");
        int iOptInt = data.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 9);
        String strA = fs3.h.a(env.b());
        String strJ = env.b().j();
        if (env.a() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.FinderProfile", "activity is null", null);
            b(g("activity is null!!"));
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenFinderProfileUI");
            return;
        }
        if (strOptString == null || wk5.n0.K(strOptString)) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.FinderProfile", "username is empty!!", null);
            b(g("username is empty!!"));
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenFinderProfileUI");
        } else {
            if (AdLandingPagesProxy.getInstance().doJumpToFinderProfileUI(env.a(), strOptString, strA, strJ, iOptInt)) {
                b(l());
            } else {
                b(bs3.d.k(this, 600003, "fail: jump finder profile ui", null, 4, null));
            }
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenFinderProfileUI");
        }
    }
}
