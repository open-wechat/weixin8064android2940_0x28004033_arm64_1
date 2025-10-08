package com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.algo;

import com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.Cluster;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.ClusterItem;
import java.util.Collection;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import t0.g;

/* loaded from: classes11.dex */
public class PreCachingAlgorithmDecorator<T extends ClusterItem> implements Algorithm<T> {

    /* renamed from: a, reason: collision with root package name */
    public final Algorithm<T> f202071a;

    /* renamed from: b, reason: collision with root package name */
    public final g f202072b = new g(5);

    /* renamed from: c, reason: collision with root package name */
    public final ReadWriteLock f202073c = new ReentrantReadWriteLock();

    public class PrecacheRunnable implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final int f202074a;

        public PrecacheRunnable(int i16) {
            this.f202074a = i16;
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            try {
                Thread.sleep((long) ((Math.random() * 500.0d) + 500.0d));
            } catch (InterruptedException unused) {
            }
            PreCachingAlgorithmDecorator.this.a(this.f202074a);
        }
    }

    public PreCachingAlgorithmDecorator(Algorithm<T> algorithm) {
        this.f202071a = algorithm;
    }

    @Override // com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.algo.Algorithm
    public void addItem(T t16) {
        this.f202071a.addItem(t16);
        a();
    }

    @Override // com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.algo.Algorithm
    public void addItems(Collection<T> collection) {
        this.f202071a.addItems(collection);
        a();
    }

    @Override // com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.algo.Algorithm
    public void clearItems() {
        this.f202071a.clearItems();
        a();
    }

    public Algorithm getAlgorithm() {
        return this.f202071a;
    }

    @Override // com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.algo.Algorithm
    public Set<? extends Cluster<T>> getClusters(double d16) {
        int i16 = (int) d16;
        Set<? extends Cluster<T>> setA = a(i16);
        int i17 = i16 + 1;
        if (this.f202072b.get(Integer.valueOf(i17)) == null) {
            new Thread(new PrecacheRunnable(i17)).start();
        }
        int i18 = i16 - 1;
        if (this.f202072b.get(Integer.valueOf(i18)) == null) {
            new Thread(new PrecacheRunnable(i18)).start();
        }
        return setA;
    }

    @Override // com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.algo.Algorithm
    public Collection<T> getItems() {
        return this.f202071a.getItems();
    }

    @Override // com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.algo.Algorithm
    public void removeItem(T t16) {
        this.f202071a.removeItem(t16);
        a();
    }

    public final void a() {
        this.f202072b.evictAll();
    }

    public final Set<? extends Cluster<T>> a(int i16) {
        this.f202073c.readLock().lock();
        Set<? extends Cluster<T>> clusters = (Set) this.f202072b.get(Integer.valueOf(i16));
        this.f202073c.readLock().unlock();
        if (clusters == null) {
            this.f202073c.writeLock().lock();
            clusters = (Set) this.f202072b.get(Integer.valueOf(i16));
            if (clusters == null) {
                clusters = this.f202071a.getClusters(i16);
                this.f202072b.put(Integer.valueOf(i16), clusters);
            }
            this.f202073c.writeLock().unlock();
        }
        return clusters;
    }
}
