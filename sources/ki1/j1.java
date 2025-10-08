package ki1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.WindowManager;
import android.widget.LinearLayout;
import com.tencent.mm.plugin.ball.view.FloatBallCollapseView;
import com.tencent.mm.plugin.ball.view.FloatBallView;

/* loaded from: classes13.dex */
public class j1 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f289767d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f289768e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f289769f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f289770g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ LinearLayout.LayoutParams f289771h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f289772i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f289773m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ FloatBallView f289774n;

    public j1(FloatBallView floatBallView, boolean z16, boolean z17, int i16, int i17, LinearLayout.LayoutParams layoutParams, boolean z18, boolean z19) {
        this.f289774n = floatBallView;
        this.f289767d = z16;
        this.f289768e = z17;
        this.f289769f = i16;
        this.f289770g = i17;
        this.f289771h = layoutParams;
        this.f289772i = z18;
        this.f289773m = z19;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        FloatBallView floatBallView = this.f289774n;
        floatBallView.S1 = true;
        boolean z16 = floatBallView.R1;
        boolean z17 = this.f289767d;
        if (z16) {
            floatBallView.Q1 = z17 ? floatBallView.P1 : 1.0f;
            if (z17) {
                floatBallView.setVisibility(8);
            } else {
                FloatBallCollapseView floatBallCollapseView = floatBallView.L;
                if (floatBallCollapseView != null) {
                    floatBallCollapseView.b();
                }
            }
        }
        floatBallView.F0(this.f289768e, z17, this.f289769f, this.f289770g);
        int i16 = floatBallView.f88138q1 ? 8388611 : 8388613;
        LinearLayout.LayoutParams layoutParams = this.f289771h;
        layoutParams.gravity = i16;
        floatBallView.f88143t.setLayoutParams(layoutParams);
        WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) floatBallView.getLayoutParams();
        this.f289774n.f0(layoutParams2.x, layoutParams2.y, true, false, this.f289772i);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        super.onAnimationStart(animator);
        this.f289774n.f88147v.getVisibility();
        if (this.f289767d) {
            FloatBallView floatBallView = this.f289774n;
            floatBallView.D0(floatBallView.f88138q1);
        }
        if (this.f289773m && !this.f289767d && this.f289774n.X() && this.f289774n.getVisibility() != 0) {
            super/*android.view.View*/.setAlpha(1.0f);
            ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: ki1.j1$$a
                @Override // java.lang.Runnable
                public final void run() {
                    super/*android.view.View*/.setVisibility(0);
                }
            });
        }
        if (this.f289773m) {
            this.f289774n.S1 = true;
        }
    }
}
