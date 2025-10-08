package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import android.view.ViewPropertyAnimator;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class g00 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f126407d;

    /* renamed from: e */
    public final /* synthetic */ h00 f126408e;

    /* renamed from: f */
    public final /* synthetic */ View f126409f;

    /* renamed from: g */
    public final /* synthetic */ BaseFinderFeed f126410g;

    /* renamed from: h */
    public final /* synthetic */ boolean f126411h;

    public g00(View view, h00 h00Var, View view2, BaseFinderFeed baseFinderFeed, boolean z16) {
        this.f126407d = view;
        this.f126408e = h00Var;
        this.f126409f = view2;
        this.f126410g = baseFinderFeed;
        this.f126411h = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator viewPropertyAnimatorScaleX;
        ViewPropertyAnimator viewPropertyAnimatorScaleY;
        ViewPropertyAnimator duration;
        View view = this.f126407d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfReadClickGuideUIC$checkShowClickSelfReadTips$1$1$2", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfReadClickGuideUIC$checkShowClickSelfReadTips$1$1$2", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f126409f;
        h00 h00Var = this.f126408e;
        h00Var.getClass();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfReadClickGuideUIC", "animShowTipsView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfReadClickGuideUIC", "animShowTipsView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setScaleX(0.5f);
        view2.setScaleY(0.5f);
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
        if (viewPropertyAnimatorAnimate != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(1.0f)) != null && (viewPropertyAnimatorScaleX = viewPropertyAnimatorAlpha.scaleX(1.0f)) != null && (viewPropertyAnimatorScaleY = viewPropertyAnimatorScaleX.scaleY(1.0f)) != null && (duration = viewPropertyAnimatorScaleY.setDuration(500L)) != null) {
            duration.start();
        }
        String str = h00Var.f126506d;
        StringBuilder sb6 = new StringBuilder("realShowTips, feedId: ");
        BaseFinderFeed baseFinderFeed = this.f126410g;
        sb6.append(baseFinderFeed.getItemId());
        sb6.append(", fromPayLoad: ");
        boolean z16 = this.f126411h;
        sb6.append(z16);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        this.f126407d.postDelayed(new f00(h00Var, baseFinderFeed, z16, this.f126409f), 5000L);
    }
}
