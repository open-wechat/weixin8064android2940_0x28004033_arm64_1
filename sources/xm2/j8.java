package xm2;

import android.animation.Animator;
import android.view.View;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class j8 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderVideoLayout f425010d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f425011e;

    public j8(FinderVideoLayout finderVideoLayout, float f16) {
        this.f425010d = finderVideoLayout;
        this.f425011e = f16;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        FinderVideoLayout finderVideoLayout = this.f425010d;
        View loading = finderVideoLayout.getLoading();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(this.f425011e));
        Collections.reverse(arrayList);
        ie0.a.d(loading, arrayList.toArray(), "com/tencent/mm/plugin/finder/video/FinderVideoLayout$showLoading$1$2", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        loading.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(loading, "com/tencent/mm/plugin/finder/video/FinderVideoLayout$showLoading$1$2", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View loading2 = finderVideoLayout.getLoading();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(loading2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/video/FinderVideoLayout$showLoading$1$2", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        loading2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(loading2, "com/tencent/mm/plugin/finder/video/FinderVideoLayout$showLoading$1$2", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }
}
