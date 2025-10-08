package rs3;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.ScrollableFrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class v implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ ScrollableFrameLayout f349238d;

    public v(ScrollableFrameLayout scrollableFrameLayout) {
        this.f349238d = scrollableFrameLayout;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.ScrollableFrameLayout$doAnimation$1$2");
        kotlin.jvm.internal.o.g(it, "it");
        ScrollableFrameLayout scrollableFrameLayout = this.f349238d;
        t uiEventListener = scrollableFrameLayout.getUiEventListener();
        if (uiEventListener != null) {
            uiEventListener.b(scrollableFrameLayout.getTranslationY());
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.ScrollableFrameLayout$doAnimation$1$2");
    }
}
