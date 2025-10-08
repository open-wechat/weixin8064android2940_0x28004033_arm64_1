package t42;

import android.view.View;

/* loaded from: classes2.dex */
public final class z implements View.OnLayoutChangeListener {

    /* renamed from: d */
    public final /* synthetic */ f1 f361392d;

    public z(f1 f1Var) {
        this.f361392d = f1Var;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        if (i16 == i26 && i18 == i28) {
            return;
        }
        f1.F(this.f361392d);
    }
}
