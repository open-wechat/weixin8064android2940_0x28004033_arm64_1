package iv3;

import android.animation.Animator;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class z0 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q1 f273124d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f273125e;

    public z0(q1 q1Var, ImageView imageView) {
        this.f273124d = q1Var;
        this.f273125e = imageView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$startFirstLikeBannerAnim$1$invokeSuspend$$inlined$addListener$default$1");
        SnsMethodCalculate.markEndTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$startFirstLikeBannerAnim$1$invokeSuspend$$inlined$addListener$default$1");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$startFirstLikeBannerAnim$1$invokeSuspend$$inlined$addListener$default$1");
        q1 q1Var = this.f273124d;
        AdAttitudePlayView adAttitudePlayViewJ = q1Var.J();
        if (adAttitudePlayViewJ != null) {
            adAttitudePlayViewJ.removeView(this.f273125e);
        }
        q1.A(q1Var, q1.z(q1Var) - 1);
        com.tencent.mm.sdk.platformtools.m2.j(q1Var.j(), "triggerNumAnim remove view " + q1.z(q1Var), null);
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$startFirstLikeBannerAnim$1$invokeSuspend$$inlined$addListener$default$1");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$startFirstLikeBannerAnim$1$invokeSuspend$$inlined$addListener$default$1");
        SnsMethodCalculate.markEndTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$startFirstLikeBannerAnim$1$invokeSuspend$$inlined$addListener$default$1");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$startFirstLikeBannerAnim$1$invokeSuspend$$inlined$addListener$default$1");
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$startFirstLikeBannerAnim$1$invokeSuspend$$inlined$addListener$default$1");
    }
}
