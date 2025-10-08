package cs3;

import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import nr3.u4;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class y0 extends bs3.d {
    @Override // bs3.d
    public void c(bs3.b env, JSONObject data) {
        ADInfo adInfo;
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenFinderDetailUI");
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        String strOptString = data.optString("finderUsername");
        String strOptString2 = data.optString("finderExportId");
        String strOptString3 = data.optString("finderObjectNonceId");
        if (!(strOptString == null || wk5.n0.K(strOptString))) {
            if (!(strOptString2 == null || wk5.n0.K(strOptString2))) {
                if (!(strOptString3 == null || wk5.n0.K(strOptString3))) {
                    if (env.a() == null) {
                        b(g("activity is null"));
                        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenFinderDetailUI");
                        return;
                    }
                    String strA = fs3.h.a(env.b());
                    String strK = env.b().k();
                    int iL = env.b().l();
                    if (f()) {
                        SnsInfo snsInfoG1 = l4.ic().g1(strK);
                        if (u4.e(com.tencent.mm.sdk.platformtools.a3.f181960a, strA, strOptString, strOptString3, strOptString2, pw3.l0.u0(strK), (snsInfoG1 == null || (adInfo = snsInfoG1.getAdInfo()) == null) ? false : adInfo.preloadFinderFeed, 5)) {
                            com.tencent.mm.sdk.platformtools.m2.j("SnsAdJs.FinderDetail", "open finder feed detail ui successfully!", null);
                            b(l());
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.FinderDetail", ":open finder feed detail ui failed!", null);
                            b(bs3.d.k(this, 600009, "open finder feed detail ui failed", null, 4, null));
                        }
                    } else {
                        AdLandingPagesProxy.getInstance().doJumpToFinderFeedsDetailUI(strOptString, strOptString3, strOptString2, strA, strK, iL, 5);
                        b(l());
                    }
                    SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenFinderDetailUI");
                    return;
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.FinderDetail", "input param is invalid!", null);
        b(bs3.d.h(this, null, 1, null));
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenFinderDetailUI");
    }
}
