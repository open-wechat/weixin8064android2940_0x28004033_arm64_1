package kx3;

import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class f implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageView f294500a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ScaleAnimation f294501b;

    public f(ImageView imageView, ScaleAnimation scaleAnimation) {
        this.f294500a = imageView;
        this.f294501b = scaleAnimation;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic$doSpringLikeAnim$1");
        o.g(animation, "animation");
        this.f294500a.startAnimation(this.f294501b);
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic$doSpringLikeAnim$1");
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic$doSpringLikeAnim$1");
        o.g(animation, "animation");
        SnsMethodCalculate.markEndTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic$doSpringLikeAnim$1");
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic$doSpringLikeAnim$1");
        o.g(animation, "animation");
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic$doSpringLikeAnim$1");
    }
}
