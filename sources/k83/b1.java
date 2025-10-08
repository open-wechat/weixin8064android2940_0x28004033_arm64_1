package k83;

import android.view.ViewTreeObserver;

/* loaded from: classes6.dex */
public class b1 implements ViewTreeObserver.OnDrawListener {

    /* renamed from: a */
    public final /* synthetic */ f1 f287311a;

    public b1(f1 f1Var) {
        this.f287311a = f1Var;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public void onDraw() {
        f1 f1Var = this.f287311a;
        if (f1Var.f287382g) {
            return;
        }
        f1Var.f287382g = true;
        r83.d.c(r83.c.i(), 0, 0, 0, 0, 0, 0, 0, 1, "", 0);
    }
}
