package su3;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import com.tencent.mm.plugin.sns.ad.widget.appcompat.AdAppCompatTextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class j implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f359106d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ObjectAnimator f359107e;

    public j(t tVar, ObjectAnimator objectAnimator) {
        this.f359106d = tVar;
        this.f359107e = objectAnimator;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic$doOneStatusEnterOrExitAnim$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        StringBuilder sb6 = new StringBuilder("doOneStatusEnterOrExitAnim, doOneStatusEnterOrExitAnimFirst o3 cancel, mIndex is ");
        t tVar = this.f359106d;
        sb6.append(t.e(tVar));
        sb6.append(", mPreIndex is ");
        sb6.append(t.f(tVar));
        m2.s("AdSlideProductItemViewLogic", sb6.toString(), null);
        SnsMethodCalculate.markEndTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic$doOneStatusEnterOrExitAnim$1");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic$doOneStatusEnterOrExitAnim$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        StringBuilder sb6 = new StringBuilder("doOneStatusEnterOrExitAnim, doOneStatusEnterOrExitAnimFirst o3 onAnimationEnd, mIndex is ");
        t tVar = this.f359106d;
        sb6.append(t.e(tVar));
        sb6.append(", mPreIndex is ");
        sb6.append(t.f(tVar));
        m2.j("AdSlideProductItemViewLogic", sb6.toString(), null);
        AdAppCompatTextView adAppCompatTextViewK = t.k(tVar);
        if (adAppCompatTextViewK != null) {
            adAppCompatTextViewK.setAlpha(0.0f);
        }
        SnsMethodCalculate.markStartTimeMs("access$getMOneStatusEnterOrExitAnimSetSecond$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        AnimatorSet animatorSet = tVar.G;
        SnsMethodCalculate.markEndTimeMs("access$getMOneStatusEnterOrExitAnimSetSecond$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        if (animatorSet != null) {
            animatorSet.play(this.f359107e);
        }
        SnsMethodCalculate.markStartTimeMs("access$getMOneStatusEnterOrExitAnimSetSecond$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        AnimatorSet animatorSet2 = tVar.G;
        SnsMethodCalculate.markEndTimeMs("access$getMOneStatusEnterOrExitAnimSetSecond$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        if (animatorSet2 != null) {
            animatorSet2.start();
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic$doOneStatusEnterOrExitAnim$1");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic$doOneStatusEnterOrExitAnim$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        SnsMethodCalculate.markEndTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic$doOneStatusEnterOrExitAnim$1");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic$doOneStatusEnterOrExitAnim$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        StringBuilder sb6 = new StringBuilder("doOneStatusEnterOrExitAnim, doOneStatusEnterOrExitAnimFirst o3 onAnimationStart, mIndex is ");
        t tVar = this.f359106d;
        sb6.append(t.e(tVar));
        sb6.append(", mPreIndex is ");
        sb6.append(t.f(tVar));
        m2.j("AdSlideProductItemViewLogic", sb6.toString(), null);
        AdAppCompatTextView adAppCompatTextViewK = t.k(tVar);
        if (adAppCompatTextViewK != null) {
            adAppCompatTextViewK.setAlpha(1.0f);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic$doOneStatusEnterOrExitAnim$1");
    }
}
