package ty3;

import android.animation.Animator;
import com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class e implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FlexibleVideoView f368123d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f368124e;

    public e(FlexibleVideoView flexibleVideoView, g gVar) {
        this.f368123d = flexibleVideoView;
        this.f368124e = gVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC$runExitAnimation$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        SnsMethodCalculate.markEndTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC$runExitAnimation$1");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC$runExitAnimation$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        g.B3(this.f368124e, false, 1, null);
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC$runExitAnimation$1");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC$runExitAnimation$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        SnsMethodCalculate.markEndTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC$runExitAnimation$1");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC$runExitAnimation$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f368123d.h();
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC$runExitAnimation$1");
    }
}
