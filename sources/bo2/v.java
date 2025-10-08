package bo2;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.finder.view.drawer.FinderDraggableLayout;

/* loaded from: classes2.dex */
public final class v implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderDraggableLayout f17229d;

    public v(FinderDraggableLayout finderDraggableLayout) {
        this.f17229d = finderDraggableLayout;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        FinderDraggableLayout finderDraggableLayout = this.f17229d;
        finderDraggableLayout.l(finderDraggableLayout.getTranslation(), "settle");
    }
}
