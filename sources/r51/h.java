package r51;

import android.location.Location;
import com.tencent.tencentmap.mapsdk.maps.CustomLocationProvider;

/* loaded from: classes11.dex */
public class h implements CustomLocationProvider.MyLocationSource {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n1 f342119a;

    public h(n1 n1Var) {
        this.f342119a = n1Var;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.CustomLocationProvider.MyLocationSource
    public Location getMyLocation() {
        n1 n1Var = this.f342119a;
        Location location = n1Var.f342242z;
        if (location != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "get MyLocation latit:%f, longtitude:%f", Double.valueOf(location.getLatitude()), Double.valueOf(n1Var.f342242z.getLongitude()));
            return n1Var.f342242z;
        }
        if (!n1Var.B) {
            n1Var.B = true;
            n1Var.A = true;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "to do get MyLocation", null);
            ((se.e) ((cd1.c) uc.f.a(cd1.c.class))).f("gcj02", n1Var.Z, n1Var.u());
        }
        return null;
    }
}
