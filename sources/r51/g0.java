package r51;

import com.tencent.mapsdk.raster.model.Marker;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tencentmap.mapsdk.map.TencentMap;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.Cluster;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes11.dex */
public class g0 implements TencentMap.OnMarkerClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n1 f342115a;

    public g0(n1 n1Var) {
        this.f342115a = n1Var;
    }

    @Override // com.tencent.tencentmap.mapsdk.map.TencentMap.OnMarkerClickListener
    public boolean onMarkerClick(Marker marker) {
        Marker marker2;
        if (marker == null) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "map:%s markerid:%s, onMarkerClick", this, marker.getTag());
        if (x8.K0((String) marker.getTag()) && this.f342115a.f342228s != null && ((j1) this.f342115a.f342228s.getRenderer()).getCluster(marker) != null) {
            this.f342115a.e(((j1) this.f342115a.f342228s.getRenderer()).getCluster(marker));
            return true;
        }
        if (x8.K0((String) marker.getTag())) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Map.DefaultTencentMapView", "realMarker.getTag is null, return", null);
            return false;
        }
        if (((String) marker.getTag()).endsWith("AnchorPoint")) {
            n1 n1Var = this.f342115a;
            if (n1Var.f342210j != null && n1Var.Y != null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Map.DefaultTencentMapView", "click anchor point", null);
                n1 n1Var2 = this.f342115a;
                n1Var2.f342210j.a(n1Var2.Y.getLatitude(), this.f342115a.Y.getLongitude());
            }
            return true;
        }
        m1 m1VarZ = this.f342115a.z((String) marker.getTag());
        if (m1VarZ == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Map.DefaultTencentMapView", "[onMarkerClickListener] map:%s appbrandMarker is null, return", this);
            return false;
        }
        if (this.f342115a.f342206h == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Map.DefaultTencentMapView", "[onMarkerClickListener] map:%s mapCalloutClick is null, return", this);
            return false;
        }
        if (m1VarZ.f342156b != null) {
            if (((String) marker.getTag()).endsWith("#label")) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Map.DefaultTencentMapView", "realMarker.getTag is label marker, do nothing", null);
            } else {
                m2 m2Var = m1VarZ.f342156b.f342279s;
                Marker marker3 = m1VarZ.f342161c;
                if (marker3 == null) {
                    marker3 = marker;
                }
                if (m2Var == null || m2Var.f342178n != 0 || marker3 == null) {
                    if (m2Var != null && marker3 != null) {
                        this.f342115a.a0(marker3);
                    }
                } else if (marker3.isInfoWindowShown()) {
                    marker3.hideInfoWindow();
                } else {
                    this.f342115a.a0(marker3);
                }
            }
        }
        Marker marker4 = m1VarZ.f342161c;
        if (marker4 != null) {
            marker4.set2Top();
        }
        Marker marker5 = m1VarZ.f342162d;
        if (marker5 != null) {
            marker5.set2Top();
        }
        a3 a3Var = this.f342115a.Y;
        if (a3Var != null && (marker2 = a3Var.f342076e) != null) {
            marker2.set2Top();
        }
        int i16 = m1VarZ.f342156b.f342262b;
        if (i16 <= 0) {
            if (!((String) marker.getTag()).endsWith("#label")) {
                return this.f342115a.f342206h.a(m1VarZ);
            }
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Map.DefaultTencentMapView", "realMarker.getTag is label marker, return", null);
            return this.f342115a.f342208i.a(m1VarZ);
        }
        n1 n1Var3 = this.f342115a;
        n1Var3.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "clickClusterLabelMarker", null);
        Cluster cluster = (Cluster) n1Var3.f342211j0.get(Integer.valueOf(i16));
        if (cluster != null) {
            Iterator it = cluster.getItems().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((l1) it.next()).f342154c == i16) {
                    g2 g2Var = n1Var3.f342201e0;
                    if (g2Var != null) {
                        g2Var.b(n1Var3.w(cluster, false));
                    }
                }
            }
            if (n1Var3.f342217m0) {
                LinkedList linkedList = new LinkedList();
                Iterator it5 = cluster.getItems().iterator();
                while (it5.hasNext()) {
                    linkedList.add(((l1) it5.next()).f342153b);
                }
                n1Var3.d(linkedList, 0, 0, 0, 0);
            }
        }
        return true;
    }
}
