package com.tencent.mapsdk.internal;

import android.view.animation.Interpolator;

/* loaded from: classes3.dex */
public final class ju implements Interpolator {
    public ju() {
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f16) {
        return f16 * f16;
    }

    private ju(byte b16) {
    }
}
