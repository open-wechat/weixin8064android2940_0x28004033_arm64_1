package com.tencent.mapsdk.internal;

import com.tencent.map.lib.models.GeoPoint;
import com.tencent.map.lib.models.PolygonInfo;
import com.tencent.tencentmap.mapsdk.maps.model.Polygon;
import com.tencent.tencentmap.mapsdk.maps.model.PolygonOptions;
import java.util.List;

/* loaded from: classes11.dex */
public interface ap extends ao, Polygon {
    void a(PolygonOptions polygonOptions);

    PolygonInfo b();

    List<GeoPoint> c();

    GeoPoint d();

    int k_();
}
