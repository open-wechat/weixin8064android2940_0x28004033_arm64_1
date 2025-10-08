package com.tencent.mapsdk.internal;

import android.view.animation.Interpolator;

/* loaded from: classes2.dex */
public final class js implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f16) {
        double d16 = f16 - 1.0d;
        double d17 = d16 * d16;
        double d18 = d17 * d17;
        return (float) (1.0d - (d18 * d18));
    }
}
