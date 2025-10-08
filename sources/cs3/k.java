package cs3;

import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class k extends bs3.d {
    @Override // bs3.d
    public void c(bs3.b env, JSONObject data) {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.DrawCoupon");
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        String strOptString = data.optString("couponAppId", "");
        String strOptString2 = data.optString("couponStockId", "");
        String strOptString3 = data.optString("compId", "");
        String strA = fs3.h.a(env.b());
        if (!(strOptString == null || wk5.n0.K(strOptString))) {
            if (!(strOptString2 == null || wk5.n0.K(strOptString2))) {
                if (f()) {
                    kotlin.jvm.internal.o.d(strOptString);
                    kotlin.jvm.internal.o.d(strOptString2);
                    kotlin.jvm.internal.o.d(strOptString3);
                    p(strOptString, strOptString2, strOptString3, strA, new h(this));
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putString("COUPON_APP_ID", strOptString);
                    bundle.putString("COUPON_STOCK_ID", strOptString2);
                    bundle.putString("COMP_ID", strOptString3);
                    bundle.putString("UX_INFO", strA);
                    i(bundle);
                }
                SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.DrawCoupon");
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.DrawCoupon", "the input param is invalid!", null);
        b(g("app id or stock id is null!"));
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.DrawCoupon");
    }

    @Override // bs3.d
    public void n(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onClientRun", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.DrawCoupon");
        int iF = com.tencent.mm.sdk.platformtools.c2.f(bundle, "error", -1);
        int iF2 = com.tencent.mm.sdk.platformtools.c2.f(bundle, "ret", -1);
        String strK = com.tencent.mm.sdk.platformtools.c2.k(bundle, "msg");
        if (strK == null) {
            strK = "";
        }
        com.tencent.mm.sdk.platformtools.m2.j("SnsAdJs.DrawCoupon", "responseTo the msg is " + strK + ", the ret is " + iF2, null);
        q(iF, iF2, strK);
        SnsMethodCalculate.markEndTimeMs("onClientRun", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.DrawCoupon");
    }

    @Override // bs3.d
    public Bundle o(ut3.b bVar, Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onServerRun", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.DrawCoupon");
        String strK = com.tencent.mm.sdk.platformtools.c2.k(bundle, "COUPON_APP_ID");
        String strK2 = com.tencent.mm.sdk.platformtools.c2.k(bundle, "COUPON_STOCK_ID");
        String strK3 = com.tencent.mm.sdk.platformtools.c2.k(bundle, "COMP_ID");
        String strK4 = com.tencent.mm.sdk.platformtools.c2.k(bundle, "UX_INFO");
        kotlin.jvm.internal.o.d(strK);
        kotlin.jvm.internal.o.d(strK2);
        kotlin.jvm.internal.o.d(strK3);
        kotlin.jvm.internal.o.d(strK4);
        p(strK, strK2, strK3, strK4, new j(bVar));
        SnsMethodCalculate.markEndTimeMs("onServerRun", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.DrawCoupon");
        return null;
    }

    public final void p(String str, String str2, String str3, String str4, di5.q qVar) {
        SnsMethodCalculate.markStartTimeMs("draw", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.DrawCoupon");
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        s1VarD.a(4743, new i(qVar));
        s1VarD.g(new ot3.p(str, str2, str4, str3));
        SnsMethodCalculate.markEndTimeMs("draw", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.DrawCoupon");
    }

    public final void q(int i16, int i17, String str) {
        SnsMethodCalculate.markStartTimeMs("toJs", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.DrawCoupon");
        if (i16 == 0) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("promptCode", i17);
            jSONObject.put("promptMsg", str);
            m(jSONObject);
            b(jSONObject);
        } else {
            b(bs3.d.k(this, 600000, "fail: draw coupon error", null, 4, null));
        }
        SnsMethodCalculate.markEndTimeMs("toJs", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.DrawCoupon");
    }
}
