package su3;

import android.animation.Animator;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import uq3.i1;

/* loaded from: classes4.dex */
public final class m implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f359116d;

    public m(t tVar) {
        this.f359116d = tVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic$doOneStatusEnterOrExitAnim$3");
        kotlin.jvm.internal.o.g(animation, "animation");
        StringBuilder sb6 = new StringBuilder("doOneStatusEnterOrExitAnim, doOneStatusEnterOrExitAnimFirst onAnimationCancel, mIndex is ");
        t tVar = this.f359116d;
        sb6.append(t.e(tVar));
        sb6.append(", mPreIndex is ");
        sb6.append(t.f(tVar));
        m2.s("AdSlideProductItemViewLogic", sb6.toString(), null);
        SnsMethodCalculate.markEndTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic$doOneStatusEnterOrExitAnim$3");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        Long lC;
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic$doOneStatusEnterOrExitAnim$3");
        kotlin.jvm.internal.o.g(animation, "animation");
        StringBuilder sb6 = new StringBuilder("doOneStatusEnterOrExitAnim, mOneStatusEnterOrExitAnimSetFirst onAnimationEnd, mIndex is ");
        t tVar = this.f359116d;
        sb6.append(t.e(tVar));
        sb6.append(", mPreIndex is ");
        sb6.append(t.f(tVar));
        m2.j("AdSlideProductItemViewLogic", sb6.toString(), null);
        if (t.e(tVar) > t.f(tVar)) {
            ImageView imageViewH = t.h(tVar);
            if (imageViewH != null) {
                imageViewH.setTranslationX(t.a(tVar));
            }
            ImageView imageViewH2 = t.h(tVar);
            if (imageViewH2 != null) {
                imageViewH2.setAlpha(0.0f);
            }
            ImageView imageViewG = t.g(tVar);
            if (imageViewG != null) {
                imageViewG.setTranslationX(0.0f);
            }
            ImageView imageViewG2 = t.g(tVar);
            if (imageViewG2 != null) {
                imageViewG2.setAlpha(1.0f);
            }
        } else {
            ImageView imageViewG3 = t.g(tVar);
            if (imageViewG3 != null) {
                imageViewG3.setTranslationX(0.0f);
            }
            ImageView imageViewG4 = t.g(tVar);
            if (imageViewG4 != null) {
                imageViewG4.setAlpha(1.0f);
            }
            ImageView imageViewH3 = t.h(tVar);
            if (imageViewH3 != null) {
                imageViewH3.setTranslationX(t.a(tVar));
            }
            ImageView imageViewH4 = t.h(tVar);
            if (imageViewH4 != null) {
                imageViewH4.setAlpha(0.0f);
            }
        }
        bv3.y0.h(t.h(tVar));
        ImageView imageViewG5 = t.g(tVar);
        ImageView imageViewH5 = t.h(tVar);
        SnsMethodCalculate.markStartTimeMs("access$setMProductIconIn$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        tVar.f359168j = imageViewH5;
        SnsMethodCalculate.markEndTimeMs("access$setMProductIconIn$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        SnsMethodCalculate.markStartTimeMs("access$setMProductIconOut$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        tVar.f359167i = imageViewG5;
        SnsMethodCalculate.markEndTimeMs("access$setMProductIconOut$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        SnsMethodCalculate.markStartTimeMs("access$getMProductIconContainer$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        SnsMethodCalculate.markEndTimeMs("access$getMProductIconContainer$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        bv3.y0.b(tVar.f359166h, t.g(tVar), -1);
        t.c(tVar).removeCallbacksAndMessages(null);
        q3 q3VarC = t.c(tVar);
        l lVar = new l(tVar);
        i1 i1VarI = t.i(tVar);
        q3VarC.postDelayed(lVar, (i1VarI == null || (lC = i1VarI.c()) == null) ? 1500L : lC.longValue());
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic$doOneStatusEnterOrExitAnim$3");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic$doOneStatusEnterOrExitAnim$3");
        kotlin.jvm.internal.o.g(animation, "animation");
        SnsMethodCalculate.markEndTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic$doOneStatusEnterOrExitAnim$3");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic$doOneStatusEnterOrExitAnim$3");
        kotlin.jvm.internal.o.g(animation, "animation");
        StringBuilder sb6 = new StringBuilder("doOneStatusEnterOrExitAnim, mOneStatusEnterOrExitAnimSetFirst onAnimationStart, mIndex is ");
        t tVar = this.f359116d;
        sb6.append(t.e(tVar));
        sb6.append(", mPreIndex is ");
        sb6.append(t.f(tVar));
        m2.j("AdSlideProductItemViewLogic", sb6.toString(), null);
        if (t.e(tVar) > t.f(tVar)) {
            ImageView imageViewH = t.h(tVar);
            if (imageViewH != null) {
                imageViewH.setTranslationX(0.0f);
            }
            ImageView imageViewH2 = t.h(tVar);
            if (imageViewH2 != null) {
                imageViewH2.setAlpha(1.0f);
            }
            ImageView imageViewG = t.g(tVar);
            if (imageViewG != null) {
                imageViewG.setTranslationX(-t.a(tVar));
            }
            ImageView imageViewG2 = t.g(tVar);
            if (imageViewG2 != null) {
                imageViewG2.setAlpha(0.0f);
            }
        } else {
            ImageView imageViewG3 = t.g(tVar);
            if (imageViewG3 != null) {
                imageViewG3.setTranslationX(t.a(tVar));
            }
            ImageView imageViewG4 = t.g(tVar);
            if (imageViewG4 != null) {
                imageViewG4.setAlpha(0.0f);
            }
            ImageView imageViewH3 = t.h(tVar);
            if (imageViewH3 != null) {
                imageViewH3.setTranslationX(0.0f);
            }
            ImageView imageViewH4 = t.h(tVar);
            if (imageViewH4 != null) {
                imageViewH4.setAlpha(1.0f);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic$doOneStatusEnterOrExitAnim$3");
    }
}
