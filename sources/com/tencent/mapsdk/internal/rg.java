package com.tencent.mapsdk.internal;

import com.tencent.tencentmap.mapsdk.maps.model.TileOverlayOptions;
import com.tencent.tencentmap.mapsdk.maps.model.TileProvider;

/* loaded from: classes11.dex */
public final class rg {

    /* renamed from: a */
    private re f32592a;

    public rg(re reVar) {
        this.f32592a = reVar;
    }

    public final qz a(TileOverlayOptions tileOverlayOptions) {
        TileProvider tileProvider = tileOverlayOptions.getTileProvider();
        qz rfVar = tileProvider != null ? tileProvider instanceof ro ? new rf(this.f32592a, tileOverlayOptions) : tileProvider instanceof sq ? new rh(this.f32592a, tileOverlayOptions) : new qz(this.f32592a, tileOverlayOptions) : null;
        this.f32592a.a(rfVar);
        return rfVar;
    }
}
