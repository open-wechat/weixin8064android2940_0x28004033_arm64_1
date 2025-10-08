package com.tencent.mm.plugin.appbrand.jsapi.profile;

import android.os.Bundle;
import com.tencent.mm.plugin.appbrand.config.WxaProfileAttributes;
import gl.d4;
import h21.q3;

/* loaded from: classes8.dex */
class u implements com.tencent.mm.ipcinvoker.j {
    private u() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        Bundle bundle = (Bundle) obj;
        WxaProfileAttributes wxaProfileAttributesA = q3.a(bundle.getString(d4.COL_USERNAME), false);
        Bundle bundle2 = new Bundle();
        bundle2.putString("brandIconURL", wxaProfileAttributesA.f73079h);
        bundle2.putString("nickname", wxaProfileAttributesA.f73077f);
        bundle2.putString("appId", wxaProfileAttributesA.f73076e);
        bundle2.putInt("tradingGuaranteeFlag", wxaProfileAttributesA.f73082n);
        bundle2.putInt("showRelievedBuyFlag", wxaProfileAttributesA.f73083o);
        bundle2.putInt("showFinancialLicenseFlag", wxaProfileAttributesA.f73086r);
        bundle2.putString(d4.COL_USERNAME, bundle.getString(d4.COL_USERNAME));
        bundle2.putInt("wxaTradeCommentScore", wxaProfileAttributesA.f73094z);
        rVar.a(bundle2);
    }
}
