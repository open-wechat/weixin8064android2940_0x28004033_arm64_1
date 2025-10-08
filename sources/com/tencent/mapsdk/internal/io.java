package com.tencent.mapsdk.internal;

import android.view.animation.Interpolator;
import com.tencent.mapsdk.internal.im;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;

/* loaded from: classes11.dex */
public final class io extends im {

    /* renamed from: i, reason: collision with root package name */
    public LatLng f31351i;

    public io(LatLng latLng) {
        this.f31351i = latLng;
    }

    private LatLng c() {
        return this.f31351i;
    }

    @Override // com.tencent.mapsdk.internal.im
    public final void a(float f16, Interpolator interpolator) {
        float interpolation = interpolator.getInterpolation(f16);
        im.b bVar = this.f31348h;
        if (bVar != null) {
            bVar.b(interpolation);
        }
    }
}
