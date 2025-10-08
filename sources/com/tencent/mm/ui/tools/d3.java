package com.tencent.mm.ui.tools;

import android.view.animation.AlphaAnimation;
import android.view.animation.Transformation;

/* loaded from: classes3.dex */
public class d3 extends AlphaAnimation {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i3 f197077d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d3(n3 n3Var, float f16, float f17, i3 i3Var) {
        super(f16, f17);
        this.f197077d = i3Var;
    }

    @Override // android.view.animation.AlphaAnimation, android.view.animation.Animation
    public void applyTransformation(float f16, Transformation transformation) {
        i3 i3Var = this.f197077d;
        if (i3Var instanceof j3) {
            ((j3) i3Var).b(f16);
        }
        super.applyTransformation(f16, transformation);
    }
}
