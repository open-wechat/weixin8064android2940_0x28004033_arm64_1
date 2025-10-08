package ki1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.plugin.ball.view.FloatBackgroundView;
import com.tencent.mm.plugin.ball.view.FloatMenuView;

/* loaded from: classes13.dex */
public class x1 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FloatMenuView f289890d;

    public x1(FloatMenuView floatMenuView) {
        this.f289890d = floatMenuView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        FloatMenuView.a(this.f289890d, true);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        FloatBackgroundView floatBackgroundView = this.f289890d.f88171i;
        if (floatBackgroundView != null) {
            floatBackgroundView.setVisibility(0);
        }
    }
}
