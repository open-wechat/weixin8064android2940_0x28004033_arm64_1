package lb1;

import android.view.View;

/* loaded from: classes8.dex */
public final class n3 implements View.OnLayoutChangeListener {

    /* renamed from: d */
    public final /* synthetic */ z3 f297231d;

    public n3(z3 z3Var) {
        this.f297231d = z3Var;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        int iAbs = Math.abs(i19 - i17);
        z3 z3Var = this.f297231d;
        int i36 = z3Var.f297342o;
        if (iAbs <= i36 || i36 < z3Var.f297341n) {
            return;
        }
        z3Var.f297344q.post(new m3(z3Var));
    }
}
