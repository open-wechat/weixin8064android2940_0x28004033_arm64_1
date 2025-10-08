package w65;

import android.view.animation.DecelerateInterpolator;
import com.tencent.mm.view.drawer.TextStatusRecyclerViewDrawerSquares;
import oh5.f0;

/* loaded from: classes2.dex */
public final class y extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ TextStatusRecyclerViewDrawerSquares f389482d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(TextStatusRecyclerViewDrawerSquares textStatusRecyclerViewDrawerSquares) {
        super(1);
        this.f389482d = textStatusRecyclerViewDrawerSquares;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        di5.a it = (di5.a) obj;
        kotlin.jvm.internal.o.g(it, "it");
        TextStatusRecyclerViewDrawerSquares textStatusRecyclerViewDrawerSquares = this.f389482d;
        if (!textStatusRecyclerViewDrawerSquares.isClosing) {
            textStatusRecyclerViewDrawerSquares.clearAnimation();
            textStatusRecyclerViewDrawerSquares.animate().cancel();
            textStatusRecyclerViewDrawerSquares.animate().setInterpolator(new DecelerateInterpolator(1.5f)).translationY(0.0f).withEndAction(new w(it)).setUpdateListener(new x(textStatusRecyclerViewDrawerSquares)).setDuration(300L).start();
        }
        return f0.f319900a;
    }
}
