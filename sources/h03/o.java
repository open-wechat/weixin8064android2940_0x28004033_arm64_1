package h03;

import android.location.Location;
import com.tencent.mm.plugin.lite.map.LiteAppMapView;
import com.tencent.tencentmap.mapsdk.maps.CustomLocationProvider;

/* loaded from: classes11.dex */
public final class o implements CustomLocationProvider.MyLocationSource {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LiteAppMapView f257258a;

    public o(LiteAppMapView liteAppMapView) {
        this.f257258a = liteAppMapView;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.CustomLocationProvider.MyLocationSource
    public Location getMyLocation() {
        LiteAppMapView liteAppMapView = this.f257258a;
        Location location = liteAppMapView.D;
        if (location == null) {
            return null;
        }
        kotlin.jvm.internal.o.d(location);
        location.getLatitude();
        Location location2 = liteAppMapView.D;
        kotlin.jvm.internal.o.d(location2);
        location2.getLongitude();
        return liteAppMapView.D;
    }
}
