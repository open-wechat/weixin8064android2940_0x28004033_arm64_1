package pn2;

import android.animation.Animator;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class p implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f329043d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MotionEvent f329044e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f329045f;

    public p(View view, MotionEvent motionEvent, float f16) {
        this.f329043d = view;
        this.f329044e = motionEvent;
        this.f329045f = f16;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        View view = this.f329043d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/animation/FinderViewAnimationLogic$getLikeIconAppearAnimator$$inlined$addListener$default$1", "onAnimationStart", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/view/animation/FinderViewAnimationLogic$getLikeIconAppearAnimator$$inlined$addListener$default$1", "onAnimationStart", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f329043d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/animation/FinderViewAnimationLogic$getLikeIconAppearAnimator$$inlined$addListener$default$1", "onAnimationStart", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/view/animation/FinderViewAnimationLogic$getLikeIconAppearAnimator$$inlined$addListener$default$1", "onAnimationStart", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        MotionEvent motionEvent = this.f329044e;
        if (motionEvent != null) {
            View view3 = this.f329043d;
            view3.setTranslationX(0.0f);
            view3.setTranslationY(0.0f);
            view3.getLocationInWindow(new int[2]);
            view3.setTranslationX((motionEvent.getRawX() - r4[0]) - (view3.getWidth() / 2));
            view3.setTranslationY(((motionEvent.getRawY() - r4[1]) - (view3.getHeight() / 2)) + this.f329045f);
        }
        View view4 = this.f329043d;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList3);
        ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/finder/view/animation/FinderViewAnimationLogic$getLikeIconAppearAnimator$$inlined$addListener$default$1", "onAnimationStart", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view4.setAlpha(((Float) arrayList3.get(0)).floatValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/finder/view/animation/FinderViewAnimationLogic$getLikeIconAppearAnimator$$inlined$addListener$default$1", "onAnimationStart", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }
}
