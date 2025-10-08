package ng3;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import com.tencent.mm.plugin.profile.ui.tab.view.BizProfileTopicFlowView;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes10.dex */
public final class z implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ BizProfileTopicFlowView f311191d;

    public z(BizProfileTopicFlowView bizProfileTopicFlowView) {
        this.f311191d = bizProfileTopicFlowView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator anim) {
        kotlin.jvm.internal.o.g(anim, "anim");
        WxRecyclerView foldRecyclerView = this.f311191d.getFoldRecyclerView();
        if (foldRecyclerView != null) {
            Object animatedValue = anim.getAnimatedValue();
            kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) animatedValue).intValue();
            ViewGroup.LayoutParams layoutParams = foldRecyclerView.getLayoutParams();
            layoutParams.height = iIntValue;
            foldRecyclerView.setLayoutParams(layoutParams);
        }
    }
}
