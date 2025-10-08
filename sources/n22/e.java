package n22;

import com.tencent.mm.plugin.finder.activity.poi.flutter.FinderFlutterPOIActivity;
import com.tencent.mm.plugin.location.model.LocationInfo;
import java.util.HashMap;
import wq4.kw5;

/* loaded from: classes2.dex */
public final class e extends r40.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final LocationInfo f308270a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FinderFlutterPOIActivity f308271b;

    public e(FinderFlutterPOIActivity finderFlutterPOIActivity) {
        this.f308271b = finderFlutterPOIActivity;
        di5.a aVar = finderFlutterPOIActivity.P;
        LocationInfo locationInfoB = aVar != null ? (LocationInfo) aVar.invoke() : null;
        if (locationInfoB == null) {
            kw5 kw5Var = finderFlutterPOIActivity.f96081u;
            locationInfoB = kw5Var != null ? d0.b(kw5Var, false, 1, null) : null;
        } else if (locationInfoB.f135923p == null) {
            kw5 kw5Var2 = finderFlutterPOIActivity.f96081u;
            if ((kw5Var2 != null ? kw5Var2.getString(5) : null) != null) {
                kw5 kw5Var3 = finderFlutterPOIActivity.f96081u;
                locationInfoB.f135923p = kw5Var3 != null ? kw5Var3.getString(5) : null;
            }
        }
        this.f308270a = locationInfoB == null ? new LocationInfo() : locationInfoB;
    }

    public final void a(String str) {
        HashMap map = new HashMap();
        map.put("view_id", str);
        this.f308271b.S3("view_clk", map);
    }
}
