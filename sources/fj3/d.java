package fj3;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.recordvideo.ui.drawer.MMCustomDraggableLayout;

/* loaded from: classes6.dex */
public final class d implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ MMCustomDraggableLayout f229795d;

    public d(MMCustomDraggableLayout mMCustomDraggableLayout) {
        this.f229795d = mMCustomDraggableLayout;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        MMCustomDraggableLayout mMCustomDraggableLayout = this.f229795d;
        mMCustomDraggableLayout.k(mMCustomDraggableLayout.getTranslation(), "settle");
    }
}
