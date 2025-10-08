package com.tencent.mm.plugin.sns.ad.landingpage.helper.anim;

import android.animation.ObjectAnimator;
import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView;
import com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.rtmp.TXLiveConstants;
import java.util.ArrayList;
import java.util.Collections;
import nt0.kc;
import wq4.bw2;

/* loaded from: classes4.dex */
public class g implements aw3.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f153369a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i0 f153370b;

    public g(i0 i0Var, boolean z16) {
        this.f153370b = i0Var;
        this.f153369a = z16;
    }

    @Override // aw3.f0
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onStartFlip", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$12");
        i0 i0Var = this.f153370b;
        if (i0.a(i0Var).isFinishing()) {
            m2.e("AdLandingPageEggCardHelper", "tryPlayHugeDiskAnimation, onStartFlip finishing", null);
            SnsMethodCalculate.markEndTimeMs("onStartFlip", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$12");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("access$2100", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        i0Var.S(true);
        SnsMethodCalculate.markEndTimeMs("access$2100", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        boolean zR = i0.r(i0Var);
        boolean z16 = this.f153369a;
        if (!zR && !z16) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(i0.b(i0Var), "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(500L);
            objectAnimatorOfFloat.start();
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(i0.h(i0Var), "alpha", i0.h(i0Var).getAlpha(), 0.0f);
            objectAnimatorOfFloat2.setDuration(300L);
            objectAnimatorOfFloat2.start();
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(i0Var.f153396t, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat3.setDuration(500L);
            objectAnimatorOfFloat3.start();
        }
        if (!z16) {
            if (!i0.i(i0Var)) {
                View viewM = i0.m(i0Var);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewM, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper$12", "onStartFlip", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewM.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewM, "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper$12", "onStartFlip", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(i0.m(i0Var), "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat4.setDuration(500L);
            objectAnimatorOfFloat4.start();
        }
        View viewO = i0.c(i0Var).o();
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewO, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper$12", "onStartFlip", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewO.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewO, "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper$12", "onStartFlip", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        SnsMethodCalculate.markEndTimeMs("onStartFlip", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$12");
    }

    @Override // aw3.f0
    public void b() {
        SnsMethodCalculate.markStartTimeMs("onPrepareCard", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$12");
        i0 i0Var = this.f153370b;
        if (i0.a(i0Var).isFinishing()) {
            m2.e("AdLandingPageEggCardHelper", "tryPlayHugeDiskAnimation, onPrepareCard finishing", null);
            SnsMethodCalculate.markEndTimeMs("onPrepareCard", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$12");
            return;
        }
        h0 h0VarE = i0.e(i0Var);
        String str = h0VarE.f153373a;
        String strE0 = i0.c(i0Var).e0(h0VarE.f153373a, h0VarE.f153374b);
        m2.j("AdLandingPageEggCardHelper", "tryPlayHugeDiskAnimation, onPrepareCard, cardInfo=" + h0VarE + ", displayId=" + strE0 + ", cardId=" + str + ", isPreview=" + i0Var.E() + ", isSendEggCardIdReq=" + i0.l(i0Var), null);
        String strI = i0.a(i0Var).r7().i();
        if (!i0Var.E() && i0.l(i0Var)) {
            rr3.b0.n(strI, strE0, i0.o(i0Var));
        } else if (i0Var.E() && !TextUtils.isEmpty(strE0) && !strE0.equals(str)) {
            m2.e("AdLandingPageEggCardHelper", "onPrepareCard, previewMode, err cardId, select default", null);
            bw2 bw2Var = new bw2();
            bw2Var.f395946d = strE0;
            bw2Var.f395947e = kc.e();
            rr3.b0.l(bw2Var);
        }
        if (i0.p(i0Var) != null) {
            i0.p(i0Var).P();
            i0.p(i0Var).Q();
            i0.p(i0Var).S(strE0);
        }
        try {
            if (TextUtils.isEmpty(str)) {
                TwistCoverView.g(i0.a(i0Var).r7(), 2);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1572, 8);
            } else {
                TwistCoverView.g(i0.a(i0Var).r7(), 1);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1572, 7);
            }
        } catch (Throwable th6) {
            m2.e("AdLandingPageEggCardHelper", "tryPlayHugeDiskAnimation report exp=" + th6.toString(), null);
        }
        i0.g(i0Var, com.tencent.mm.plugin.sns.ad.landingpage.component.comp.b0.P(i0.c(i0Var).X()));
        if (i0.f(i0Var) != null) {
            i0Var.N.setAnimCardView(i0.f(i0Var));
            View viewF = i0.f(i0Var);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList);
            ie0.a.d(viewF, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper$12", "onPrepareCard", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewF.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(viewF, "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper$12", "onPrepareCard", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        } else {
            m2.e("AdLandingPageEggCardHelper", "tryPlayHugeDiskAnimation, eggCardAnimView==null", null);
        }
        SnsMethodCalculate.markEndTimeMs("onPrepareCard", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$12");
    }

    @Override // aw3.f0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onEndFlip", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$12");
        i0 i0Var = this.f153370b;
        if (i0.a(i0Var).isFinishing()) {
            m2.e("AdLandingPageEggCardHelper", "tryPlayHugeDiskAnimation, onEndFlip finishing", null);
            SnsMethodCalculate.markEndTimeMs("onEndFlip", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$12");
            return;
        }
        if (i0.a(i0Var).isSupportNavigationSwipeBack()) {
            i0.a(i0Var).getSwipeBackLayout().setEnableGesture(true);
        }
        i0.a(i0Var).T7();
        i0.a(i0Var).W7();
        i0Var.N.setVisibility(8);
        if (i0.c(i0Var) != null) {
            i0.c(i0Var).N();
            if (i0.f(i0Var) != null) {
                View viewF = i0.f(i0Var);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Float.valueOf(1.0f));
                Collections.reverse(arrayList);
                ie0.a.d(viewF, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper$12", "onEndFlip", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                viewF.setAlpha(((Float) arrayList.get(0)).floatValue());
                ie0.a.f(viewF, "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper$12", "onEndFlip", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
            View viewP = com.tencent.mm.plugin.sns.ad.landingpage.component.comp.b0.P(i0.c(i0Var).X());
            if (viewP != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(Float.valueOf(1.0f));
                Collections.reverse(arrayList2);
                ie0.a.d(viewP, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper$12", "onEndFlip", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                viewP.setAlpha(((Float) arrayList2.get(0)).floatValue());
                ie0.a.f(viewP, "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper$12", "onEndFlip", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
            if (i0.p(i0Var) != null) {
                i0.p(i0Var).U(true, true, new f(this));
            }
            if (i0.c(i0Var).d0()) {
                SnsMethodCalculate.markStartTimeMs("access$1900", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
                boolean zR = i0Var.R();
                SnsMethodCalculate.markEndTimeMs("access$1900", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
                SnsMethodCalculate.markStartTimeMs("access$2600", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
                SnsMethodCalculate.markStartTimeMs("checkShowPickToast", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
                if (i0Var.D()) {
                    boolean zC = i0Var.C();
                    m2.j("AdLandingPageEggCardHelper", "checkShowPickToast, isUnPickedChanged=" + zR + ", isAllPicked=" + zC + ", hasSendReq=" + i0Var.P + ", source=" + i0Var.A, null);
                    if (!zR && !zC && !i0Var.E() && i0Var.P) {
                        SnsMethodCalculate.markStartTimeMs("showContinuePickToast", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
                        try {
                            i0Var.x();
                            m2.j("AdLandingPageEggCardHelper", "showContinuePickToast", null);
                            SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = i0Var.f153377a;
                            int i16 = c4.f198366n;
                            b4 b4Var = new b4(snsAdNativeLandingPagesUI);
                            b4Var.f198353c = snsAdNativeLandingPagesUI.getString(R.string.m6n);
                            i0Var.K = b4Var.c();
                        } catch (Exception e16) {
                            m2.e("AdLandingPageEggCardHelper", "showContinuePickToast, exp=" + e16, null);
                        }
                        SnsMethodCalculate.markEndTimeMs("showContinuePickToast", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(TXLiveConstants.PLAY_WARNING_VIDEO_TIMESTAMP_ROLLBACK, 13);
                    }
                    SnsMethodCalculate.markEndTimeMs("checkShowPickToast", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
                } else {
                    m2.s("AdLandingPageEggCardHelper", "checkShowPickToast, exp disabled", null);
                    SnsMethodCalculate.markEndTimeMs("checkShowPickToast", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
                }
                SnsMethodCalculate.markEndTimeMs("access$2600", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
                i0.c(i0Var).j0();
                i0Var.L(false, false);
            }
            i0.c(i0Var).O();
            i0.j(i0Var);
            i0.k(i0Var);
        }
        SnsMethodCalculate.markEndTimeMs("onEndFlip", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$12");
    }
}
