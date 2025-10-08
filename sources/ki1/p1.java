package ki1;

import android.view.ViewPropertyAnimator;
import com.tencent.mm.plugin.ball.view.FloatBackgroundView;
import com.tencent.mm.plugin.ball.view.FloatMenuView;

/* loaded from: classes13.dex */
public class p1 extends fi1.d {

    /* renamed from: a */
    public final /* synthetic */ FloatMenuView f289846a;

    public p1(FloatMenuView floatMenuView) {
        this.f289846a = floatMenuView;
    }

    public void a() {
        FloatBackgroundView floatBackgroundView;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        FloatMenuView floatMenuView = this.f289846a;
        if (floatMenuView.f88169g.getItemCount() != 0 || (floatBackgroundView = floatMenuView.f88171i) == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBackgroundView", "animateHideBackgroundView", null);
        if (floatBackgroundView.f88024f) {
            return;
        }
        floatBackgroundView.f88024f = true;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = floatBackgroundView.animate();
        if (viewPropertyAnimatorAnimate == null || (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) == null || (duration = viewPropertyAnimatorAlpha.setDuration(200L)) == null) {
            return;
        }
        duration.withEndAction(new a0(floatBackgroundView));
    }
}
