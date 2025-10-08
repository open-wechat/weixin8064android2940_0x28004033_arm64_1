package com.tencent.mapsdk.internal;

import android.view.animation.Interpolator;

/* loaded from: classes2.dex */
public final class jt implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f16) {
        double d16 = f16 / 0.5d;
        return (float) ((d16 < 1.0d ? Math.pow(d16, 3.0d) : Math.pow(d16 - 2.0d, 3.0d) + 2.0d) * 0.5d);
    }
}
