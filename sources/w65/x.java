package w65;

import android.animation.ValueAnimator;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.drawer.TextStatusRecyclerViewDrawerSquares;

/* loaded from: classes2.dex */
public final class x implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusRecyclerViewDrawerSquares f389481d;

    public x(TextStatusRecyclerViewDrawerSquares textStatusRecyclerViewDrawerSquares) {
        this.f389481d = textStatusRecyclerViewDrawerSquares;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        StringBuilder sb6 = new StringBuilder("[openDrawer] setUpdateListener height:");
        TextStatusRecyclerViewDrawerSquares textStatusRecyclerViewDrawerSquares = this.f389481d;
        sb6.append(textStatusRecyclerViewDrawerSquares.getHeight());
        sb6.append(", translationY:");
        sb6.append(textStatusRecyclerViewDrawerSquares.getTranslationY());
        m2.j("DrawerSquares", sb6.toString(), null);
        r onOpenDrawerListener = textStatusRecyclerViewDrawerSquares.getOnOpenDrawerListener();
        if (onOpenDrawerListener != null) {
            onOpenDrawerListener.a((textStatusRecyclerViewDrawerSquares.getTranslationY() * 1.0f) / textStatusRecyclerViewDrawerSquares.getHeight());
        }
    }
}
