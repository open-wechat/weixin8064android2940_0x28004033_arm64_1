package com.tencent.mm.plugin.finder.view;

import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.Transformation;

/* loaded from: classes3.dex */
public final class yq extends Animation {

    /* renamed from: d */
    public final float f125395d = 1.0f;

    /* renamed from: e */
    public final /* synthetic */ SpringBackLayout f125396e;

    public yq(SpringBackLayout springBackLayout) {
        this.f125396e = springBackLayout;
        springBackLayout.f123768g = true;
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f16, Transformation transformation) {
        float f17 = 0.0f + ((this.f125395d - 0.0f) * f16);
        SpringBackLayout springBackLayout = this.f125396e;
        springBackLayout.scrollBy((int) ((springBackLayout.getMaxWidth() - springBackLayout.getScrollX()) * f17), 0);
        if (f17 == 1.0f) {
            springBackLayout.f123768g = false;
        }
    }

    @Override // android.view.animation.Animation
    public void initialize(int i16, int i17, int i18, int i19) {
        super.initialize(i16, i17, i18, i19);
        setDuration(260L);
        setInterpolator(new AccelerateInterpolator());
    }
}
