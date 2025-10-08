package bo2;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.finder.view.drawer.FinderDraggableLayout;

/* loaded from: classes2.dex */
public final class t implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderDraggableLayout f17226d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f17227e;

    public t(FinderDraggableLayout finderDraggableLayout, float f16) {
        this.f17226d = finderDraggableLayout;
        this.f17227e = f16;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f17226d.l(this.f17227e, "settle");
    }
}
