package r51;

import com.tencent.mapsdk.raster.model.IndoorMapPoi;
import com.tencent.mapsdk.raster.model.MapPoi;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tencentmap.mapsdk.map.TencentMap;

/* loaded from: classes11.dex */
public class a1 implements TencentMap.OnMapPoiClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n1 f342055a;

    public a1(n1 n1Var) {
        this.f342055a = n1Var;
    }

    @Override // com.tencent.tencentmap.mapsdk.map.TencentMap.OnMapPoiClickListener
    public void onClicked(MapPoi mapPoi) {
        n1 n1Var = this.f342055a;
        if (n1Var.G != null) {
            k2 k2Var = new k2();
            k2Var.f342143a = mapPoi.getPosition().getLatitude();
            k2Var.f342144b = mapPoi.getPosition().getLongitude();
            k2Var.f342145c = mapPoi.getName();
            if (mapPoi instanceof IndoorMapPoi) {
                IndoorMapPoi indoorMapPoi = (IndoorMapPoi) mapPoi;
                if (!x8.K0(indoorMapPoi.getBuildingId())) {
                    k2Var.f342146d = indoorMapPoi.getBuildingId();
                    k2Var.f342147e = indoorMapPoi.getFloorName();
                }
            }
            n1Var.G.a(k2Var);
        }
    }
}
