package h03;

import com.tencent.mapsdk.raster.model.MapPoi;
import com.tencent.mm.plugin.lite.map.LiteAppMapView;
import com.tencent.tencentmap.mapsdk.map.TencentMap;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import io.flutter.plugin.common.MethodChannel;
import ph5.c1;

/* loaded from: classes11.dex */
public final class l implements TencentMap.OnMapPoiClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LiteAppMapView f257255a;

    public l(LiteAppMapView liteAppMapView) {
        this.f257255a = liteAppMapView;
    }

    @Override // com.tencent.tencentmap.mapsdk.map.TencentMap.OnMapPoiClickListener
    public void onClicked(MapPoi mapPoi) {
        MethodChannel methodChannel = this.f257255a.f135475e;
        if (methodChannel != null) {
            kotlin.jvm.internal.o.d(mapPoi);
            methodChannel.invokeMethod("clickPOI", c1.h(new oh5.l(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, mapPoi.getName()), new oh5.l("longitude", Double.valueOf(mapPoi.getPosition().getLongitude())), new oh5.l("latitude", Double.valueOf(mapPoi.getPosition().getLatitude()))));
        }
    }
}
