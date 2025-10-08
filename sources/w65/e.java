package w65;

import com.tencent.mm.ui.tools.w3;
import com.tencent.mm.ui.tools.z3;
import com.tencent.mm.view.drawer.RecyclerViewDrawerSquares;

/* loaded from: classes2.dex */
public final class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ RecyclerViewDrawerSquares f389461d;

    public e(RecyclerViewDrawerSquares recyclerViewDrawerSquares) {
        this.f389461d = recyclerViewDrawerSquares;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerViewDrawerSquares recyclerViewDrawerSquares = this.f389461d;
        recyclerViewDrawerSquares.setVisibility(8);
        recyclerViewDrawerSquares.setClosing(false);
        d onOpenDrawerListener = recyclerViewDrawerSquares.getOnOpenDrawerListener();
        if (onOpenDrawerListener != null) {
            onOpenDrawerListener.c(false, false, 0);
        }
        z3 keyboardHeightProvider = recyclerViewDrawerSquares.getKeyboardHeightProvider();
        if (keyboardHeightProvider != null) {
            keyboardHeightProvider.d();
        }
        recyclerViewDrawerSquares.f200208s = false;
        w3 keyboardHeightObserver = recyclerViewDrawerSquares.getKeyboardHeightObserver();
        if (keyboardHeightObserver != null) {
            keyboardHeightObserver.n2(0, false);
        }
    }
}
