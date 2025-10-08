package r51;

import com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.algo.NonHierarchicalDistanceBasedAlgorithm;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.view.DefaultClusterRenderer;

/* loaded from: classes11.dex */
public class v0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f342334d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f342335e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n1 f342336f;

    public v0(n1 n1Var, int i16, int i17) {
        this.f342336f = n1Var;
        this.f342334d = i16;
        this.f342335e = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f342336f.f342228s == null) {
            n1 n1Var = this.f342336f;
            n1Var.f342228s = new h1(n1Var, n1Var.f342192a, n1Var.f342200e.getMap());
        }
        n1 n1Var2 = this.f342336f;
        DefaultClusterRenderer defaultClusterRenderer = n1Var2.f342230t;
        if (defaultClusterRenderer == null) {
            n1 n1Var3 = this.f342336f;
            n1Var2.f342230t = new j1(n1Var3, n1Var3.f342192a, n1Var3.f342200e.getMap(), this.f342336f.f342228s);
            this.f342336f.f342230t.setMinClusterSize(this.f342334d);
            NonHierarchicalDistanceBasedAlgorithm nonHierarchicalDistanceBasedAlgorithm = new NonHierarchicalDistanceBasedAlgorithm(this.f342336f.f342192a);
            nonHierarchicalDistanceBasedAlgorithm.setMaxDistanceAtZoom(this.f342335e);
            this.f342336f.f342228s.setAlgorithm(nonHierarchicalDistanceBasedAlgorithm);
        } else {
            defaultClusterRenderer.setMinClusterSize(this.f342334d);
            if (this.f342336f.f342228s.getAlgorithm() != null && (this.f342336f.f342228s.getAlgorithm() instanceof NonHierarchicalDistanceBasedAlgorithm)) {
                ((NonHierarchicalDistanceBasedAlgorithm) this.f342336f.f342228s.getAlgorithm()).setMaxDistanceAtZoom(this.f342335e);
            }
        }
        this.f342336f.f342228s.setOnClusterClickListener(new t0(this));
        this.f342336f.f342228s.setOnClusterItemClickListener(new u0(this));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "init map marker cluster finish", null);
        this.f342336f.f342228s.setRenderer(this.f342336f.f342230t);
        this.f342336f.f342228s.setClusterEnabled(true);
        this.f342336f.f342200e.getMap().setOnMapCameraChangeListener(this.f342336f.f342228s);
        this.f342336f.f342232u = false;
    }
}
