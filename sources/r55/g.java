package r55;

import android.view.View;
import android.view.ViewTreeObserver;

/* loaded from: classes7.dex */
public class g implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f342621d;

    public g(t tVar) {
        this.f342621d = tVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        t tVar = this.f342621d;
        if (!tVar.G) {
            return true;
        }
        tVar.G = false;
        Runnable runnable = tVar.O;
        View view = tVar.f342664f;
        view.removeCallbacks(runnable);
        view.postDelayed(runnable, 100);
        return true;
    }
}
