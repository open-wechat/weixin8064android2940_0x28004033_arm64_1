package be3;

import android.view.ViewGroup;
import androidx.cardview.widget.CardView;

/* loaded from: classes11.dex */
public final class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ f f14715d;

    public a(f fVar) {
        this.f14715d = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f fVar = this.f14715d;
        CardView cardView = fVar.f14736s;
        int width = cardView != null ? cardView.getWidth() : 0;
        if (width > 0) {
            int i16 = (int) (width / 1.77f);
            CardView cardView2 = fVar.f14736s;
            ViewGroup.LayoutParams layoutParams = cardView2 != null ? cardView2.getLayoutParams() : null;
            if (layoutParams != null) {
                layoutParams.height = i16;
            }
            CardView cardView3 = fVar.f14736s;
            if (cardView3 != null) {
                cardView3.requestLayout();
            }
        }
    }
}
