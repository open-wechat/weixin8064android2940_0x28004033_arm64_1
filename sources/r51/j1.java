package r51;

import android.content.Context;
import com.tencent.mapsdk.raster.model.Marker;
import com.tencent.mapsdk.raster.model.MarkerOptions;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.tencentmap.mapsdk.map.TencentMap;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.Cluster;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.ClusterItem;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.ClusterManager;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.view.DefaultClusterRenderer;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;

/* loaded from: classes11.dex */
public class j1 extends DefaultClusterRenderer {

    /* renamed from: z */
    public final /* synthetic */ n1 f342136z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(n1 n1Var, Context context, TencentMap tencentMap, ClusterManager clusterManager) {
        super(context, tencentMap, clusterManager);
        this.f342136z = n1Var;
    }

    @Override // com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.view.DefaultClusterRenderer
    public void onBeforeClusterItemRendered(ClusterItem clusterItem, MarkerOptions markerOptions) {
        l1 l1Var = (l1) clusterItem;
        super.onBeforeClusterItemRendered(l1Var, markerOptions);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "onBeforeClusterItemRendered", null);
        int i16 = l1Var.f342154c;
        if (i16 > 0 && this.f342136z.f342207h0.contains(Integer.valueOf(i16))) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "remove clusterId:%d", Integer.valueOf(l1Var.f342154c));
            this.f342136z.O("" + l1Var.f342154c);
            this.f342136z.f342207h0.remove(Integer.valueOf(l1Var.f342154c));
            this.f342136z.f342211j0.remove(Integer.valueOf(l1Var.f342154c));
            this.f342136z.f342228s.cluster();
        }
        l1Var.f342154c = 0;
        Marker marker = getMarker((j1) l1Var);
        o2 o2Var = (o2) this.f342136z.f342213k0.get(l1Var.f342152a);
        n1.h(this.f342136z, l1Var.f342152a, markerOptions, o2Var, marker);
        x3.i(new i1(this, l1Var, o2Var, markerOptions), 200L);
    }

    @Override // com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.view.DefaultClusterRenderer
    public void onBeforeClusterRendered(Cluster cluster, MarkerOptions markerOptions) {
        n1 n1Var;
        boolean z16;
        super.onBeforeClusterRendered(cluster, markerOptions);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "onBeforeClusterRendered, cluster size:%d", Integer.valueOf(cluster.getItems().size()));
        Iterator it = cluster.getItems().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            n1Var = this.f342136z;
            if (!zHasNext) {
                break;
            }
            l1 l1Var = (l1) it.next();
            if (l1Var.f342154c > 0) {
                n1Var.O("" + l1Var.f342154c);
            }
            n1Var.O("" + l1Var.f342152a);
        }
        if (!n1Var.f342219n0) {
            markerOptions.alpha(0.0f);
        }
        if (n1Var.f342201e0 != null) {
            for (l1 l1Var2 : cluster.getItems()) {
                if (((m1) ((ConcurrentHashMap) n1Var.U).get(l1Var2.f342152a)) != null) {
                    if (l1Var2.f342154c > 0) {
                        break;
                    }
                } else {
                    z16 = false;
                    break;
                }
            }
            z16 = true;
            if (!z16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Map.DefaultTencentMapView", "don't send ClusterCreateEvent", null);
                return;
            }
            g2 g2Var = n1Var.f342201e0;
            n1Var.getClass();
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(n1Var.w(cluster, true));
            g2Var.a(jSONArray);
        }
    }
}
