package io2;

import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.FrameLayout;

/* loaded from: classes2.dex */
public final class o extends Animation {

    /* renamed from: d */
    public final /* synthetic */ p f271728d;

    /* renamed from: e */
    public final /* synthetic */ int f271729e;

    public o(p pVar, int i16) {
        this.f271728d = pVar;
        this.f271729e = i16;
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f16, Transformation t16) {
        kotlin.jvm.internal.o.g(t16, "t");
        p pVar = this.f271728d;
        ViewGroup.LayoutParams layoutParams = pVar.f271733g.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.bottomMargin = (int) (this.f271729e * f16);
        pVar.f271733g.setLayoutParams(layoutParams2);
    }
}
