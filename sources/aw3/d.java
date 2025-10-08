package aw3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class d extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ FlyingFlipAnimView f10168d;

    public d(FlyingFlipAnimView flyingFlipAnimView) {
        this.f10168d = flyingFlipAnimView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView$doEggCardFlipAnim$1$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        FlyingFlipAnimView flyingFlipAnimView = this.f10168d;
        try {
            int i16 = FlyingFlipAnimView.F;
            SnsMethodCalculate.markStartTimeMs("access$getMOnCardAnimListener$p", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
            c cVar = flyingFlipAnimView.E;
            SnsMethodCalculate.markEndTimeMs("access$getMOnCardAnimListener$p", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
            if (cVar != null) {
                ((com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.e) cVar).a();
            }
        } catch (Throwable th6) {
            pw3.p.c("FlyingFlipAnimView", th6);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView$doEggCardFlipAnim$1$1");
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView$doEggCardFlipAnim$1$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        FlyingFlipAnimView flyingFlipAnimView = this.f10168d;
        try {
            int i16 = FlyingFlipAnimView.F;
            SnsMethodCalculate.markStartTimeMs("access$getMOnCardAnimListener$p", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
            c cVar = flyingFlipAnimView.E;
            SnsMethodCalculate.markEndTimeMs("access$getMOnCardAnimListener$p", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
            if (cVar != null) {
                ((com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.e) cVar).b();
            }
        } catch (Throwable th6) {
            pw3.p.c("FlyingFlipAnimView", th6);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView$doEggCardFlipAnim$1$1");
    }
}
