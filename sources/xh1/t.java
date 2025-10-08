package xh1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class t extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AnimatorListenerAdapter f423788d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f423789e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f423790f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f423791g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Drawable f423792h;

    public t(AnimatorListenerAdapter animatorListenerAdapter, int i16, View view, View view2, Drawable drawable) {
        this.f423788d = animatorListenerAdapter;
        this.f423789e = i16;
        this.f423790f = view;
        this.f423791g = view2;
        this.f423792h = drawable;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        u uVar = u.f423793a;
        AnimatorListenerAdapter animatorListenerAdapter = this.f423788d;
        if (animatorListenerAdapter != null) {
            animatorListenerAdapter.onAnimationCancel(animation);
        }
        if (this.f423789e == 2) {
            View view = this.f423790f;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/ball/animation/FloatBallPageAnimator$handlePageAnimation$1$2", "onAnimationCancel", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/ball/animation/FloatBallPageAnimator$handlePageAnimation$1$2", "onAnimationCancel", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.f423790f;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/ball/animation/FloatBallPageAnimator$handlePageAnimation$1$2", "onAnimationCancel", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/ball/animation/FloatBallPageAnimator$handlePageAnimation$1$2", "onAnimationCancel", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        AnimatorListenerAdapter animatorListenerAdapter = this.f423788d;
        if (animatorListenerAdapter != null) {
            animatorListenerAdapter.onAnimationEnd(animation);
        }
        if (this.f423789e != 2) {
            View view = this.f423791g;
            if (view != null) {
                view.setBackgroundColor(0);
            }
            if (view == null) {
                return;
            }
            view.setBackground(this.f423792h);
            return;
        }
        View view2 = this.f423790f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/ball/animation/FloatBallPageAnimator$handlePageAnimation$1$2", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/ball/animation/FloatBallPageAnimator$handlePageAnimation$1$2", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f423790f;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList2);
        ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/ball/animation/FloatBallPageAnimator$handlePageAnimation$1$2", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view3.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/ball/animation/FloatBallPageAnimator$handlePageAnimation$1$2", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public void onAnimationPause(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        AnimatorListenerAdapter animatorListenerAdapter = this.f423788d;
        if (animatorListenerAdapter != null) {
            animatorListenerAdapter.onAnimationPause(animation);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        AnimatorListenerAdapter animatorListenerAdapter = this.f423788d;
        if (animatorListenerAdapter != null) {
            animatorListenerAdapter.onAnimationRepeat(animation);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public void onAnimationResume(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        AnimatorListenerAdapter animatorListenerAdapter = this.f423788d;
        if (animatorListenerAdapter != null) {
            animatorListenerAdapter.onAnimationResume(animation);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        m2.e("MicroMsg.FloatBallPageAnimator", "handlePageAnimation start onAnimationStart", null);
        AnimatorListenerAdapter animatorListenerAdapter = this.f423788d;
        if (animatorListenerAdapter != null) {
            animatorListenerAdapter.onAnimationStart(animation);
        }
    }
}
