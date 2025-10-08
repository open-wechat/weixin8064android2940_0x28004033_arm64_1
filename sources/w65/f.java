package w65;

import android.animation.ValueAnimator;
import com.tencent.mm.view.drawer.RecyclerViewDrawerSquares;

/* loaded from: classes2.dex */
public final class f implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ RecyclerViewDrawerSquares f389462d;

    public f(RecyclerViewDrawerSquares recyclerViewDrawerSquares) {
        this.f389462d = recyclerViewDrawerSquares;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        RecyclerViewDrawerSquares recyclerViewDrawerSquares = this.f389462d;
        recyclerViewDrawerSquares.getHeight();
        recyclerViewDrawerSquares.getTranslationY();
        d onOpenDrawerListener = recyclerViewDrawerSquares.getOnOpenDrawerListener();
        if (onOpenDrawerListener != null) {
            onOpenDrawerListener.a((recyclerViewDrawerSquares.getTranslationY() * 1.0f) / recyclerViewDrawerSquares.getHeight());
        }
    }
}
