package h03;

import com.tencent.mm.plugin.lite.map.LiteAppMapView;
import com.tencent.tencentmap.mapsdk.maps.TencentMap;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;
import com.tencent.tencentmap.mapsdk.maps.model.Polyline;
import io.flutter.plugin.common.MethodChannel;
import ph5.c1;

/* loaded from: classes11.dex */
public final class m implements TencentMap.OnPolylineClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LiteAppMapView f257256a;

    public m(LiteAppMapView liteAppMapView) {
        this.f257256a = liteAppMapView;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap.OnPolylineClickListener
    public void onPolylineClick(Polyline polyline, LatLng latLng) {
        MethodChannel methodChannel = this.f257256a.f135475e;
        if (methodChannel != null) {
            kotlin.jvm.internal.o.d(latLng);
            methodChannel.invokeMethod("clickPolyline", c1.h(new oh5.l("longitude", Double.valueOf(latLng.longitude)), new oh5.l("latitude", Double.valueOf(latLng.latitude))));
        }
    }
}
