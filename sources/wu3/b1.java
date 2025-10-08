package wu3;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.OverScrollRecyclerView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class b1 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OverScrollRecyclerView f417355d;

    public b1(OverScrollRecyclerView overScrollRecyclerView) {
        this.f417355d = overScrollRecyclerView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.OverScrollRecyclerView$smoothScrollBack$animator$1$1");
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        OverScrollRecyclerView overScrollRecyclerView = this.f417355d;
        overScrollRecyclerView.setTranslationX(fFloatValue);
        SnsMethodCalculate.markStartTimeMs("access$getMOnOverScrollActionListener$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.OverScrollRecyclerView");
        a1 a1Var = overScrollRecyclerView.f153493a2;
        SnsMethodCalculate.markEndTimeMs("access$getMOnOverScrollActionListener$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.OverScrollRecyclerView");
        if (a1Var != null) {
            ((b0) a1Var).a(-fFloatValue);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.OverScrollRecyclerView$smoothScrollBack$animator$1$1");
    }
}
