package com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.algo;

import com.tencent.mapsdk.raster.model.LatLng;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.Cluster;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.ClusterItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes11.dex */
public class StaticCluster<T extends ClusterItem> implements Cluster<T> {

    /* renamed from: a, reason: collision with root package name */
    public final LatLng f202076a;

    /* renamed from: b, reason: collision with root package name */
    public final List<T> f202077b = new ArrayList();

    public StaticCluster(LatLng latLng) {
        this.f202076a = latLng;
    }

    public boolean add(T t16) {
        return this.f202077b.add(t16);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof StaticCluster)) {
            return false;
        }
        StaticCluster staticCluster = (StaticCluster) obj;
        return staticCluster.f202076a.equals(this.f202076a) && staticCluster.f202077b.equals(this.f202077b);
    }

    @Override // com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.Cluster
    public Collection<T> getItems() {
        return this.f202077b;
    }

    @Override // com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.Cluster
    public LatLng getPosition() {
        return this.f202076a;
    }

    @Override // com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.Cluster
    public int getSize() {
        return this.f202077b.size();
    }

    public boolean remove(T t16) {
        return this.f202077b.remove(t16);
    }

    public String toString() {
        return "StaticCluster{mCenter=" + this.f202076a + ", mItems.size=" + this.f202077b.size() + '}';
    }
}
