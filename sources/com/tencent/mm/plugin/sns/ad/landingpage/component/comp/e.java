package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.ne3;

/* loaded from: classes4.dex */
public class e implements tt3.b, com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public ut3.b f153058d;

    @Override // tt3.b
    public Bundle a(ut3.b bVar, Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onServerCall", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingCouponCardBtnComp$CouponRemoteCall");
        try {
            String strK = com.tencent.mm.sdk.platformtools.c2.k(bundle, "COUPON_APP_ID");
            String strK2 = com.tencent.mm.sdk.platformtools.c2.k(bundle, "COUPON_STOCK_ID");
            String strK3 = com.tencent.mm.sdk.platformtools.c2.k(bundle, "COMP_ID");
            String strK4 = com.tencent.mm.sdk.platformtools.c2.k(bundle, "UX_INFO");
            this.f153058d = bVar;
            System.currentTimeMillis();
            rg0.j1.d().a(4743, this);
            rg0.j1.d().g(new ot3.p(strK, strK2, strK4, strK3));
            System.currentTimeMillis();
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAd.CouponCardBtnComp", "CouponRemoteCall::onServerCall has something invalid!", null);
        }
        SnsMethodCalculate.markEndTimeMs("onServerCall", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingCouponCardBtnComp$CouponRemoteCall");
        return null;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        SnsMethodCalculate.markStartTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingCouponCardBtnComp$CouponRemoteCall");
        try {
            Bundle bundle = new Bundle();
            rg0.j1.d().s(4743, this);
            if (i16 == 0 && i17 == 0 && (n1Var instanceof ot3.p)) {
                ne3 ne3Var = (ne3) ((ot3.p) n1Var).L();
                if (ne3Var != null) {
                    bundle.putInt("ret", ne3Var.f405609d);
                    if (!TextUtils.isEmpty(ne3Var.f405610e)) {
                        bundle.putString("msg", ne3Var.f405610e);
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("SnsAd.CouponCardBtnComp", "CouponRemoteCall::onSceneEnd, the response is null!!!!", null);
                    bundle.putInt("call_ipc_result_key", -1);
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("SnsAd.CouponCardBtnComp", "CouponRemoteCall::onSceneEnd is return error errType is " + i16 + ", the error code is " + i17, null);
                bundle.putInt("call_ipc_result_key", -1);
            }
            ut3.b bVar = this.f153058d;
            if (bVar != null) {
                ((vt3.b) bVar).e(bundle);
            }
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAd.CouponCardBtnComp", "CouponRemoteCall::onSceneEnd has something invalid!", null);
        }
        SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingCouponCardBtnComp$CouponRemoteCall");
    }
}
