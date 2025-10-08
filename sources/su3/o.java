package su3;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ad.widget.appcompat.AdAppCompatTextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public final class o implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f359121d;

    public o(t tVar) {
        this.f359121d = tVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic$doTwoStatusAnim$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        StringBuilder sb6 = new StringBuilder("doTwoStatusAnim onAnimationCancel, mIndex is ");
        t tVar = this.f359121d;
        sb6.append(t.e(tVar));
        sb6.append(", mPreIndex is ");
        sb6.append(t.f(tVar));
        m2.s("AdSlideProductItemViewLogic", sb6.toString(), null);
        SnsMethodCalculate.markEndTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic$doTwoStatusAnim$1");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic$doTwoStatusAnim$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        StringBuilder sb6 = new StringBuilder("doTwoStatusAnim onAnimationEnd, mIndex is ");
        t tVar = this.f359121d;
        sb6.append(t.e(tVar));
        sb6.append(", mPreIndex is ");
        sb6.append(t.f(tVar));
        m2.j("AdSlideProductItemViewLogic", sb6.toString(), null);
        ImageView imageViewH = t.h(tVar);
        if (imageViewH != null) {
            SnsMethodCalculate.markStartTimeMs("access$getMStatusTwoTranslationX$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
            float f16 = tVar.f359184z;
            SnsMethodCalculate.markEndTimeMs("access$getMStatusTwoTranslationX$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
            imageViewH.setTranslationX(-f16);
        }
        AdAppCompatTextView adAppCompatTextViewK = t.k(tVar);
        if (adAppCompatTextViewK != null) {
            SnsMethodCalculate.markStartTimeMs("access$getMStatusTwoTranslationX$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
            float f17 = tVar.f359184z;
            SnsMethodCalculate.markEndTimeMs("access$getMStatusTwoTranslationX$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
            adAppCompatTextViewK.setTranslationX(-f17);
        }
        AdAppCompatTextView adAppCompatTextViewK2 = t.k(tVar);
        if (adAppCompatTextViewK2 != null) {
            adAppCompatTextViewK2.setAlpha(0.0f);
        }
        View viewD = t.d(tVar);
        if (viewD != null) {
            viewD.setTranslationX(0.0f);
        }
        View viewD2 = t.d(tVar);
        if (viewD2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList);
            ie0.a.d(viewD2, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/timeline/item/adSlideFullCard/AdSlideProductItemViewLogic$doTwoStatusAnim$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewD2.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(viewD2, "com/tencent/mm/plugin/sns/ad/timeline/item/adSlideFullCard/AdSlideProductItemViewLogic$doTwoStatusAnim$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        ViewGroup viewGroupB = t.b(tVar);
        if (viewGroupB != null) {
            viewGroupB.setAlpha(1.0f);
        }
        SnsMethodCalculate.markStartTimeMs("access$setMIsStatusTwoFinish$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        tVar.B = true;
        SnsMethodCalculate.markEndTimeMs("access$setMIsStatusTwoFinish$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic$doTwoStatusAnim$1");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic$doTwoStatusAnim$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        SnsMethodCalculate.markEndTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic$doTwoStatusAnim$1");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic$doTwoStatusAnim$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        StringBuilder sb6 = new StringBuilder("doTwoStatusAnim onAnimationStart, mIndex is ");
        t tVar = this.f359121d;
        sb6.append(t.e(tVar));
        sb6.append(", mPreIndex is ");
        sb6.append(t.f(tVar));
        m2.j("AdSlideProductItemViewLogic", sb6.toString(), null);
        ImageView imageViewH = t.h(tVar);
        if (imageViewH != null) {
            imageViewH.setTranslationX(0.0f);
        }
        AdAppCompatTextView adAppCompatTextViewK = t.k(tVar);
        if (adAppCompatTextViewK != null) {
            adAppCompatTextViewK.setTranslationX(0.0f);
        }
        AdAppCompatTextView adAppCompatTextViewK2 = t.k(tVar);
        if (adAppCompatTextViewK2 != null) {
            adAppCompatTextViewK2.setAlpha(1.0f);
        }
        View viewD = t.d(tVar);
        if (viewD != null) {
            SnsMethodCalculate.markStartTimeMs("access$getMHighlightBackgroundTranslationX$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
            float f16 = tVar.A;
            SnsMethodCalculate.markEndTimeMs("access$getMHighlightBackgroundTranslationX$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
            viewD.setTranslationX(f16);
        }
        View viewD2 = t.d(tVar);
        if (viewD2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList);
            ie0.a.d(viewD2, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/timeline/item/adSlideFullCard/AdSlideProductItemViewLogic$doTwoStatusAnim$1", "onAnimationStart", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewD2.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(viewD2, "com/tencent/mm/plugin/sns/ad/timeline/item/adSlideFullCard/AdSlideProductItemViewLogic$doTwoStatusAnim$1", "onAnimationStart", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        ViewGroup viewGroupB = t.b(tVar);
        if (viewGroupB != null) {
            viewGroupB.setAlpha(0.0f);
        }
        View viewD3 = t.d(tVar);
        if (viewD3 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewD3, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ad/timeline/item/adSlideFullCard/AdSlideProductItemViewLogic$doTwoStatusAnim$1", "onAnimationStart", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewD3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewD3, "com/tencent/mm/plugin/sns/ad/timeline/item/adSlideFullCard/AdSlideProductItemViewLogic$doTwoStatusAnim$1", "onAnimationStart", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic$doTwoStatusAnim$1");
    }
}
