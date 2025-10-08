package com.tencent.mm.plugin.sns.ad.landingpage.helper.anim;

import android.animation.ObjectAnimator;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f153428d;

    public z(i0 i0Var) {
        this.f153428d = i0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$3");
        m2.j("AdLandingPageEggCardHelper", "tryPlayLongPressAnim, after delay", null);
        i0 i0Var = this.f153428d;
        View viewB = i0.b(i0Var);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewB, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper$3", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewB.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewB, "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper$3", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (!i0.i(i0Var)) {
            View viewM = i0.m(i0Var);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewM, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper$3", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewM.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewM, "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper$3", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewM2 = i0.m(i0Var);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList3);
        ie0.a.d(viewM2, arrayList3.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper$3", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewM2.setAlpha(((Float) arrayList3.get(0)).floatValue());
        ie0.a.f(viewM2, "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper$3", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(i0.b(i0Var), "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.addUpdateListener(new x(this));
        objectAnimatorOfFloat.addListener(new y(this));
        objectAnimatorOfFloat.setDuration(500L);
        objectAnimatorOfFloat.start();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$3");
    }
}
