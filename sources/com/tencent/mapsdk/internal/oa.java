package com.tencent.mapsdk.internal;

import android.graphics.Rect;
import com.tencent.tencentmap.mapsdk.maps.model.IntersectionOverlay;

/* loaded from: classes11.dex */
public final class oa extends ng<ob> implements nj, IntersectionOverlay {
    public oa(nz nzVar, ob obVar) {
        super(nzVar, obVar);
    }

    @Override // com.tencent.mapsdk.internal.nj
    public final int a() {
        return ((nz) this.f32004c).a(this.f32003b);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.IntersectionOverlay
    public final void setBounds(Rect rect) {
        ((ob) this.f32005d).setBounds(rect);
        a((oa) this.f32005d);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.IntersectionOverlay
    public final void setDarkMode(boolean z16) {
        ((ob) this.f32005d).enableDarkMode(z16);
        a((oa) this.f32005d);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.IntersectionOverlay
    public final void setData(byte[] bArr) {
        if (bArr == null) {
            return;
        }
        ((ob) this.f32005d).setData(bArr);
        a((oa) this.f32005d);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.IntersectionOverlay
    public final void setDistance(int i16) {
        ((ob) this.f32005d).setDistance(i16);
        a((oa) this.f32005d);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.IntersectionOverlay
    public final void setRoundedCorner(boolean z16) {
        ((ob) this.f32005d).enableRoundedCorner(z16);
        a((oa) this.f32005d);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.IntersectionOverlay
    public final void setVisibility(boolean z16) {
        ((ob) this.f32005d).setVisibility(z16);
        a((oa) this.f32005d);
    }
}
