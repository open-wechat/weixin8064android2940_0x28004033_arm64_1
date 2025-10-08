package g23;

import android.widget.LinearLayout;

/* loaded from: classes7.dex */
public final class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f235209d;

    public p(c0 c0Var) {
        this.f235209d = c0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinearLayout linearLayoutJ3 = this.f235209d.J3();
        if (linearLayoutJ3 != null) {
            linearLayoutJ3.setPressed(false);
        }
    }
}
