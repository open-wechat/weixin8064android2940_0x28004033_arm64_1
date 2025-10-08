package wu3;

import android.animation.Animator;
import android.view.View;
import com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.OverScrollRecyclerView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public final class g1 extends cv3.f {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f417383e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f417384f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f417385g;

    public g1(h1 h1Var, kotlin.jvm.internal.h0 h0Var, kotlin.jvm.internal.h0 h0Var2) {
        this.f417383e = h1Var;
        this.f417384f = h0Var;
        this.f417385g = h0Var2;
    }

    @Override // cv3.f, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic$startAnim$2");
        kotlin.jvm.internal.o.g(animation, "animation");
        m2.j("SplashCardLogic", "onAnimationEnd, isCanceled=" + this.f206450d, null);
        SnsMethodCalculate.markStartTimeMs("access$setMIsPlayingAnim$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
        h1 h1Var = this.f417383e;
        h1Var.f417398l = false;
        SnsMethodCalculate.markEndTimeMs("access$setMIsPlayingAnim$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
        if (this.f206450d) {
            SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic$startAnim$2");
            return;
        }
        View viewA = h1.a(h1Var);
        if (viewA != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList);
            ie0.a.d(viewA, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/timeline/item/lookbookcard/SplashCardLogic$startAnim$2", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewA.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(viewA, "com/tencent/mm/plugin/sns/ad/timeline/item/lookbookcard/SplashCardLogic$startAnim$2", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        kotlin.jvm.internal.h0 h0Var = this.f417384f;
        OverScrollRecyclerView overScrollRecyclerView = (OverScrollRecyclerView) h0Var.f292782d;
        if (overScrollRecyclerView != null) {
            overScrollRecyclerView.setAlpha(1.0f);
        }
        OverScrollRecyclerView overScrollRecyclerView2 = (OverScrollRecyclerView) h0Var.f292782d;
        if (overScrollRecyclerView2 != null) {
            overScrollRecyclerView2.setTranslationX(0.0f);
        }
        kotlin.jvm.internal.h0 h0Var2 = this.f417385g;
        RoundedCornerFrameLayout roundedCornerFrameLayout = (RoundedCornerFrameLayout) h0Var2.f292782d;
        if (roundedCornerFrameLayout != null) {
            roundedCornerFrameLayout.setAlpha(0.0f);
        }
        RoundedCornerFrameLayout roundedCornerFrameLayout2 = (RoundedCornerFrameLayout) h0Var2.f292782d;
        if (roundedCornerFrameLayout2 != null) {
            roundedCornerFrameLayout2.setVisibility(8);
        }
        SnsMethodCalculate.markStartTimeMs("access$setRecyclerViewActive", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
        h1Var.f(true);
        SnsMethodCalculate.markEndTimeMs("access$setRecyclerViewActive", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
        h1Var.c();
        SnsMethodCalculate.markStartTimeMs("access$getMOnAnimEndAction$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
        di5.a aVar = h1Var.f417396j;
        SnsMethodCalculate.markEndTimeMs("access$getMOnAnimEndAction$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
        if (aVar != null) {
            aVar.invoke();
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic$startAnim$2");
    }

    @Override // cv3.f, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic$startAnim$2");
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f206450d = false;
        m2.j("SplashCardLogic", "onAnimationStart", null);
        View viewA = h1.a(this.f417383e);
        if (viewA != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList);
            ie0.a.d(viewA, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/timeline/item/lookbookcard/SplashCardLogic$startAnim$2", "onAnimationStart", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewA.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(viewA, "com/tencent/mm/plugin/sns/ad/timeline/item/lookbookcard/SplashCardLogic$startAnim$2", "onAnimationStart", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        OverScrollRecyclerView overScrollRecyclerView = (OverScrollRecyclerView) this.f417384f.f292782d;
        if (overScrollRecyclerView != null) {
            overScrollRecyclerView.setAlpha(1.0f);
        }
        RoundedCornerFrameLayout roundedCornerFrameLayout = (RoundedCornerFrameLayout) this.f417385g.f292782d;
        if (roundedCornerFrameLayout != null) {
            roundedCornerFrameLayout.setAlpha(1.0f);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic$startAnim$2");
    }
}
