package vi2;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.FrameLayout;

/* loaded from: classes2.dex */
public final class q extends Animation {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f382359d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f382360e;

    public q(r rVar, int i16) {
        this.f382359d = rVar;
        this.f382360e = i16;
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f16, Transformation t16) {
        kotlin.jvm.internal.o.g(t16, "t");
        r rVar = this.f382359d;
        View view = rVar.f382365a;
        ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        int i16 = this.f382360e;
        layoutParams2.bottomMargin = (int) (i16 > 0 ? i16 * f16 : Math.abs(i16) * (1 - f16));
        rVar.f382365a.setLayoutParams(layoutParams2);
    }
}
