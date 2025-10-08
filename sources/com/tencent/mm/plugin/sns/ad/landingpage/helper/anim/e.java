package com.tencent.mm.plugin.sns.ad.landingpage.helper.anim;

import android.animation.ObjectAnimator;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent;
import com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.rtmp.TXLiveConstants;
import java.util.ArrayList;
import java.util.Collections;
import nt0.kc;
import wq4.bw2;

/* loaded from: classes4.dex */
public class e implements aw3.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f153362a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i0 f153363b;

    public e(i0 i0Var, boolean z16) {
        this.f153363b = i0Var;
        this.f153362a = z16;
    }

    public void a() {
        SnsMethodCalculate.markStartTimeMs("onEggCardEndFlip", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$11");
        i0 i0Var = this.f153363b;
        if (i0.a(i0Var).isFinishing()) {
            m2.e("AdLandingPageEggCardHelper", "tryPlayFlyingFlipAnimation, onEggCardEndFlip finishing", null);
            SnsMethodCalculate.markEndTimeMs("onEggCardEndFlip", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$11");
            return;
        }
        if (i0.a(i0Var).isSupportNavigationSwipeBack()) {
            i0.a(i0Var).getSwipeBackLayout().setEnableGesture(true);
        }
        i0.a(i0Var).T7();
        i0.a(i0Var).W7();
        if (i0.c(i0Var) != null) {
            i0.c(i0Var).N();
            if (i0.f(i0Var) != null) {
                View viewF = i0.f(i0Var);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Float.valueOf(1.0f));
                Collections.reverse(arrayList);
                ie0.a.d(viewF, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper$11", "onEggCardEndFlip", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                viewF.setAlpha(((Float) arrayList.get(0)).floatValue());
                ie0.a.f(viewF, "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper$11", "onEggCardEndFlip", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
            View viewP = com.tencent.mm.plugin.sns.ad.landingpage.component.comp.b0.P(i0.c(i0Var).X());
            if (viewP != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(Float.valueOf(1.0f));
                Collections.reverse(arrayList2);
                ie0.a.d(viewP, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper$11", "onEggCardEndFlip", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                viewP.setAlpha(((Float) arrayList2.get(0)).floatValue());
                ie0.a.f(viewP, "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper$11", "onEggCardEndFlip", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
            if (i0.q(i0Var) != null) {
                i0.q(i0Var).P(true, true);
            }
            int pickStatus = i0Var.O.getPickStatus();
            if (pickStatus == 0 || pickStatus == 3) {
                com.tencent.mm.plugin.sns.ad.landingpage.component.comp.b0 b0VarC = i0.c(i0Var);
                b0VarC.getClass();
                SnsMethodCalculate.markStartTimeMs("showBackgroundViewAlphaAnim", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
                ImageView imageView = b0VarC.f153032z;
                if (imageView == null) {
                    SnsMethodCalculate.markEndTimeMs("showBackgroundViewAlphaAnim", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
                } else {
                    ObjectAnimator objectAnimatorB = m0.f153407a.b(imageView, new n0(0.17f, 0.17f, 0.64f, 1.0f, 300L), imageView.getAlpha(), 1.0f);
                    if (objectAnimatorB != null) {
                        objectAnimatorB.start();
                    }
                    SnsMethodCalculate.markEndTimeMs("showBackgroundViewAlphaAnim", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
                }
            }
            i0.c(i0Var).h0(true, true, pickStatus);
            if (i0.p(i0Var) != null) {
                i0.p(i0Var).U(true, true, new d(this));
            }
            if (i0.c(i0Var).d0()) {
                SnsMethodCalculate.markStartTimeMs("access$1900", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
                boolean zR = i0Var.R();
                SnsMethodCalculate.markEndTimeMs("access$1900", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
                SnsMethodCalculate.markStartTimeMs("access$2200", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
                SnsMethodCalculate.markStartTimeMs("checkShowFlyingFlipContinuePickToast", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
                try {
                } catch (Exception e16) {
                    m2.e("AdLandingPageEggCardHelper", "showFlyingFlipContinuePickToast, exp=" + e16, null);
                }
                if (i0Var.D()) {
                    if (!zR && !i0Var.E() && i0Var.P && i0Var.E != -1) {
                        i0Var.x();
                        m2.j("AdLandingPageEggCardHelper", "showFlyingFlipContinuePickToast", null);
                        js3.f fVar = (js3.f) i0Var.f153383g.m();
                        String str = fVar.f283956J;
                        com.tencent.mm.plugin.sns.ad.landingpage.component.comp.b0 b0Var = i0Var.f153383g;
                        b0Var.getClass();
                        SnsMethodCalculate.markStartTimeMs("getHBCardComp", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
                        AdLandingHBCardComponent adLandingHBCardComponent = b0Var.C;
                        SnsMethodCalculate.markEndTimeMs("getHBCardComp", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
                        if (adLandingHBCardComponent != null) {
                            SnsMethodCalculate.markStartTimeMs("getSubCardType", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
                            int i16 = adLandingHBCardComponent.f153007w;
                            SnsMethodCalculate.markEndTimeMs("getSubCardType", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
                            if (i16 == 2) {
                                str = fVar.K;
                            }
                        }
                        if (!x8.K0(str)) {
                            SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = i0Var.f153377a;
                            int i17 = c4.f198366n;
                            b4 b4Var = new b4(snsAdNativeLandingPagesUI);
                            b4Var.f198353c = str;
                            i0Var.K = b4Var.c();
                        }
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(TXLiveConstants.PLAY_WARNING_VIDEO_TIMESTAMP_ROLLBACK, 17);
                    }
                    SnsMethodCalculate.markEndTimeMs("checkShowFlyingFlipContinuePickToast", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
                    SnsMethodCalculate.markEndTimeMs("access$2200", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
                    i0.c(i0Var).j0();
                    i0Var.L(false, false);
                } else {
                    m2.s("AdLandingPageEggCardHelper", "showFlyingFlipContinuePickToast, exp disabled", null);
                    SnsMethodCalculate.markEndTimeMs("checkShowFlyingFlipContinuePickToast", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
                    SnsMethodCalculate.markEndTimeMs("access$2200", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
                    i0.c(i0Var).j0();
                    i0Var.L(false, false);
                }
            }
            i0.c(i0Var).O();
            i0.j(i0Var);
            i0.k(i0Var);
        }
        SnsMethodCalculate.markEndTimeMs("onEggCardEndFlip", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$11");
    }

    public void b() {
        SnsMethodCalculate.markStartTimeMs("onEggCardStartFlip", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$11");
        i0 i0Var = this.f153363b;
        if (i0.a(i0Var).isFinishing()) {
            m2.e("AdLandingPageEggCardHelper", "tryPlayFlyingFlipAnimation, onEggCardStartFlip finishing", null);
            SnsMethodCalculate.markEndTimeMs("onEggCardStartFlip", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$11");
            return;
        }
        i0Var.O.setVisibility(8);
        View viewO = i0.c(i0Var).o();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewO, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper$11", "onEggCardStartFlip", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewO.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewO, "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper$11", "onEggCardStartFlip", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        SnsMethodCalculate.markEndTimeMs("onEggCardStartFlip", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$11");
    }

    public void c() {
        SnsMethodCalculate.markStartTimeMs("onFlyingStart", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$11");
        i0 i0Var = this.f153363b;
        if (i0.a(i0Var).isFinishing()) {
            m2.e("AdLandingPageEggCardHelper", "tryPlayFlyingFlipAnimation, onFlyingStart finishing", null);
            SnsMethodCalculate.markEndTimeMs("onFlyingStart", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$11");
            return;
        }
        boolean zR = i0.r(i0Var);
        boolean z16 = this.f153362a;
        if (!zR && !z16) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(i0.b(i0Var), "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(1700L);
            objectAnimatorOfFloat.start();
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(i0.h(i0Var), "alpha", i0.h(i0Var).getAlpha(), 0.0f);
            objectAnimatorOfFloat2.setDuration(1700L);
            objectAnimatorOfFloat2.start();
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(i0Var.f153396t, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat3.setDuration(1700L);
            objectAnimatorOfFloat3.start();
            objectAnimatorOfFloat.addListener(new c(this));
        }
        if (!z16) {
            if (!i0.i(i0Var)) {
                View viewM = i0.m(i0Var);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewM, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper$11", "onFlyingStart", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewM.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewM, "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper$11", "onFlyingStart", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(i0.m(i0Var), "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat4.setDuration(1700L);
            objectAnimatorOfFloat4.start();
        }
        SnsMethodCalculate.markEndTimeMs("onFlyingStart", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$11");
    }

    public void d() {
        i0 i0Var = this.f153363b;
        SnsMethodCalculate.markStartTimeMs("onPrepareCard", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$11");
        try {
        } catch (Throwable th6) {
            m2.e("AdLandingPageEggCardHelper", "tryPlayFlyingFlipAnimation, exp=" + th6.toString(), null);
        }
        if (i0.a(i0Var).isFinishing()) {
            m2.e("AdLandingPageEggCardHelper", "tryPlayFlyingFlipAnimation, onPrepareCard finishing", null);
            SnsMethodCalculate.markEndTimeMs("onPrepareCard", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$11");
            return;
        }
        h0 h0VarE = i0.e(i0Var);
        String str = h0VarE.f153373a;
        String strE0 = i0.c(i0Var).e0(h0VarE.f153373a, h0VarE.f153374b);
        m2.j("AdLandingPageEggCardHelper", "tryPlayFlyingFlipAnimation, onPrepareCard, cardInfo=" + h0VarE + ", displayId=" + strE0 + ", cardId=" + str + ", isPreview=" + i0Var.E() + ", isSendEggCardIdReq=" + i0.l(i0Var), null);
        String strI = i0.a(i0Var).r7().i();
        SnsMethodCalculate.markStartTimeMs("access$2500", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        bw2 bw2Var = i0Var.f153376J;
        SnsMethodCalculate.markEndTimeMs("access$2500", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        if (bw2Var != null) {
            SnsMethodCalculate.markStartTimeMs("access$2500", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
            bw2 bw2Var2 = i0Var.f153376J;
            SnsMethodCalculate.markEndTimeMs("access$2500", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
            rr3.b0.l(bw2Var2);
        }
        if (!i0Var.E() && i0.l(i0Var)) {
            if (i0.p(i0Var) != null) {
                m2.j("AdLandingPageEggCardHelper", "onPrepareCard, tryInitRandomCardInfo", null);
                i0.p(i0Var).V(strI);
            }
            rr3.b0.n(strI, strE0, i0.o(i0Var));
        } else if (i0Var.E() && !TextUtils.isEmpty(strE0) && !strE0.equals(str)) {
            m2.e("AdLandingPageEggCardHelper", "onPrepareCard, previewMode, err cardId, select default", null);
            bw2 bw2Var3 = new bw2();
            bw2Var3.f395946d = strE0;
            bw2Var3.f395947e = kc.e();
            rr3.b0.l(bw2Var3);
        }
        if (i0.p(i0Var) != null) {
            i0.p(i0Var).P();
            i0.p(i0Var).Q();
            i0.p(i0Var).S(strE0);
        }
        if (TextUtils.isEmpty(str)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(TXLiveConstants.PLAY_WARNING_VIDEO_TIMESTAMP_ROLLBACK, 18);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(TXLiveConstants.PLAY_WARNING_VIDEO_TIMESTAMP_ROLLBACK, 19);
        }
        SnsMethodCalculate.markStartTimeMs("access$1800", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        Pair pairW = i0Var.w();
        SnsMethodCalculate.markEndTimeMs("access$1800", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        if (i0.q(i0Var) != null && pairW != null) {
            i0.q(i0Var).N((Integer) pairW.first, (String) pairW.second);
            Object obj = pairW.first;
            if (obj != null) {
                i0Var.O.setPickStatus(((Integer) obj).intValue());
            }
        }
        i0.g(i0Var, com.tencent.mm.plugin.sns.ad.landingpage.component.comp.b0.P(i0.c(i0Var).X()));
        if (i0.f(i0Var) != null) {
            i0Var.O.setAnimCardView(i0.f(i0Var));
            View viewF = i0.f(i0Var);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList);
            ie0.a.d(viewF, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper$11", "onPrepareCard", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewF.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(viewF, "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper$11", "onPrepareCard", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        } else {
            m2.e("AdLandingPageEggCardHelper", "tryPlayFlyingFlipAnimation, eggCardAnimView==null", null);
        }
        SnsMethodCalculate.markEndTimeMs("onPrepareCard", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$11");
    }
}
