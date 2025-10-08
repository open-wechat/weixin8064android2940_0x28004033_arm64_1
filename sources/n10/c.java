package n10;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* loaded from: classes3.dex */
public final class c implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f308104d;

    public c(g gVar) {
        this.f308104d = gVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        g gVar = this.f308104d;
        gVar.I3().c().getViewTreeObserver().removeOnGlobalLayoutListener(this);
        ViewGroup.LayoutParams layoutParams = gVar.I3().c().getLayoutParams();
        if (layoutParams != null) {
            int height = gVar.I3().c().getHeight();
            oh5.g gVar2 = gVar.f308112e;
            if (height > ((Number) ((oh5.n) gVar2).getValue()).intValue()) {
                layoutParams.height = ((Number) ((oh5.n) gVar2).getValue()).intValue();
                gVar.I3().c().setLayoutParams(layoutParams);
                gVar.I3().c().postInvalidate();
            }
        }
    }
}
