package r51;

import com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.Cluster;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.ClusterManager;

/* loaded from: classes11.dex */
public class t0 implements ClusterManager.OnClusterClickListener {

    /* renamed from: a */
    public final /* synthetic */ v0 f342317a;

    public t0(v0 v0Var) {
        this.f342317a = v0Var;
    }

    @Override // com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.ClusterManager.OnClusterClickListener
    public boolean onClusterClick(Cluster cluster) {
        this.f342317a.f342336f.e(cluster);
        return true;
    }
}
