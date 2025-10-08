package n22;

import com.tencent.mm.plugin.location.model.LocationInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import wq4.kw5;

/* loaded from: classes2.dex */
public abstract class d0 {
    public static final boolean a(LocationInfo locationInfo) {
        kotlin.jvm.internal.o.g(locationInfo, "<this>");
        String poiid = locationInfo.f135923p;
        if (poiid == null) {
            return false;
        }
        kotlin.jvm.internal.o.f(poiid, "poiid");
        return wk5.i0.w(poiid, "UgcPoiEx_", false);
    }

    public static LocationInfo b(kw5 kw5Var, boolean z16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        kotlin.jvm.internal.o.g(kw5Var, "<this>");
        LocationInfo locationInfo = new LocationInfo(z16);
        locationInfo.f135915e = kw5Var.getFloat(1);
        locationInfo.f135916f = kw5Var.getFloat(0);
        locationInfo.f135927t = kw5Var.getString(19);
        locationInfo.f135923p = kw5Var.getString(5);
        locationInfo.f135920m = kw5Var.getString(3);
        locationInfo.f135918h = kw5Var.getString(4);
        locationInfo.f135925r = kw5Var.getString(17);
        locationInfo.f135924q = kw5Var.getBoolean(16);
        locationInfo.f135919i = k2.f(a3.f181960a);
        return locationInfo;
    }
}
