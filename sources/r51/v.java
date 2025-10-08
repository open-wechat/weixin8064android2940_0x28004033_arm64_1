package r51;

import com.tencent.mapsdk.raster.model.Marker;
import com.tencent.tencentmap.mapsdk.map.TencentMap;

/* loaded from: classes11.dex */
public class v implements TencentMap.OnInfoWindowClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n1 f342333a;

    public v(n1 n1Var) {
        this.f342333a = n1Var;
    }

    @Override // com.tencent.tencentmap.mapsdk.map.TencentMap.OnInfoWindowClickListener
    public void onInfoWindowClick(Marker marker) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "onInfoWindowClick", null);
        if (marker == null) {
            return;
        }
        String str = (String) marker.getTag();
        n1 n1Var = this.f342333a;
        m1 m1VarZ = n1Var.z(str);
        if (m1VarZ == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Map.DefaultTencentMapView", "[onInfoWindowClick] map:%s appbrandMarker is null, return", this);
            return;
        }
        b2 b2Var = n1Var.f342204g;
        if (b2Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Map.DefaultTencentMapView", "[onInfoWindowClick] map:%s mapCalloutClick is null, return", this);
        } else {
            b2Var.a(m1VarZ);
        }
    }
}
