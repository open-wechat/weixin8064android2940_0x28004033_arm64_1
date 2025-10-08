package com.tencent.mapsdk.internal;

import android.graphics.Rect;
import com.tencent.map.lib.models.AccessibleTouchItem;
import com.tencent.map.lib.models.GeoPoint;
import com.tencent.mapsdk.vector.VectorMap;
import com.tencent.tencentmap.mapsdk.maps.TencentMap;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;
import com.tencent.tencentmap.mapsdk.maps.model.MapPoi;

/* loaded from: classes11.dex */
public final class pv extends AccessibleTouchItem {

    /* renamed from: a, reason: collision with root package name */
    private MapPoi f32222a;

    /* renamed from: b, reason: collision with root package name */
    private tr f32223b;

    public pv(tr trVar, MapPoi mapPoi) {
        this.f32222a = mapPoi;
        this.f32223b = trVar;
    }

    @Override // com.tencent.map.lib.models.AccessibleTouchItem
    public final Rect getBounds() {
        fu fuVarA = ((VectorMap) this.f32223b.e_).getProjection().a(GeoPoint.from(new LatLng(this.f32222a.getLatitude(), this.f32222a.getLongitude())));
        return new Rect((int) (fuVarA.f30905a - (hn.o() * 20.0f)), (int) (fuVarA.f30906b - (hn.o() * 20.0f)), (int) (fuVarA.f30905a + (hn.o() * 20.0f)), (int) (fuVarA.f30906b + (hn.o() * 20.0f)));
    }

    @Override // com.tencent.map.lib.models.AccessibleTouchItem
    public final String getContentDescription() {
        return this.f32222a.getName();
    }

    @Override // com.tencent.map.lib.models.AccessibleTouchItem
    public final void onClick() {
        TencentMap.OnMapPoiClickListener onMapPoiClickListener;
        tr trVar = this.f32223b;
        if (trVar == null || (onMapPoiClickListener = trVar.f33624w) == null) {
            return;
        }
        MapPoi mapPoi = new MapPoi();
        mapPoi.position = new LatLng(this.f32222a.getLatitude(), this.f32222a.getLongitude());
        mapPoi.name = this.f32222a.getName();
        onMapPoiClickListener.onClicked(mapPoi);
    }
}
