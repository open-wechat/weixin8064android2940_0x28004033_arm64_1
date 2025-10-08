package vn2;

import android.animation.Animator;
import android.view.View;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.TextView;
import com.tencent.mm.plugin.finder.view.crit.LivePkCritDoingView;
import wq4.y55;

/* loaded from: classes.dex */
public final class q0 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LivePkCritDoingView f385070d;

    public q0(LivePkCritDoingView livePkCritDoingView) {
        this.f385070d = livePkCritDoingView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        y55 y55VarB;
        kotlin.jvm.internal.o.g(animation, "animation");
        LivePkCritDoingView livePkCritDoingView = this.f385070d;
        View childAt = livePkCritDoingView.getContentLayoutOne().getChildAt(0);
        View childAt2 = livePkCritDoingView.getContentLayoutTwo().getChildAt(0);
        livePkCritDoingView.getContentLayoutOne().removeAllViews();
        livePkCritDoingView.getContentLayoutTwo().removeAllViews();
        livePkCritDoingView.getContentLayoutOne().addView(childAt2);
        livePkCritDoingView.getContentLayoutTwo().addView(childAt);
        ScrollView contentScrollView = livePkCritDoingView.getContentScrollView();
        if (contentScrollView != null) {
            contentScrollView.setScrollY(0);
        }
        Object tag = childAt2.getTag();
        String str = tag instanceof String ? (String) tag : null;
        if (str == null || (y55VarB = LivePkCritDoingView.b(livePkCritDoingView, str)) == null) {
            return;
        }
        if ((childAt2 instanceof TextView ? (TextView) childAt2 : null) != null) {
            livePkCritDoingView.i((TextView) childAt2, y55VarB);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        y55 y55VarB;
        kotlin.jvm.internal.o.g(animation, "animation");
        LivePkCritDoingView livePkCritDoingView = this.f385070d;
        Object tag = livePkCritDoingView.getContentLayoutTwo().getChildAt(0).getTag();
        String str = tag instanceof String ? (String) tag : null;
        if (str == null || (y55VarB = LivePkCritDoingView.b(livePkCritDoingView, str)) == null) {
            return;
        }
        SeekBar progressBar = livePkCritDoingView.getProgressBar();
        kotlin.jvm.internal.o.f(progressBar, "access$getProgressBar(...)");
        LivePkCritDoingView.a(livePkCritDoingView, progressBar, (int) y55VarB.getLong(2), (int) y55VarB.getLong(1));
    }
}
