package o91;

import android.view.View;
import android.widget.RelativeLayout;

/* loaded from: classes7.dex */
public final class l implements View.OnLayoutChangeListener {

    /* renamed from: d */
    public final /* synthetic */ c0 f317408d;

    public l(c0 c0Var) {
        this.f317408d = c0Var;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        kotlin.jvm.internal.o.g(view, "view");
        view.removeOnLayoutChangeListener(this);
        c0 c0Var = this.f317408d;
        RelativeLayout relativeLayout = c0Var.f317379x;
        if (relativeLayout != null) {
            relativeLayout.getViewTreeObserver().addOnPreDrawListener(new j(relativeLayout, c0Var));
        } else {
            kotlin.jvm.internal.o.o("mRootView");
            throw null;
        }
    }
}
