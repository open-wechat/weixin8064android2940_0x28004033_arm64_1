package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class f extends com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z2 {
    public final js3.b B;
    public com.tencent.mm.ui.widget.dialog.r3 C;

    public f(Context context, js3.b bVar, ViewGroup viewGroup) {
        super(context, bVar, viewGroup);
        this.B = bVar;
        SnsMethodCalculate.markStartTimeMs("appendClickExtInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingCouponCardBtnComp");
        try {
            vx3.h hVar = this.f155650t;
            if (hVar != null && bVar != null) {
                hVar.b("appId", bVar.f283920s1);
                this.f155650t.b("stockId", bVar.f283921t1);
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("appendClickExtInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingCouponCardBtnComp");
    }

    public static void e0(f fVar, Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingCouponCardBtnComp");
        fVar.getClass();
        SnsMethodCalculate.markStartTimeMs("responseTo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingCouponCardBtnComp");
        SnsMethodCalculate.markStartTimeMs("hideLoading", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingCouponCardBtnComp");
        try {
            com.tencent.mm.ui.widget.dialog.r3 r3Var = fVar.C;
            if (r3Var != null && r3Var.isShowing()) {
                fVar.C.dismiss();
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("hideLoading", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingCouponCardBtnComp");
        if (bundle != null) {
            if (com.tencent.mm.sdk.platformtools.c2.f(bundle, "call_ipc_result_key", 0) == 0) {
                fVar.g0(com.tencent.mm.sdk.platformtools.c2.f(bundle, "ret", -1), com.tencent.mm.sdk.platformtools.c2.k(bundle, "msg"));
            } else {
                fVar.g0(-1, "");
            }
        }
        SnsMethodCalculate.markEndTimeMs("responseTo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingCouponCardBtnComp");
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingCouponCardBtnComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z2
    public void S() {
        SnsMethodCalculate.markStartTimeMs("doBtnClick", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingCouponCardBtnComp");
        try {
            st3.a aVar = new st3.a();
            aVar.d(new e());
            aVar.c(new d(this));
            ut3.a aVarA = aVar.a();
            if (aVarA != null) {
                h0();
                ((vt3.b) aVarA).c(f0());
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("SnsAd.CouponCardBtnComp", "the ipc request object is null, please check the log to find the reason!", null);
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("doBtnClick", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingCouponCardBtnComp");
    }

    public final Bundle f0() {
        SnsMethodCalculate.markStartTimeMs("makeRequestParam", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingCouponCardBtnComp");
        js3.b bVar = this.B;
        if (bVar == null) {
            SnsMethodCalculate.markEndTimeMs("makeRequestParam", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingCouponCardBtnComp");
            return null;
        }
        Bundle bundle = new Bundle();
        if (!TextUtils.isEmpty(bVar.f283920s1)) {
            bundle.putString("COUPON_APP_ID", bVar.f283920s1);
        }
        if (!TextUtils.isEmpty(bVar.f283921t1)) {
            bundle.putString("COUPON_STOCK_ID", bVar.f283921t1);
        }
        if (!TextUtils.isEmpty(bVar.f315124d)) {
            bundle.putString("COMP_ID", bVar.f315124d);
        }
        nx3.n0 n0VarS = s();
        if (n0VarS != null) {
            String strN = n0VarS.n();
            if (TextUtils.isEmpty(strN)) {
                strN = n0VarS.o();
            }
            if (!TextUtils.isEmpty(strN)) {
                bundle.putString("UX_INFO", strN);
            }
        }
        SnsMethodCalculate.markEndTimeMs("makeRequestParam", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingCouponCardBtnComp");
        return bundle;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x014c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void g0(int r24, java.lang.String r25) {
        /*
            Method dump skipped, instructions count: 385
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.landingpage.component.comp.f.g0(int, java.lang.String):void");
    }

    public final void h0() {
        SnsMethodCalculate.markStartTimeMs("showLoading", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingCouponCardBtnComp");
        Context context = this.f155306d;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (!activity.isFinishing() && !activity.isDestroyed()) {
                if (this.C == null) {
                    this.C = ps3.a.h(context, R.string.j7l, null);
                }
                com.tencent.mm.ui.widget.dialog.r3 r3Var = this.C;
                if (r3Var != null && !r3Var.isShowing()) {
                    this.C.show();
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("showLoading", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingCouponCardBtnComp");
    }
}
