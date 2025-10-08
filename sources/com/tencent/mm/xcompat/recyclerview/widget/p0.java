package com.tencent.mm.xcompat.recyclerview.widget;

import android.view.animation.Interpolator;

/* loaded from: classes6.dex */
public class p0 implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f16) {
        float f17 = f16 - 1.0f;
        return (f17 * f17 * f17 * f17 * f17) + 1.0f;
    }
}
