package ki1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.plugin.ball.view.FloatBackgroundView;
import com.tencent.mm.plugin.ball.view.FloatMenuView;

/* loaded from: classes13.dex */
public class y1 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f289893d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FloatMenuView f289894e;

    public y1(FloatMenuView floatMenuView, boolean z16) {
        this.f289894e = floatMenuView;
        this.f289893d = z16;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        FloatBackgroundView floatBackgroundView;
        boolean z16 = this.f289893d;
        FloatMenuView floatMenuView = this.f289894e;
        if (z16 && (floatBackgroundView = floatMenuView.f88171i) != null) {
            floatBackgroundView.setVisibility(8);
        }
        FloatMenuView.a(floatMenuView, false);
        floatMenuView.G = null;
    }
}
