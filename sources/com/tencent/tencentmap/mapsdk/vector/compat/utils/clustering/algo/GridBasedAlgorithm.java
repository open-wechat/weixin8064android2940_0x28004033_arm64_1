package com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.algo;

import android.util.LongSparseArray;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.a.h;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.a.i;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.Cluster;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.ClusterItem;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes11.dex */
public class GridBasedAlgorithm<T extends ClusterItem> implements Algorithm<T> {

    /* renamed from: a, reason: collision with root package name */
    public final Set<T> f202060a = Collections.synchronizedSet(new HashSet());

    public static long a(long j16, double d16, double d17) {
        return (long) ((j16 * Math.floor(d16)) + Math.floor(d17));
    }

    @Override // com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.algo.Algorithm
    public void addItem(T t16) {
        this.f202060a.add(t16);
    }

    @Override // com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.algo.Algorithm
    public void addItems(Collection<T> collection) {
        this.f202060a.addAll(collection);
    }

    @Override // com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.algo.Algorithm
    public void clearItems() {
        this.f202060a.clear();
    }

    @Override // com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.algo.Algorithm
    public Set<? extends Cluster<T>> getClusters(double d16) {
        long j16;
        long jCeil = (long) Math.ceil((Math.pow(2.0d, d16) * 256.0d) / 100.0d);
        i iVar = new i(jCeil);
        HashSet hashSet = new HashSet();
        LongSparseArray longSparseArray = new LongSparseArray();
        synchronized (this.f202060a) {
            for (T t16 : this.f202060a) {
                h hVarA = iVar.a(t16.getPosition());
                long jA = a(jCeil, hVarA.f202009a, hVarA.f202010b);
                StaticCluster staticCluster = (StaticCluster) longSparseArray.get(jA);
                if (staticCluster == null) {
                    j16 = jCeil;
                    staticCluster = new StaticCluster(iVar.a(new h(Math.floor(hVarA.f202009a) + 0.5d, Math.floor(hVarA.f202010b) + 0.5d)));
                    longSparseArray.put(jA, staticCluster);
                    hashSet.add(staticCluster);
                } else {
                    j16 = jCeil;
                }
                staticCluster.add(t16);
                jCeil = j16;
            }
        }
        return hashSet;
    }

    @Override // com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.algo.Algorithm
    public Collection<T> getItems() {
        return this.f202060a;
    }

    @Override // com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.algo.Algorithm
    public void removeItem(T t16) {
        this.f202060a.remove(t16);
    }
}
