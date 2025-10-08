package ph1;

import android.animation.ValueAnimator;
import com.tencent.mm.ui.widget.loading.MMProgressLoading;

/* loaded from: classes7.dex */
public final class m0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f327240d;

    public m0(z0 z0Var) {
        this.f327240d = z0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        MMProgressLoading loadingProgress = this.f327240d.getLoadingProgress();
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        loadingProgress.setProgress(((Integer) animatedValue).intValue());
    }
}
