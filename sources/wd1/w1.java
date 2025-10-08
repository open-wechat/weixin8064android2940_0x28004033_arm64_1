package wd1;

import android.view.View;

/* loaded from: classes8.dex */
public final class w1 implements View.OnLayoutChangeListener {

    /* renamed from: d */
    public final /* synthetic */ z1 f390769d;

    public w1(z1 z1Var) {
        this.f390769d = z1Var;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        int iAbs = Math.abs(i19 - i17);
        z1 z1Var = this.f390769d;
        int i36 = z1Var.f390786i;
        if (iAbs <= i36 || i36 < z1Var.f390785h) {
            return;
        }
        z1Var.f390788n.post(new v1(z1Var));
    }
}
