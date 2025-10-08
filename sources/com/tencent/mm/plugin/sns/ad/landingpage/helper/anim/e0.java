package com.tencent.mm.plugin.sns.ad.landingpage.helper.anim;

import android.animation.ObjectAnimator;
import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class e0 implements wv3.q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f153364a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i0 f153365b;

    public e0(i0 i0Var, boolean z16) {
        this.f153365b = i0Var;
        this.f153364a = z16;
    }

    public void a() {
        SnsMethodCalculate.markStartTimeMs("onEndFlip", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$7");
        i0 i0Var = this.f153365b;
        ShakeCardAnimView shakeCardAnimViewS = i0.s(i0Var);
        shakeCardAnimViewS.getClass();
        SnsMethodCalculate.markStartTimeMs("isPAGAniming", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
        boolean z16 = shakeCardAnimViewS.f154040m;
        SnsMethodCalculate.markEndTimeMs("isPAGAniming", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
        m2.j("AdLandingPageEggCardHelper", "onEndFlip, isPagAniming=" + z16, null);
        if (i0.a(i0Var).isSupportNavigationSwipeBack()) {
            i0.a(i0Var).getSwipeBackLayout().setEnableGesture(true);
        }
        if (!i0.i(i0Var)) {
            View viewM = i0.m(i0Var);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewM, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper$7", "onEndFlip", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewM.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewM, "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper$7", "onEndFlip", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        boolean z17 = this.f153364a;
        if (!z17) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(i0.m(i0Var), "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(500L);
            objectAnimatorOfFloat.start();
        }
        if (z17) {
            i0.s(i0Var).setVisibility(8);
        } else {
            i0.a(i0Var).T7();
            i0.a(i0Var).W7();
            if (!z16) {
                i0.s(i0Var).setVisibility(8);
            }
        }
        if (i0.c(i0Var) != null) {
            i0.c(i0Var).N();
            if (i0.c(i0Var).c0()) {
                i0.c(i0Var).f0(true);
                i0.c(i0Var).i0();
                i0.d(i0Var).removeCallbacksAndMessages(null);
                com.tencent.mm.plugin.sns.ad.landingpage.component.comp.b0 b0VarC = i0.c(i0Var);
                b0VarC.getClass();
                SnsMethodCalculate.markStartTimeMs("isShowDoubleHBCard", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
                boolean z18 = b0VarC.B;
                SnsMethodCalculate.markEndTimeMs("isShowDoubleHBCard", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
                if (z18) {
                    i0.d(i0Var).sendEmptyMessageDelayed(3, 7000L);
                } else {
                    i0.d(i0Var).sendEmptyMessageDelayed(1, 3000L);
                }
            } else {
                i0Var.L(true, true);
            }
            i0.c(i0Var).O();
        }
        SnsMethodCalculate.markEndTimeMs("onEndFlip", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$7");
    }

    public void b() {
        SnsMethodCalculate.markStartTimeMs("onPrepareCard", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$7");
        i0 i0Var = this.f153365b;
        h0 h0VarE = i0.e(i0Var);
        String str = h0VarE.f153373a;
        StringBuilder sb6 = new StringBuilder("onPrepareCard, shakeCardId=");
        sb6.append(str);
        sb6.append(", ext=");
        String str2 = h0VarE.f153374b;
        sb6.append(str2);
        m2.j("AdLandingPageEggCardHelper", sb6.toString(), null);
        try {
            boolean zIsEmpty = TextUtils.isEmpty(str);
            boolean z16 = this.f153364a;
            if (zIsEmpty) {
                wv3.m.a(i0.a(i0Var).r7(), 2, z16);
                if (z16) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1572, 14);
                } else {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1572, 6);
                }
            } else {
                wv3.m.a(i0.a(i0Var).r7(), 1, z16);
                if (z16) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1572, 13);
                } else {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1572, 5);
                }
            }
        } catch (Throwable th6) {
            m2.e("AdLandingPageEggCardHelper", "shake report exp=" + th6.toString(), null);
        }
        if (i0.c(i0Var) != null) {
            i0.c(i0Var).e0(str, str2);
            i0.g(i0Var, com.tencent.mm.plugin.sns.ad.landingpage.component.comp.b0.P(i0.c(i0Var).X()));
            m2.j("AdLandingPageEggCardHelper", "findAnimCardView, view=" + i0.f(i0Var), null);
            if (i0.f(i0Var) != null) {
                View viewF = i0.f(i0Var);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Float.valueOf(0.0f));
                Collections.reverse(arrayList);
                ie0.a.d(viewF, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper$7", "onPrepareCard", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                viewF.setAlpha(((Float) arrayList.get(0)).floatValue());
                ie0.a.f(viewF, "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper$7", "onPrepareCard", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                i0.s(i0Var).setAnimCardView(i0.f(i0Var));
            } else {
                m2.e("AdLandingPageEggCardHelper", "mShakeCardAnimView==null", null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onPrepareCard", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$7");
    }
}
