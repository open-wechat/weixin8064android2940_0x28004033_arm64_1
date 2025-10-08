package h03;

import com.tencent.mapsdk.raster.model.CameraPosition;
import com.tencent.mapsdk.raster.model.LatLng;
import com.tencent.mapsdk.raster.model.LatLngBounds;
import com.tencent.mm.plugin.lite.map.LiteAppMapView;
import com.tencent.tencentmap.mapsdk.map.MapView;
import com.tencent.tencentmap.mapsdk.map.TencentMap;
import io.flutter.plugin.common.MethodChannel;
import ph5.c1;

/* loaded from: classes11.dex */
public final class j implements TencentMap.OnMapCameraChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LiteAppMapView f257253a;

    public j(LiteAppMapView liteAppMapView) {
        this.f257253a = liteAppMapView;
    }

    @Override // com.tencent.tencentmap.mapsdk.map.TencentMap.OnMapCameraChangeListener
    public void onCameraChange(CameraPosition cameraPosition) {
    }

    @Override // com.tencent.tencentmap.mapsdk.map.TencentMap.OnMapCameraChangeListener
    public void onCameraChangeFinish(CameraPosition cameraPosition) {
        LatLng target;
        LatLng target2;
        LiteAppMapView liteAppMapView = this.f257253a;
        liteAppMapView.f135480m = (cameraPosition == null || (target2 = cameraPosition.getTarget()) == null) ? liteAppMapView.f135480m : target2.getLatitude();
        liteAppMapView.f135479i = (cameraPosition == null || (target = cameraPosition.getTarget()) == null) ? liteAppMapView.f135479i : target.getLongitude();
        liteAppMapView.f135487t = (cameraPosition != null ? Float.valueOf(cameraPosition.getBearing()) : Double.valueOf(liteAppMapView.f135487t)).doubleValue();
        liteAppMapView.f135481n = (cameraPosition != null ? Float.valueOf(cameraPosition.getZoom()) : Double.valueOf(liteAppMapView.f135481n)).doubleValue();
        liteAppMapView.f135488u = (cameraPosition != null ? Float.valueOf(cameraPosition.getSkew()) : Double.valueOf(liteAppMapView.f135488u)).doubleValue();
        MapView mapView = liteAppMapView.f135477g;
        kotlin.jvm.internal.o.d(mapView);
        LatLngBounds latLngBounds = mapView.getProjection().getVisibleRegion().getLatLngBounds();
        MethodChannel methodChannel = liteAppMapView.f135475e;
        if (methodChannel != null) {
            methodChannel.invokeMethod("regionChange", c1.h(new oh5.l("northeast", c1.h(new oh5.l("latitude", Double.valueOf(latLngBounds.getNortheast().getLatitude())), new oh5.l("longitude", Double.valueOf(latLngBounds.getNortheast().getLongitude())))), new oh5.l("southwest", c1.h(new oh5.l("latitude", Double.valueOf(latLngBounds.getSouthwest().getLatitude())), new oh5.l("longitude", Double.valueOf(latLngBounds.getSouthwest().getLongitude()))))));
        }
    }
}
