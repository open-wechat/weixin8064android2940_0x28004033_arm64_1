package r51;

import android.text.TextUtils;
import com.tencent.mapsdk.raster.model.Marker;
import com.tencent.mapsdk.raster.model.MarkerOptions;
import com.tencent.tencentmap.mapsdk.maps.model.MarkerCollisionItem;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public class i1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f342130d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o2 f342131e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MarkerOptions f342132f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ j1 f342133g;

    public i1(j1 j1Var, l1 l1Var, o2 o2Var, MarkerOptions markerOptions) {
        this.f342133g = j1Var;
        this.f342130d = l1Var;
        this.f342131e = o2Var;
        this.f342132f = markerOptions;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2 m2Var;
        j1 j1Var = this.f342133g;
        l1 l1Var = this.f342130d;
        Marker marker = j1Var.getMarker((j1) l1Var);
        m1 m1Var = (m1) ((ConcurrentHashMap) j1Var.f342136z.U).get(l1Var.f342152a);
        if (m1Var != null && m1Var.f342161c == null && marker != null) {
            m1Var.f342161c = marker;
        }
        int i16 = l1Var.f342154c;
        o2 o2Var = this.f342131e;
        if (i16 == 0 && m1Var != null) {
            j1Var.f342136z.o(l1Var.f342152a, o2Var, m1Var);
            if (o2Var != null && (m2Var = o2Var.f342279s) != null && m2Var.f342178n == 1) {
                j1Var.f342136z.a0(marker);
            }
        }
        if (marker != null && o2Var != null) {
            if (TextUtils.isEmpty(o2Var.f342277q) || !o2Var.f342277q.equals("withLabel")) {
                marker.setCollisions(MarkerCollisionItem.NONE);
            } else {
                marker.setCollisions(MarkerCollisionItem.POI);
            }
        }
        n1.h(j1Var.f342136z, l1Var.f342152a, this.f342132f, o2Var, marker);
    }
}
