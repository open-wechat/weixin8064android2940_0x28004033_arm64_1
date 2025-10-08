package com.tencent.mm.plugin.finder.viewmodel.component;

import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class nd implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f127194d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderFeedMegaVideoBtnAnimUIC f127195e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f127196f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f127197g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f127198h;

    public nd(View view, FinderFeedMegaVideoBtnAnimUIC finderFeedMegaVideoBtnAnimUIC, View view2, int i16, int i17) {
        this.f127194d = view;
        this.f127195e = finderFeedMegaVideoBtnAnimUIC;
        this.f127196f = view2;
        this.f127197g = i16;
        this.f127198h = i17;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator anim) {
        kotlin.jvm.internal.o.g(anim, "anim");
        float animatedFraction = anim.getAnimatedFraction();
        View view = this.f127194d;
        float width = view.getWidth();
        int width2 = view.getWidth();
        FinderFeedMegaVideoBtnAnimUIC finderFeedMegaVideoBtnAnimUIC = this.f127195e;
        float f16 = width - ((width2 - finderFeedMegaVideoBtnAnimUIC.f125525f) * animatedFraction);
        View view2 = this.f127196f;
        view2.getLayoutParams().width = (int) f16;
        view2.requestLayout();
        view2.setBackgroundColor(FinderFeedMegaVideoBtnAnimUIC.B3(finderFeedMegaVideoBtnAnimUIC, animatedFraction, this.f127197g, this.f127198h));
        if (animatedFraction >= 1.0f) {
            View view3 = this.f127194d;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view3, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderFeedMegaVideoBtnAnimUIC$startDisappearAnim$1$2$1", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderFeedMegaVideoBtnAnimUIC$startDisappearAnim$1$2$1", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
