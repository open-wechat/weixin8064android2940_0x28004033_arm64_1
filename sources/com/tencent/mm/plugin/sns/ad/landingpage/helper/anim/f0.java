package com.tencent.mm.plugin.sns.ad.landingpage.helper.anim;

import android.animation.ObjectAnimator;
import android.view.View;
import com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class f0 implements aw3.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f153367a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i0 f153368b;

    public f0(i0 i0Var, boolean z16) {
        this.f153368b = i0Var;
        this.f153367a = z16;
    }

    @Override // aw3.f0
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onStartFlip", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$8");
        i0 i0Var = this.f153368b;
        boolean zR = i0.r(i0Var);
        boolean z16 = this.f153367a;
        if (!zR && !z16) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(i0.b(i0Var), "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(500L);
            objectAnimatorOfFloat.start();
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(i0.h(i0Var), "alpha", i0.h(i0Var).getAlpha(), 0.0f);
            objectAnimatorOfFloat2.setDuration(300L);
            objectAnimatorOfFloat2.start();
        }
        if (!z16) {
            if (!i0.i(i0Var)) {
                View viewM = i0.m(i0Var);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewM, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper$8", "onStartFlip", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewM.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewM, "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper$8", "onStartFlip", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(i0.m(i0Var), "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat3.setDuration(500L);
            objectAnimatorOfFloat3.start();
        }
        View viewO = i0.c(i0Var).o();
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewO, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper$8", "onStartFlip", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewO.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewO, "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper$8", "onStartFlip", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        SnsMethodCalculate.markEndTimeMs("onStartFlip", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$8");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0031  */
    @Override // aw3.f0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b() {
        /*
            Method dump skipped, instructions count: 281
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.f0.b():void");
    }

    @Override // aw3.f0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onEndFlip", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$8");
        i0 i0Var = this.f153368b;
        if (i0.a(i0Var).isSupportNavigationSwipeBack()) {
            i0.a(i0Var).getSwipeBackLayout().setEnableGesture(true);
        }
        i0.a(i0Var).T7();
        i0.a(i0Var).W7();
        SnsMethodCalculate.markStartTimeMs("access$1500", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        TwistRoateCardsView twistRoateCardsView = i0Var.f153378b;
        SnsMethodCalculate.markEndTimeMs("access$1500", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        twistRoateCardsView.setVisibility(8);
        if (i0.c(i0Var) != null) {
            i0.c(i0Var).N();
            if (i0.c(i0Var).c0()) {
                i0.c(i0Var).f0(true);
                i0.c(i0Var).i0();
                i0.d(i0Var).removeCallbacksAndMessages(null);
                com.tencent.mm.plugin.sns.ad.landingpage.component.comp.b0 b0VarC = i0.c(i0Var);
                b0VarC.getClass();
                SnsMethodCalculate.markStartTimeMs("isShowDoubleHBCard", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
                boolean z16 = b0VarC.B;
                SnsMethodCalculate.markEndTimeMs("isShowDoubleHBCard", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
                if (z16) {
                    i0.d(i0Var).sendEmptyMessageDelayed(3, 7000L);
                } else {
                    i0.d(i0Var).sendEmptyMessageDelayed(1, 3000L);
                }
            } else {
                i0Var.L(true, true);
            }
            i0.c(i0Var).O();
        }
        SnsMethodCalculate.markEndTimeMs("onEndFlip", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$8");
    }
}
