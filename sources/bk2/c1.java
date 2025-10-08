package bk2;

import android.animation.Animator;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class c1 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n1 f16677d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f16678e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Continuation f16679f;

    public c1(n1 n1Var, kotlin.jvm.internal.c0 c0Var, Continuation continuation) {
        this.f16677d = n1Var;
        this.f16678e = c0Var;
        this.f16679f = continuation;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        kotlin.jvm.internal.c0 c0Var = this.f16678e;
        if (c0Var.f292771d) {
            return;
        }
        c0Var.f292771d = true;
        this.f16679f.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object value = ((oh5.n) this.f16677d.f16751t).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        View view = (View) value;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/replay/plugin/ReplayTransitionLazyPlugin$countdownToPlayReplay$2$1$2", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/replay/plugin/ReplayTransitionLazyPlugin$countdownToPlayReplay$2$1$2", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        kotlin.jvm.internal.c0 c0Var = this.f16678e;
        if (c0Var.f292771d) {
            return;
        }
        c0Var.f292771d = true;
        this.f16679f.resumeWith(Result.m311constructorimpl(Boolean.TRUE));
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
