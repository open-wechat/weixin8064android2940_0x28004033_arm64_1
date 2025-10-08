package w65;

import android.animation.ValueAnimator;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.drawer.RecyclerViewDrawerSquares;

/* loaded from: classes2.dex */
public final class j implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecyclerViewDrawerSquares f389466d;

    public j(RecyclerViewDrawerSquares recyclerViewDrawerSquares) {
        this.f389466d = recyclerViewDrawerSquares;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        StringBuilder sb6 = new StringBuilder("[openDrawer] setUpdateListener height:");
        RecyclerViewDrawerSquares recyclerViewDrawerSquares = this.f389466d;
        sb6.append(recyclerViewDrawerSquares.getHeight());
        sb6.append(", translationY:");
        sb6.append(recyclerViewDrawerSquares.getTranslationY());
        m2.j("DrawerSquares", sb6.toString(), null);
        d onOpenDrawerListener = recyclerViewDrawerSquares.getOnOpenDrawerListener();
        if (onOpenDrawerListener != null) {
            onOpenDrawerListener.a((recyclerViewDrawerSquares.getTranslationY() * 1.0f) / recyclerViewDrawerSquares.getHeight());
        }
    }
}
