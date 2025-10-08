package com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.algo;

import android.content.Context;
import com.tencent.mapsdk.raster.model.LatLng;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.a.g;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.a.h;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.a.i;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.a.j;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.Cluster;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.ClusterItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes11.dex */
public class NonHierarchicalDistanceBasedAlgorithm<T extends ClusterItem> implements Algorithm<T> {

    /* renamed from: a */
    public static final i f202061a = new i(1.0d);

    /* renamed from: b */
    public Context f202062b;

    /* renamed from: d */
    public int f202064d;

    /* renamed from: c */
    public int f202063c = 35;

    /* renamed from: e */
    public final Collection<QuadItem<T>> f202065e = new ArrayList();

    /* renamed from: f */
    public final j<QuadItem<T>> f202066f = new j<>(0.0d, 1.0d, 0.0d, 1.0d);

    public static class QuadItem<T extends ClusterItem> implements j.a, Cluster<T> {

        /* renamed from: a */
        public final T f202067a;

        /* renamed from: b */
        public final h f202068b;

        /* renamed from: c */
        public final LatLng f202069c;

        /* renamed from: d */
        public Set<T> f202070d;

        public /* synthetic */ QuadItem(ClusterItem clusterItem, AnonymousClass1 anonymousClass1) {
            this(clusterItem);
        }

        public boolean equals(Object obj) {
            if (obj instanceof QuadItem) {
                return ((QuadItem) obj).f202067a.equals(this.f202067a);
            }
            return false;
        }

        @Override // com.tencent.tencentmap.mapsdk.vector.compat.utils.a.j.a
        public h getPoint() {
            return this.f202068b;
        }

        @Override // com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.Cluster
        public LatLng getPosition() {
            return this.f202069c;
        }

        @Override // com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.Cluster
        public int getSize() {
            return 1;
        }

        public int hashCode() {
            return this.f202067a.hashCode();
        }

        public QuadItem(T t16) {
            this.f202067a = t16;
            LatLng position = t16.getPosition();
            this.f202069c = position;
            this.f202068b = NonHierarchicalDistanceBasedAlgorithm.f202061a.a(position);
            this.f202070d = Collections.singleton(t16);
        }

        @Override // com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.Cluster
        public Set<T> getItems() {
            return this.f202070d;
        }
    }

    public NonHierarchicalDistanceBasedAlgorithm(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f202062b = applicationContext;
        this.f202064d = (int) ((applicationContext.getResources().getDisplayMetrics().density * this.f202063c) + 0.5f);
    }

    @Override // com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.algo.Algorithm
    public void addItem(T t16) {
        QuadItem<T> quadItem = new QuadItem<>(t16);
        synchronized (this.f202066f) {
            this.f202065e.add(quadItem);
            this.f202066f.a((j<QuadItem<T>>) quadItem);
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.algo.Algorithm
    public void addItems(Collection<T> collection) {
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            addItem(it.next());
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.algo.Algorithm
    public void clearItems() {
        synchronized (this.f202066f) {
            this.f202065e.clear();
            this.f202066f.a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.algo.Algorithm
    public Set<? extends Cluster<T>> getClusters(double d16) {
        int i16 = 1;
        double dPow = (this.f202064d / Math.pow(2.0d, ((int) d16) + 1)) / 256.0d;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        synchronized (this.f202066f) {
            for (QuadItem<T> quadItem : this.f202065e) {
                if (!hashSet.contains(quadItem)) {
                    Collection<T> collectionA = this.f202066f.a(a(quadItem.getPoint(), dPow));
                    if (collectionA.size() == i16) {
                        hashSet2.add(quadItem);
                        hashSet.add(quadItem);
                        map.put(quadItem, Double.valueOf(0.0d));
                    } else {
                        StaticCluster staticCluster = new StaticCluster(quadItem.f202067a.getPosition());
                        hashSet2.add(staticCluster);
                        for (T t16 : collectionA) {
                            Double d17 = (Double) map.get(t16);
                            double d18 = dPow;
                            double dA = a(t16.getPoint(), quadItem.getPoint());
                            if (d17 == null) {
                                map.put(t16, Double.valueOf(dA));
                                staticCluster.add(t16.f202067a);
                                map2.put(t16, staticCluster);
                            } else if (d17.doubleValue() >= dA) {
                                ((StaticCluster) map2.get(t16)).remove(t16.f202067a);
                                map.put(t16, Double.valueOf(dA));
                                staticCluster.add(t16.f202067a);
                                map2.put(t16, staticCluster);
                            }
                            dPow = d18;
                        }
                        hashSet.addAll(collectionA);
                        dPow = dPow;
                        i16 = 1;
                    }
                }
            }
        }
        return hashSet2;
    }

    @Override // com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.algo.Algorithm
    public Collection<T> getItems() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f202066f) {
            Iterator<QuadItem<T>> it = this.f202065e.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().f202067a);
            }
        }
        return arrayList;
    }

    public int getMaxDistanceAtZoom() {
        return this.f202063c;
    }

    @Override // com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.algo.Algorithm
    public void removeItem(T t16) {
        QuadItem quadItem = new QuadItem(t16);
        synchronized (this.f202066f) {
            this.f202065e.remove(quadItem);
            this.f202066f.b(quadItem);
        }
    }

    public void setMaxDistanceAtZoom(int i16) {
        this.f202063c = i16;
        this.f202064d = (int) ((this.f202062b.getResources().getDisplayMetrics().density * this.f202063c) + 0.5f);
    }

    public final double a(h hVar, h hVar2) {
        double d16 = hVar.f202009a - hVar2.f202009a;
        double d17 = hVar.f202010b - hVar2.f202010b;
        return (d16 * d16) + (d17 * d17);
    }

    public final g a(h hVar, double d16) {
        double d17 = d16 / 2.0d;
        double d18 = hVar.f202009a;
        double d19 = d18 - d17;
        double d26 = d18 + d17;
        double d27 = hVar.f202010b;
        return new g(d19, d26, d27 - d17, d27 + d17);
    }
}
