package f73;

import android.animation.Animator;
import android.view.View;
import com.tencent.mm.plugin.monitor.FinderStreamMonitorView;

/* loaded from: classes7.dex */
public final class y implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f226576d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderStreamMonitorView f226577e;

    public y(View view, FinderStreamMonitorView finderStreamMonitorView) {
        this.f226576d = view;
        this.f226577e = finderStreamMonitorView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f226576d.setTranslationX(0.0f);
        this.f226577e.getRecyclerView().setLayoutFrozen(false);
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
