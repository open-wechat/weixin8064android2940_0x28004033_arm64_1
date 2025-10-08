package com.tencent.mapsdk.internal;

import android.view.animation.Interpolator;
import com.tencent.tencentmap.mapsdk.maps.model.IEmergeAnimation;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;

/* loaded from: classes11.dex */
public final class hx extends hv implements IEmergeAnimation {

    /* renamed from: c, reason: collision with root package name */
    private LatLng f31304c;

    public hx(LatLng latLng) {
        this.f31304c = null;
        if (this.f31299a == null) {
            this.f31299a = new io(latLng);
        }
        this.f31304c = latLng;
    }

    private LatLng a() {
        return this.f31304c;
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
