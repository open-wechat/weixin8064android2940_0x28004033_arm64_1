package aw3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class g extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FlyingFlipAnimView f10172d;

    public g(FlyingFlipAnimView flyingFlipAnimView) {
        this.f10172d = flyingFlipAnimView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView$startAnim$1$1$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        int i16 = FlyingFlipAnimView.F;
        SnsMethodCalculate.markStartTimeMs("access$onFlyingEnd", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
        FlyingFlipAnimView flyingFlipAnimView = this.f10172d;
        flyingFlipAnimView.getClass();
        SnsMethodCalculate.markStartTimeMs("onFlyingEnd", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
        try {
            c cVar = flyingFlipAnimView.E;
            if (cVar != null) {
                ((com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.e) cVar).d();
            }
            flyingFlipAnimView.f154106s = flyingFlipAnimView.c();
        } catch (Throwable th6) {
            pw3.p.c("FlyingFlipAnimView", th6);
        }
        SnsMethodCalculate.markEndTimeMs("onFlyingEnd", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
        SnsMethodCalculate.markEndTimeMs("access$onFlyingEnd", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView$startAnim$1$1$1");
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView$startAnim$1$1$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        int i16 = FlyingFlipAnimView.F;
        SnsMethodCalculate.markStartTimeMs("access$onFlyingStart", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
        FlyingFlipAnimView flyingFlipAnimView = this.f10172d;
        flyingFlipAnimView.getClass();
        SnsMethodCalculate.markStartTimeMs("onFlyingStart", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
        try {
            c cVar = flyingFlipAnimView.E;
            if (cVar != null) {
                ((com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.e) cVar).c();
            }
        } catch (Throwable th6) {
            pw3.p.c("FlyingFlipAnimView", th6);
        }
        SnsMethodCalculate.markEndTimeMs("onFlyingStart", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
        SnsMethodCalculate.markEndTimeMs("access$onFlyingStart", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView$startAnim$1$1$1");
    }
}
