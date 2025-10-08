package com.tencent.mm.plugin.sns.ad.landingpage.helper.anim;

import android.util.Pair;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f153356d;

    public b(i0 i0Var) {
        this.f153356d = i0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$10");
        i0 i0Var = this.f153356d;
        i0.a(i0Var).T7();
        i0.a(i0Var).W7();
        if (i0.c(i0Var) != null) {
            i0.c(i0Var).N();
            SnsMethodCalculate.markStartTimeMs("access$1800", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
            Pair pairW = i0Var.w();
            SnsMethodCalculate.markEndTimeMs("access$1800", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
            if (i0.q(i0Var) != null && pairW != null) {
                i0.q(i0Var).N((Integer) pairW.first, (String) pairW.second);
            }
            if (i0.q(i0Var) != null) {
                i0.q(i0Var).P(true, true);
            }
            if (i0.p(i0Var) != null) {
                i0.p(i0Var).U(true, true, new a(this));
            }
            if (i0.c(i0Var).d0()) {
                SnsMethodCalculate.markStartTimeMs("access$1900", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
                i0Var.R();
                SnsMethodCalculate.markEndTimeMs("access$1900", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
                i0.c(i0Var).j0();
                i0Var.L(false, false);
            }
            i0.c(i0Var).O();
            i0.j(i0Var);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$10");
    }
}
