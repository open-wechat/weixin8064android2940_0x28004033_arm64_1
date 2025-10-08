package g23;

import android.widget.LinearLayout;

/* loaded from: classes7.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f235198d;

    public i(c0 c0Var) {
        this.f235198d = c0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinearLayout linearLayoutJ3 = this.f235198d.J3();
        if (linearLayoutJ3 != null) {
            linearLayoutJ3.setVisibility(0);
        }
        c0 c0Var = this.f235198d;
        c0Var.E3(c0Var.J3(), 0.0f, 1.0f, 150L);
    }
}
