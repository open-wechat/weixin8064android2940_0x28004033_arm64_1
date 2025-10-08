package com.tencent.mapsdk.internal;

import android.view.animation.Interpolator;

/* loaded from: classes3.dex */
public final class jr implements Interpolator {
    public jr() {
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f16) {
        float f17 = f16 - 1.0f;
        return (float) Math.sqrt(1.0f - (f17 * f17));
    }

    private jr(byte b16) {
    }
}
