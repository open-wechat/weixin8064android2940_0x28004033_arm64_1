package com.tencent.mm.ui.tools;

import android.graphics.Rect;
import android.view.View;
import android.view.animation.ScaleAnimation;
import android.view.animation.Transformation;

/* loaded from: classes3.dex */
public class c3 extends ScaleAnimation {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f197057d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n3 f197058e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3(n3 n3Var, float f16, float f17, float f18, float f19, View view, g3 g3Var) {
        super(f16, f17, f18, f19);
        this.f197058e = n3Var;
        this.f197057d = view;
    }

    @Override // android.view.animation.ScaleAnimation, android.view.animation.Animation
    public void applyTransformation(float f16, Transformation transformation) {
        n3 n3Var = this.f197058e;
        if (n3Var.f197277f != 0 && n3Var.f197278g != 0 && n3Var.f197285n == 1.0f) {
            Rect rect = new Rect();
            View view = this.f197057d;
            view.getGlobalVisibleRect(rect);
            int i16 = rect.right;
            int i17 = rect.left;
            int i18 = rect.bottom;
            int i19 = rect.top;
            int i26 = n3Var.f197289r;
            int i27 = ((i18 - i19) + i26) / 2;
            int i28 = n3Var.f197277f;
            int i29 = n3Var.f197275d;
            float f17 = 1.0f - f16;
            float f18 = n3Var.f197283l;
            int i36 = (int) ((((i28 - i29) * f17) + i29) / (1.0f - ((1.0f - f18) * f16)));
            int i37 = n3Var.f197278g;
            int i38 = n3Var.f197276e;
            int i39 = (i16 - i17) / 2;
            int i46 = (int) ((((i37 - i38) * f17) + i38) / (1.0f - ((1.0f - f18) * f16)));
            float f19 = n3Var.f197285n;
            if (f19 != 1.0f) {
                float f26 = n3Var.f197284m / f19;
                n3Var.f197283l = f26;
                i27 = (n3Var.f197287p - i19) + ((int) (i37 / 2.0f));
                i36 = (int) ((((i28 - i29) * f17) + i29) / (1.0f - ((1.0f - f26) * f16)));
                i46 = (int) ((((i37 - i38) * f17) + i38) / (1.0f - ((1.0f - f26) * f16)));
                i39 = (i16 + i17) / 2;
            }
            int i47 = i36 / 2;
            float f27 = n3Var.f197283l;
            int i48 = i46 / 2;
            view.setClipBounds(new Rect((int) ((i39 - i47) + ((n3Var.f197290s * f16) / (1.0f - ((1.0f - f27) * f16)))), (int) (((i27 - i48) - ((i26 * f17) / 2.0f)) + ((n3Var.f197292u * f16) / (1.0f - ((1.0f - f27) * f16)))), (int) ((i39 + i47) - ((n3Var.f197291t * f16) / (1.0f - ((1.0f - f27) * f16)))), (int) ((i27 + i48) - ((n3Var.f197293v * f16) / (1.0f - ((1.0f - f27) * f16))))));
        }
        super.applyTransformation(f16, transformation);
    }
}
