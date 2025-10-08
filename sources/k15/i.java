package k15;

import android.animation.ValueAnimator;
import com.tencent.mm.ui.halfscreen.custom.CircleToSearchDraggableLayout;

/* loaded from: classes3.dex */
public final class i implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CircleToSearchDraggableLayout f285657d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f285658e;

    public i(CircleToSearchDraggableLayout circleToSearchDraggableLayout, di5.l lVar) {
        this.f285657d = circleToSearchDraggableLayout;
        this.f285658e = lVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Integer num = animatedValue instanceof Integer ? (Integer) animatedValue : null;
        int iIntValue = num != null ? num.intValue() : 0;
        CircleToSearchDraggableLayout circleToSearchDraggableLayout = this.f285657d;
        circleToSearchDraggableLayout.f195668m = iIntValue;
        circleToSearchDraggableLayout.requestLayout();
        di5.l dragTranslationListener = circleToSearchDraggableLayout.getDragTranslationListener();
        if (dragTranslationListener != null) {
            dragTranslationListener.invoke(Float.valueOf((circleToSearchDraggableLayout.getMDialogHeight() - iIntValue) / circleToSearchDraggableLayout.getMDialogHeight()));
        }
        di5.l lVar = this.f285658e;
        if (lVar != null) {
        }
    }
}
