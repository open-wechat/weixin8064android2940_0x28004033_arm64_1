package com.tencent.mapsdk.internal;

import com.tencent.tencentmap.mapsdk.maps.model.BitmapDescriptor;
import com.tencent.tencentmap.mapsdk.maps.model.GroundOverlay;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;
import com.tencent.tencentmap.mapsdk.maps.model.LatLngBounds;

/* loaded from: classes11.dex */
public final class nt extends ng<nv> implements GroundOverlay {
    public nt(nu nuVar, nv nvVar) {
        super(nuVar, nvVar);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.GroundOverlay
    public final void setAlpha(float f16) {
        T t16 = this.f32005d;
        if (((nv) t16).f32026a != null) {
            ((nv) t16).f32026a.alpha(f16);
        }
        ((nv) this.f32005d).setAlpha(f16);
        a((nt) this.f32005d);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.GroundOverlay
    public final void setAnchor(float f16, float f17) {
        T t16 = this.f32005d;
        if (((nv) t16).f32026a != null) {
            ((nv) t16).f32026a.anchor(f16, f17);
        }
        ((nv) this.f32005d).a();
        a((nt) this.f32005d);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.GroundOverlay
    public final void setBitmap(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor == null) {
            return;
        }
        T t16 = this.f32005d;
        if (((nv) t16).f32026a != null) {
            ((nv) t16).f32026a.bitmap(bitmapDescriptor);
        }
        nh<T> nhVar = this.f32004c;
        if (nhVar != 0) {
            ((nv) this.f32005d).setBitmap(bitmapDescriptor.getBitmap(nhVar.a()));
        }
        a((nt) this.f32005d);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.GroundOverlay
    public final void setLatLongBounds(LatLngBounds latLngBounds) {
        T t16 = this.f32005d;
        if (((nv) t16).f32026a != null) {
            ((nv) t16).f32026a.latLngBounds(latLngBounds);
        }
        ((nv) this.f32005d).setLatLngBounds(latLngBounds);
        a((nt) this.f32005d);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.GroundOverlay
    public final void setLevel(int i16) {
        T t16 = this.f32005d;
        if (((nv) t16).f32026a != null) {
            ((nv) t16).f32026a.level(i16);
        }
        ((nv) this.f32005d).setLevel(i16);
        a((nt) this.f32005d);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.GroundOverlay
    public final void setPosition(LatLng latLng) {
        T t16 = this.f32005d;
        if (((nv) t16).f32026a != null) {
            ((nv) t16).f32026a.position(latLng);
        }
        ((nv) this.f32005d).a();
        a((nt) this.f32005d);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.GroundOverlay
    public final void setVisibility(boolean z16) {
        T t16 = this.f32005d;
        if (((nv) t16).f32026a != null) {
            ((nv) t16).f32026a.visible(z16);
        }
        ((nv) this.f32005d).setVisibility(z16);
        a((nt) this.f32005d);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.GroundOverlay
    public final void setZindex(int i16) {
        T t16 = this.f32005d;
        if (((nv) t16).f32026a != null) {
            ((nv) t16).f32026a.zIndex(i16);
        }
        ((nv) this.f32005d).setZIndex(i16);
        a((nt) this.f32005d);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.GroundOverlay
    public final void setZoom(float f16) {
        T t16 = this.f32005d;
        if (((nv) t16).f32026a != null) {
            ((nv) t16).f32026a.zoom(f16);
        }
        ((nv) this.f32005d).a();
        a((nt) this.f32005d);
    }
}
