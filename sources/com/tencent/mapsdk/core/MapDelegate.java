package com.tencent.mapsdk.core;

import android.view.ViewGroup;
import com.tencent.mapsdk.internal.bu;
import com.tencent.tencentmap.mapsdk.maps.BaseMapView;
import com.tencent.tencentmap.mapsdk.maps.TencentMap;
import com.tencent.tencentmap.mapsdk.maps.TencentMapContext;
import java.lang.ref.WeakReference;

/* loaded from: classes11.dex */
public interface MapDelegate<C extends TencentMapContext, M extends TencentMap, V extends bu> extends BaseMapView.MapViewProxy {
    M createMap(C c16);

    V createMapView(C c16, ViewGroup viewGroup);

    @Override // com.tencent.tencentmap.mapsdk.maps.BaseMapView.MapViewProxy
    M getMap();

    C getMapContext();

    WeakReference<V> getMapRenderView();
}
