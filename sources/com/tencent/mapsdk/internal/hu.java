package com.tencent.mapsdk.internal;

import android.view.animation.Interpolator;
import com.tencent.tencentmap.mapsdk.maps.model.IAlphaAnimation;

/* loaded from: classes11.dex */
public final class hu extends hv implements IAlphaAnimation {
    public hu(float f16, float f17) {
        if (this.f31299a == null) {
            this.f31299a = new il(f16, f17);
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.Animation
    public final void setDuration(long j16) {
        im imVar = this.f31299a;
        if (imVar == null) {
            return;
        }
        imVar.a(j16);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.Animation
    public final void setInterpolator(Interpolator interpolator) {
        im imVar = this.f31299a;
        if (imVar == null || interpolator == null) {
            return;
        }
        imVar.f31346f = interpolator;
    }
}
