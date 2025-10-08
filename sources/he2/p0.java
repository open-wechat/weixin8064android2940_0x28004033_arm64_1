package he2;

import android.animation.Animator;
import android.view.View;
import com.tencent.mm.plugin.finder.live.view.FinderLiveGiftTextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class p0 implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ x0 f260879d;

    public p0(x0 x0Var) {
        this.f260879d = x0Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        x0 x0Var = this.f260879d;
        Object target = x0Var.f260921k.getTarget();
        View view = target instanceof View ? (View) target : null;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/bulletcommet/FinderLiveHotCommentWidget$cntTransferAnimatorSetListener$2$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/bulletcommet/FinderLiveHotCommentWidget$cntTransferAnimatorSetListener$2$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        Object target2 = x0Var.f260919i.getTarget();
        View view2 = target2 instanceof View ? (View) target2 : null;
        if (view2 != null) {
            view2.setScaleX(1.0f);
        }
        Object target3 = x0Var.f260920j.getTarget();
        View view3 = target3 instanceof View ? (View) target3 : null;
        if (view3 != null) {
            view3.setScaleY(1.0f);
        }
        x0.a(x0Var);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        x0 x0Var = this.f260879d;
        FinderLiveGiftTextView finderLiveGiftTextViewC = x0Var.c();
        StringBuilder sb6 = new StringBuilder("x");
        List list = x0Var.f260922l;
        kotlin.jvm.internal.o.f(list, "access$getCntQueue$p(...)");
        sb6.append(ph5.h0.B(list));
        finderLiveGiftTextViewC.setText(sb6.toString());
    }
}
