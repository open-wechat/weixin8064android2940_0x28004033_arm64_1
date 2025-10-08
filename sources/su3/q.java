package su3;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ad.widget.appcompat.AdAppCompatTextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.Collections;
import uq3.i1;

/* loaded from: classes4.dex */
public final class q implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f359127d;

    public q(t tVar) {
        this.f359127d = tVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic$doTwoStatusEnterOrExitAnim$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        StringBuilder sb6 = new StringBuilder("doTwoStatusEnterOrExitAnim onAnimationCancel, mIndex is ");
        t tVar = this.f359127d;
        sb6.append(t.e(tVar));
        sb6.append(", mPreIndex is ");
        sb6.append(t.f(tVar));
        m2.s("AdSlideProductItemViewLogic", sb6.toString(), null);
        SnsMethodCalculate.markEndTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic$doTwoStatusEnterOrExitAnim$1");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        Long lC;
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic$doTwoStatusEnterOrExitAnim$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        StringBuilder sb6 = new StringBuilder("doTwoStatusEnterOrExitAnim onAnimationEnd, mIndex is ");
        t tVar = this.f359127d;
        sb6.append(t.e(tVar));
        sb6.append(", mPreIndex is ");
        sb6.append(t.f(tVar));
        m2.j("AdSlideProductItemViewLogic", sb6.toString(), null);
        ImageView imageViewH = t.h(tVar);
        if (imageViewH != null) {
            imageViewH.setAlpha(0.0f);
        }
        View viewD = t.d(tVar);
        if (viewD != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList);
            ie0.a.d(viewD, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/timeline/item/adSlideFullCard/AdSlideProductItemViewLogic$doTwoStatusEnterOrExitAnim$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewD.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(viewD, "com/tencent/mm/plugin/sns/ad/timeline/item/adSlideFullCard/AdSlideProductItemViewLogic$doTwoStatusEnterOrExitAnim$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        ViewGroup viewGroupB = t.b(tVar);
        if (viewGroupB != null) {
            viewGroupB.setAlpha(0.0f);
        }
        AdAppCompatTextView adAppCompatTextViewK = t.k(tVar);
        if (adAppCompatTextViewK != null) {
            adAppCompatTextViewK.setAlpha(1.0f);
        }
        ImageView imageViewG = t.g(tVar);
        if (imageViewG != null) {
            imageViewG.setAlpha(1.0f);
        }
        ImageView imageViewG2 = t.g(tVar);
        if (imageViewG2 != null) {
            imageViewG2.setTranslationX(0.0f);
        }
        i1 i1VarI = t.i(tVar);
        SnsMethodCalculate.markStartTimeMs("access$drawUI", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        tVar.s(i1VarI);
        SnsMethodCalculate.markEndTimeMs("access$drawUI", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        bv3.y0.h(t.g(tVar));
        ImageView imageViewG3 = t.g(tVar);
        ImageView imageViewH2 = t.h(tVar);
        SnsMethodCalculate.markStartTimeMs("access$setMProductIconIn$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        tVar.f359168j = imageViewH2;
        SnsMethodCalculate.markEndTimeMs("access$setMProductIconIn$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        SnsMethodCalculate.markStartTimeMs("access$setMProductIconOut$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        tVar.f359167i = imageViewG3;
        SnsMethodCalculate.markEndTimeMs("access$setMProductIconOut$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        SnsMethodCalculate.markStartTimeMs("access$getMProductIconContainer$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        SnsMethodCalculate.markEndTimeMs("access$getMProductIconContainer$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        bv3.y0.b(tVar.f359166h, t.h(tVar), 0);
        t.c(tVar).removeCallbacksAndMessages(null);
        q3 q3VarC = t.c(tVar);
        p pVar = new p(tVar);
        i1 i1VarI2 = t.i(tVar);
        q3VarC.postDelayed(pVar, (i1VarI2 == null || (lC = i1VarI2.c()) == null) ? 1500L : lC.longValue());
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic$doTwoStatusEnterOrExitAnim$1");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic$doTwoStatusEnterOrExitAnim$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        SnsMethodCalculate.markEndTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic$doTwoStatusEnterOrExitAnim$1");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic$doTwoStatusEnterOrExitAnim$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        StringBuilder sb6 = new StringBuilder("doTwoStatusEnterOrExitAnim onAnimationStart, mIndex is ");
        t tVar = this.f359127d;
        sb6.append(t.e(tVar));
        sb6.append(", mPreIndex is ");
        sb6.append(t.f(tVar));
        m2.j("AdSlideProductItemViewLogic", sb6.toString(), null);
        ImageView imageViewH = t.h(tVar);
        if (imageViewH != null) {
            imageViewH.setAlpha(1.0f);
        }
        View viewD = t.d(tVar);
        if (viewD != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList);
            ie0.a.d(viewD, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/timeline/item/adSlideFullCard/AdSlideProductItemViewLogic$doTwoStatusEnterOrExitAnim$1", "onAnimationStart", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewD.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(viewD, "com/tencent/mm/plugin/sns/ad/timeline/item/adSlideFullCard/AdSlideProductItemViewLogic$doTwoStatusEnterOrExitAnim$1", "onAnimationStart", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        ViewGroup viewGroupB = t.b(tVar);
        if (viewGroupB != null) {
            viewGroupB.setAlpha(1.0f);
        }
        AdAppCompatTextView adAppCompatTextViewK = t.k(tVar);
        if (adAppCompatTextViewK != null) {
            adAppCompatTextViewK.setTranslationX(0.0f);
        }
        AdAppCompatTextView adAppCompatTextViewK2 = t.k(tVar);
        if (adAppCompatTextViewK2 != null) {
            adAppCompatTextViewK2.setAlpha(0.0f);
        }
        ImageView imageViewG = t.g(tVar);
        if (imageViewG != null) {
            imageViewG.setAlpha(0.0f);
        }
        if (t.e(tVar) > t.f(tVar)) {
            ImageView imageViewG2 = t.g(tVar);
            if (imageViewG2 != null) {
                imageViewG2.setTranslationX(-t.a(tVar));
            }
        } else {
            ImageView imageViewG3 = t.g(tVar);
            if (imageViewG3 != null) {
                imageViewG3.setTranslationX(t.a(tVar));
            }
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic$doTwoStatusEnterOrExitAnim$1");
    }
}
