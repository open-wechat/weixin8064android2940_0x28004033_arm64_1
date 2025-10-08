package xm2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class i1 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFullSeekBarLayout f424945d;

    public i1(FinderFullSeekBarLayout finderFullSeekBarLayout) {
        this.f424945d = finderFullSeekBarLayout;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationCancel(animation);
        View guideLayout = this.f424945d.getGuideLayout();
        if (guideLayout == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(guideLayout, arrayList.toArray(), "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout$finishGuide$1$alphaOut$1$1", "onAnimationCancel", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        guideLayout.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(guideLayout, "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout$finishGuide$1$alphaOut$1$1", "onAnimationCancel", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation);
        View guideLayout = this.f424945d.getGuideLayout();
        if (guideLayout == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(guideLayout, arrayList.toArray(), "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout$finishGuide$1$alphaOut$1$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        guideLayout.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(guideLayout, "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout$finishGuide$1$alphaOut$1$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
