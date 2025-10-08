package com.tencent.mapsdk.internal;

import android.graphics.Rect;
import com.tencent.mapsdk.core.MapDelegate;
import com.tencent.tencentmap.mapsdk.maps.TencentMap;
import com.tencent.tencentmap.mapsdk.maps.TencentMapContext;
import com.tencent.tencentmap.mapsdk.maps.VisualSettings;

/* loaded from: classes11.dex */
public interface bd extends TencentMapContext {
    ad c();

    MapDelegate d();

    bi e();

    ey f();

    VisualSettings g();

    v h();

    tk i();

    Rect j();

    float k();

    Object l();

    int m();

    int n();

    boolean o();

    float p();

    boolean q();

    boolean r();

    TencentMap.OnMarkerCollisionStatusListener s();

    TencentMap.OnMarkerDragListener t();

    TencentMap.OnMapPoiClickListener u();

    TencentMap.OnMapClickListener v();
}
