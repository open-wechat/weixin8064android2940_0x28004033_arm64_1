package w65;

import android.view.animation.DecelerateInterpolator;
import com.tencent.mm.view.drawer.RecyclerViewDrawerSquares;
import oh5.f0;

/* loaded from: classes2.dex */
public final class k extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ RecyclerViewDrawerSquares f389467d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(RecyclerViewDrawerSquares recyclerViewDrawerSquares) {
        super(1);
        this.f389467d = recyclerViewDrawerSquares;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        di5.a it = (di5.a) obj;
        kotlin.jvm.internal.o.g(it, "it");
        RecyclerViewDrawerSquares recyclerViewDrawerSquares = this.f389467d;
        if (!recyclerViewDrawerSquares.isClosing) {
            recyclerViewDrawerSquares.clearAnimation();
            recyclerViewDrawerSquares.animate().cancel();
            recyclerViewDrawerSquares.animate().setInterpolator(new DecelerateInterpolator(1.5f)).translationY(0.0f).withEndAction(new i(it)).setUpdateListener(new j(recyclerViewDrawerSquares)).setDuration(300L).start();
        }
        return f0.f319900a;
    }
}
