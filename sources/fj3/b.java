package fj3;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.recordvideo.ui.drawer.MMCustomDraggableLayout;

/* loaded from: classes6.dex */
public final class b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ MMCustomDraggableLayout f229792d;

    /* renamed from: e */
    public final /* synthetic */ float f229793e;

    public b(MMCustomDraggableLayout mMCustomDraggableLayout, float f16) {
        this.f229792d = mMCustomDraggableLayout;
        this.f229793e = f16;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f229792d.k(this.f229793e, "settle");
    }
}
