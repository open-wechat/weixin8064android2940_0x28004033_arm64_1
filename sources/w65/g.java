package w65;

import com.tencent.mm.ui.tools.w3;
import com.tencent.mm.ui.tools.z3;
import com.tencent.mm.view.drawer.RecyclerViewDrawerSquares;

/* loaded from: classes2.dex */
public final class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ RecyclerViewDrawerSquares f389463d;

    public g(RecyclerViewDrawerSquares recyclerViewDrawerSquares) {
        this.f389463d = recyclerViewDrawerSquares;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerViewDrawerSquares recyclerViewDrawerSquares = this.f389463d;
        recyclerViewDrawerSquares.setAlpha(1.0f);
        recyclerViewDrawerSquares.setTranslationY(recyclerViewDrawerSquares.getHeight());
        recyclerViewDrawerSquares.setVisibility(8);
        recyclerViewDrawerSquares.f200208s = false;
        recyclerViewDrawerSquares.setClosing(false);
        d onOpenDrawerListener = recyclerViewDrawerSquares.getOnOpenDrawerListener();
        if (onOpenDrawerListener != null) {
            onOpenDrawerListener.c(false, false, 0);
        }
        z3 keyboardHeightProvider = recyclerViewDrawerSquares.getKeyboardHeightProvider();
        if (keyboardHeightProvider != null) {
            keyboardHeightProvider.d();
        }
        w3 keyboardHeightObserver = recyclerViewDrawerSquares.getKeyboardHeightObserver();
        if (keyboardHeightObserver != null) {
            keyboardHeightObserver.n2(0, false);
        }
    }
}
