package ev3;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.OverScrollDoubleSideRecyclerView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class a0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ OverScrollDoubleSideRecyclerView f224227d;

    public a0(OverScrollDoubleSideRecyclerView overScrollDoubleSideRecyclerView) {
        this.f224227d = overScrollDoubleSideRecyclerView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.OverScrollDoubleSideRecyclerView$smoothScrollBack$animator$1$1");
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        OverScrollDoubleSideRecyclerView overScrollDoubleSideRecyclerView = this.f224227d;
        overScrollDoubleSideRecyclerView.setTranslationX(fFloatValue);
        SnsMethodCalculate.markStartTimeMs("access$getMOnOverScrollActionListener$p", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.OverScrollDoubleSideRecyclerView");
        overScrollDoubleSideRecyclerView.getClass();
        SnsMethodCalculate.markEndTimeMs("access$getMOnOverScrollActionListener$p", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.OverScrollDoubleSideRecyclerView");
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.OverScrollDoubleSideRecyclerView$smoothScrollBack$animator$1$1");
    }
}
