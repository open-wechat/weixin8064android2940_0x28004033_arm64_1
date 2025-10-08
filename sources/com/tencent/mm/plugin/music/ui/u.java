package com.tencent.mm.plugin.music.ui;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;

/* loaded from: classes3.dex */
public class u extends Animation {

    /* renamed from: d */
    public final int f141970d;

    /* renamed from: e */
    public final int f141971e;

    /* renamed from: f */
    public final View f141972f;

    public u(v vVar, View view, int i16) {
        this.f141972f = view;
        this.f141971e = i16;
        this.f141970d = view.getHeight();
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f16, Transformation transformation) {
        int i16 = (int) (this.f141970d + ((this.f141971e - r4) * f16));
        View view = this.f141972f;
        view.getLayoutParams().height = i16;
        view.requestLayout();
    }

    @Override // android.view.animation.Animation
    public void initialize(int i16, int i17, int i18, int i19) {
        super.initialize(i16, i17, i18, i19);
    }

    @Override // android.view.animation.Animation
    public boolean willChangeBounds() {
        return true;
    }
}
