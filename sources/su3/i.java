package su3;

import android.animation.Animator;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import uq3.i1;

/* loaded from: classes4.dex */
public final class i implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f359101d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t f359102e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i1 f359103f;

    public i(int i16, t tVar, i1 i1Var) {
        this.f359101d = i16;
        this.f359102e = tVar;
        this.f359103f = i1Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic$doEnterAnim$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        m2.s("AdSlideProductItemViewLogic", "doEnterAnim onAnimationCancel, index is " + this.f359101d, null);
        SnsMethodCalculate.markEndTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic$doEnterAnim$1");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        Long lC;
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic$doEnterAnim$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        m2.j("AdSlideProductItemViewLogic", "doEnterAnim onAnimationEnd, index is " + this.f359101d, null);
        t tVar = this.f359102e;
        ImageView imageViewG = t.g(tVar);
        if (imageViewG != null) {
            imageViewG.setTranslationX(0.0f);
        }
        ImageView imageViewG2 = t.g(tVar);
        if (imageViewG2 != null) {
            imageViewG2.setAlpha(1.0f);
        }
        SnsMethodCalculate.markStartTimeMs("access$getMProductContainer$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        SnsMethodCalculate.markEndTimeMs("access$getMProductContainer$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        ViewGroup viewGroup = tVar.f359165g;
        if (viewGroup != null) {
            viewGroup.setAlpha(1.0f);
        }
        bv3.y0.h(t.g(tVar));
        ImageView imageViewG3 = t.g(tVar);
        ImageView imageViewH = t.h(tVar);
        SnsMethodCalculate.markStartTimeMs("access$setMProductIconIn$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        tVar.f359168j = imageViewH;
        SnsMethodCalculate.markEndTimeMs("access$setMProductIconIn$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        SnsMethodCalculate.markStartTimeMs("access$setMProductIconOut$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        tVar.f359167i = imageViewG3;
        SnsMethodCalculate.markEndTimeMs("access$setMProductIconOut$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        SnsMethodCalculate.markStartTimeMs("access$getMProductIconContainer$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        SnsMethodCalculate.markEndTimeMs("access$getMProductIconContainer$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        bv3.y0.b(tVar.f359166h, t.h(tVar), 0);
        t.c(tVar).removeCallbacksAndMessages(null);
        q3 q3VarC = t.c(tVar);
        h hVar = new h(tVar);
        i1 i1Var = this.f359103f;
        q3VarC.postDelayed(hVar, (i1Var == null || (lC = i1Var.c()) == null) ? 1500L : lC.longValue());
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic$doEnterAnim$1");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic$doEnterAnim$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        SnsMethodCalculate.markEndTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic$doEnterAnim$1");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic$doEnterAnim$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        m2.j("AdSlideProductItemViewLogic", "doEnterAnim onAnimationStart, index is " + this.f359101d, null);
        t tVar = this.f359102e;
        ImageView imageViewH = t.h(tVar);
        if (imageViewH != null) {
            imageViewH.setAlpha(0.0f);
        }
        ImageView imageViewG = t.g(tVar);
        if (imageViewG != null) {
            imageViewG.setTranslationX(-t.a(tVar));
        }
        ImageView imageViewG2 = t.g(tVar);
        if (imageViewG2 != null) {
            imageViewG2.setAlpha(0.0f);
        }
        SnsMethodCalculate.markStartTimeMs("access$getMProductContainer$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        SnsMethodCalculate.markEndTimeMs("access$getMProductContainer$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        ViewGroup viewGroup = tVar.f359165g;
        if (viewGroup != null) {
            viewGroup.setAlpha(0.0f);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic$doEnterAnim$1");
    }
}
