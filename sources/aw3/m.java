package aw3;

import android.animation.ObjectAnimator;
import android.view.View;
import com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.g0;
import com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.i0;
import com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f10178d;

    public m(n nVar) {
        this.f10178d = nVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView$6$1");
        n nVar = this.f10178d;
        if (GLTwistRoateCardsView.h(nVar.f10179d) != null) {
            g0 g0Var = (g0) GLTwistRoateCardsView.h(nVar.f10179d);
            g0Var.getClass();
            SnsMethodCalculate.markStartTimeMs("onStartFlip", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$9");
            i0 i0Var = g0Var.f153371a;
            if (!i0.r(i0Var)) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(i0.b(i0Var), "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat.setDuration(500L);
                objectAnimatorOfFloat.start();
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(i0.h(i0Var), "alpha", i0.h(i0Var).getAlpha(), 0.0f);
                objectAnimatorOfFloat2.setDuration(300L);
                objectAnimatorOfFloat2.start();
            }
            if (!i0.i(i0Var)) {
                View viewM = i0.m(i0Var);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewM, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper$9", "onStartFlip", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewM.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewM, "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper$9", "onStartFlip", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(i0.m(i0Var), "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat3.setDuration(500L);
            objectAnimatorOfFloat3.start();
            View viewO = i0.c(i0Var).o();
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewO, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper$9", "onStartFlip", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewO.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewO, "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper$9", "onStartFlip", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            SnsMethodCalculate.markEndTimeMs("onStartFlip", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$9");
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView$6$1");
    }
}
