package ly3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.OnlineVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class h0 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f301349d;

    public h0(i0 i0Var) {
        this.f301349d = i0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.animation.timeline.CardAdClickAnimation$4");
        m2.j("MicroMsg.CardAdClickAnimation", "onAnimation end", null);
        i0.b(this.f301349d).I0.setScaleX(1.0f);
        i0.b(this.f301349d).I0.setScaleY(1.0f);
        i0.b(this.f301349d).I0.setAlpha(1.0f);
        i0.b(this.f301349d).J0.setAlpha(1.0f);
        if (i0.b(this.f301349d).f159461c1 && bv3.y0.e(i0.b(this.f301349d).f159460b1)) {
            View childAt = i0.b(this.f301349d).f159460b1.getChildAt(0);
            if (childAt instanceof OnlineVideoView) {
                ((OnlineVideoView) childAt).J(0, false);
            }
        }
        x xVar = this.f301349d.f301410b;
        if (xVar != null) {
            xVar.onAnimationEnd();
        }
        i0.b(this.f301349d).f159399w0 = false;
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.animation.timeline.CardAdClickAnimation$4");
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.animation.timeline.CardAdClickAnimation$4");
        m2.j("MicroMsg.CardAdClickAnimation", "onAnimation start", null);
        x xVar = this.f301349d.f301410b;
        if (xVar != null) {
            xVar.onAnimationStart();
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.animation.timeline.CardAdClickAnimation$4");
    }
}
