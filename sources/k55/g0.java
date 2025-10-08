package k55;

import android.view.ViewTreeObserver;
import android.widget.TextView;

/* loaded from: classes12.dex */
public final class g0 implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f286456d;

    public g0(k0 k0Var) {
        this.f286456d = k0Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        k0 k0Var = this.f286456d;
        if (!k0Var.A || !k0Var.f286487w) {
            return true;
        }
        Runnable runnableH = k0Var.h();
        TextView textView = k0Var.f286472h;
        textView.removeCallbacks(runnableH);
        textView.postDelayed(k0Var.h(), 100);
        return true;
    }
}
