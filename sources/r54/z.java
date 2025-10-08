package r54;

import android.view.View;

/* loaded from: classes6.dex */
public final class z implements View.OnLayoutChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f342613d;

    public z(a0 a0Var) {
        this.f342613d = a0Var;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        if (i29 - i27 != view.getHeight()) {
            this.f342613d.getClass();
        }
    }
}
