package com.tencent.mapsdk.internal;

import android.view.animation.Interpolator;
import com.tencent.map.lib.models.GeoPoint;
import com.tencent.tencentmap.mapsdk.maps.model.ITranslateAnimation;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;

/* loaded from: classes11.dex */
public final class ia extends hv implements ITranslateAnimation {
    public ia(LatLng latLng) {
        GeoPoint geoPointFrom = GeoPoint.from(latLng);
        if (this.f31299a == null) {
            this.f31299a = new ir(geoPointFrom);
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
