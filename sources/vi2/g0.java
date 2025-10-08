package vi2;

import android.view.View;
import android.widget.FrameLayout;

/* loaded from: classes2.dex */
public final class g0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f382250d;

    public g0(u0 u0Var) {
        this.f382250d = u0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        u0 u0Var = this.f382250d;
        View decorView = u0Var.getActivity().getWindow().getDecorView();
        kotlin.jvm.internal.o.e(decorView, "null cannot be cast to non-null type android.widget.FrameLayout");
        ((FrameLayout) decorView).addView(u0Var.G, layoutParams);
        u0Var.getActivity().getWindow().getDecorView().post(new f0(u0Var));
    }
}
