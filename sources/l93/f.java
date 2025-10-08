package l93;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.tencent.mm.plugin.multitask.ui.floatball.MultiTaskNewFloatBallView;

/* loaded from: classes9.dex */
public final class f extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MultiTaskNewFloatBallView f296854d;

    public f(MultiTaskNewFloatBallView multiTaskNewFloatBallView) {
        this.f296854d = multiTaskNewFloatBallView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation);
        MultiTaskNewFloatBallView multiTaskNewFloatBallView = this.f296854d;
        ViewGroup.LayoutParams layoutParams = multiTaskNewFloatBallView.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
        multiTaskNewFloatBallView.s(layoutParams2.x, layoutParams2.y, true, false);
    }
}
