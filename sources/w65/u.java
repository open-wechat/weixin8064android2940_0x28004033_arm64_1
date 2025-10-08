package w65;

import com.tencent.mm.ui.tools.w3;
import com.tencent.mm.ui.tools.z3;
import com.tencent.mm.view.drawer.TextStatusRecyclerViewDrawerSquares;

/* loaded from: classes2.dex */
public final class u implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ TextStatusRecyclerViewDrawerSquares f389478d;

    public u(TextStatusRecyclerViewDrawerSquares textStatusRecyclerViewDrawerSquares) {
        this.f389478d = textStatusRecyclerViewDrawerSquares;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TextStatusRecyclerViewDrawerSquares textStatusRecyclerViewDrawerSquares = this.f389478d;
        textStatusRecyclerViewDrawerSquares.setAlpha(1.0f);
        textStatusRecyclerViewDrawerSquares.setTranslationY(textStatusRecyclerViewDrawerSquares.getHeight());
        textStatusRecyclerViewDrawerSquares.setVisibility(8);
        textStatusRecyclerViewDrawerSquares.f200237s = false;
        textStatusRecyclerViewDrawerSquares.setClosing(false);
        r onOpenDrawerListener = textStatusRecyclerViewDrawerSquares.getOnOpenDrawerListener();
        if (onOpenDrawerListener != null) {
            onOpenDrawerListener.c(false, false, 0);
        }
        z3 z3Var = textStatusRecyclerViewDrawerSquares.f200233o;
        if (z3Var != null) {
            z3Var.d();
        }
        w3 keyboardHeightObserver = textStatusRecyclerViewDrawerSquares.getKeyboardHeightObserver();
        if (keyboardHeightObserver != null) {
            keyboardHeightObserver.n2(0, false);
        }
    }
}
