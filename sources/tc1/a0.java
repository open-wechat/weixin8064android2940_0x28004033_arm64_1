package tc1;

import android.widget.LinearLayout;

/* loaded from: classes4.dex */
public final class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f363485d;

    public a0(y0 y0Var) {
        this.f363485d = y0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y0 y0Var = this.f363485d;
        LinearLayout linearLayout = ((u0) y0Var).f363566d;
        if (linearLayout == null) {
            return;
        }
        linearLayout.setGravity(1 < ((u0) y0Var).f363568f.getLineCount() ? 48 : 16);
    }
}
