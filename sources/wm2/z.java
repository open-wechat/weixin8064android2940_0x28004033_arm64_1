package wm2;

import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.FrameLayout;

/* loaded from: classes2.dex */
public final class z extends Animation {

    /* renamed from: d */
    public final /* synthetic */ c0 f393674d;

    /* renamed from: e */
    public final /* synthetic */ int f393675e;

    public z(c0 c0Var, int i16) {
        this.f393674d = c0Var;
        this.f393675e = i16;
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f16, Transformation t16) {
        kotlin.jvm.internal.o.g(t16, "t");
        c0 c0Var = this.f393674d;
        ViewGroup.LayoutParams layoutParams = c0Var.d().getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.bottomMargin = (int) (this.f393675e * f16);
        c0Var.d().setLayoutParams(layoutParams2);
    }
}
