package tw4;

import android.app.Dialog;

/* loaded from: classes6.dex */
public class x0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f367864d;

    /* renamed from: e */
    public final /* synthetic */ y0 f367865e;

    public x0(y0 y0Var, int i16) {
        this.f367865e = y0Var;
        this.f367864d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        y0 y0Var = this.f367865e;
        ((Dialog) y0Var.f367874d.getTag()).dismiss();
        z0 z0Var = y0Var.f367875e;
        if (z0Var != null) {
            z0Var.a(this.f367864d);
        }
    }
}
