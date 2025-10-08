package h03;

import com.tencent.mapsdk.raster.model.LatLng;
import com.tencent.mm.plugin.lite.map.LiteAppMapView;
import com.tencent.tencentmap.mapsdk.map.TencentMap;
import io.flutter.plugin.common.MethodChannel;
import ph5.c1;

/* loaded from: classes11.dex */
public final class k implements TencentMap.OnMapClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LiteAppMapView f257254a;

    public k(LiteAppMapView liteAppMapView) {
        this.f257254a = liteAppMapView;
    }

    @Override // com.tencent.tencentmap.mapsdk.map.TencentMap.OnMapClickListener
    public void onMapClick(LatLng latLng) {
        MethodChannel methodChannel = this.f257254a.f135475e;
        if (methodChannel != null) {
            kotlin.jvm.internal.o.d(latLng);
            methodChannel.invokeMethod("clickMap", c1.h(new oh5.l("longitude", Double.valueOf(latLng.getLongitude())), new oh5.l("latitude", Double.valueOf(latLng.getLatitude()))));
        }
    }
}
