package com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering;

import android.content.Context;
import android.os.AsyncTask;
import android.view.View;
import com.tencent.mapsdk.raster.model.CameraPosition;
import com.tencent.mapsdk.raster.model.LatLng;
import com.tencent.mapsdk.raster.model.Marker;
import com.tencent.tencentmap.mapsdk.map.TencentMap;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.MarkerManager;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.ClusterItem;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.algo.Algorithm;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.algo.NonHierarchicalDistanceBasedAlgorithm;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.algo.PreCachingAlgorithmDecorator;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.view.ClusterRenderer;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.view.DefaultClusterRenderer;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes11.dex */
public class ClusterManager<T extends ClusterItem> implements TencentMap.OnMapCameraChangeListener, TencentMap.OnMarkerClickListener, TencentMap.OnInfoWindowClickListener, TencentMap.InfoWindowAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final MarkerManager f202039a;

    /* renamed from: b, reason: collision with root package name */
    public final MarkerManager.Collection f202040b;

    /* renamed from: c, reason: collision with root package name */
    public final MarkerManager.Collection f202041c;

    /* renamed from: d, reason: collision with root package name */
    public Algorithm<T> f202042d;

    /* renamed from: e, reason: collision with root package name */
    public final ReadWriteLock f202043e;

    /* renamed from: f, reason: collision with root package name */
    public ClusterRenderer<T> f202044f;

    /* renamed from: g, reason: collision with root package name */
    public TencentMap f202045g;

    /* renamed from: h, reason: collision with root package name */
    public CameraPosition f202046h;

    /* renamed from: i, reason: collision with root package name */
    public ClusterManager<T>.a f202047i;

    /* renamed from: j, reason: collision with root package name */
    public final ReadWriteLock f202048j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f202049k;

    /* renamed from: l, reason: collision with root package name */
    public OnClusterItemClickListener<T> f202050l;

    /* renamed from: m, reason: collision with root package name */
    public OnClusterInfoWindowClickListener<T> f202051m;

    /* renamed from: n, reason: collision with root package name */
    public ClusterInfoWindowAdapter<T> f202052n;

    /* renamed from: o, reason: collision with root package name */
    public OnClusterItemInfoWindowClickListener<T> f202053o;

    /* renamed from: p, reason: collision with root package name */
    public OnClusterClickListener<T> f202054p;

    /* renamed from: q, reason: collision with root package name */
    public ClusterItemInfoWindowAdapter<T> f202055q;

    public interface ClusterInfoWindowAdapter<T extends ClusterItem> {
        View getInfoContents(Cluster<T> cluster);

        View getInfoWindow(Cluster<T> cluster);

        View getInfoWindowPressState(Cluster<T> cluster);
    }

    public interface ClusterItemInfoWindowAdapter<T extends ClusterItem> {
        View getInfoContents(T t16);

        View getInfoWindow(T t16);

        View getInfoWindowPressState(T t16);
    }

    public interface OnClusterClickListener<T extends ClusterItem> {
        boolean onClusterClick(Cluster<T> cluster);
    }

    public interface OnClusterInfoWindowClickListener<T extends ClusterItem> {
        void onClusterInfoWindowClick(Cluster<T> cluster);
    }

    public interface OnClusterItemClickListener<T extends ClusterItem> {
        boolean onClusterItemClick(T t16);
    }

    public interface OnClusterItemInfoWindowClickListener<T extends ClusterItem> {
        void onClusterItemInfoWindowClick(T t16);
    }

    public class b implements Cluster<T> {

        /* renamed from: a, reason: collision with root package name */
        public T f202057a;

        /* renamed from: b, reason: collision with root package name */
        public Set<T> f202058b;

        public b(T t16) {
            this.f202057a = t16;
            this.f202058b = Collections.singleton(t16);
        }

        @Override // com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.Cluster
        public Collection<T> getItems() {
            return this.f202058b;
        }

        @Override // com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.Cluster
        public LatLng getPosition() {
            return this.f202057a.getPosition();
        }

        @Override // com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.Cluster
        public int getSize() {
            return 1;
        }
    }

    public ClusterManager(Context context, TencentMap tencentMap) {
        this(context, tencentMap, new MarkerManager(tencentMap));
    }

    public void addItem(T t16) {
        this.f202043e.writeLock().lock();
        try {
            this.f202042d.addItem(t16);
        } finally {
            this.f202043e.writeLock().unlock();
        }
    }

    public void addItems(Collection<T> collection) {
        this.f202043e.writeLock().lock();
        try {
            this.f202042d.addItems(collection);
        } finally {
            this.f202043e.writeLock().unlock();
        }
    }

    public void cancel() {
        clearItems();
        if (this.f202047i.cancel(true)) {
            return;
        }
        this.f202044f.cancel();
    }

    public void clearItems() {
        this.f202043e.writeLock().lock();
        try {
            this.f202042d.clearItems();
        } finally {
            this.f202043e.writeLock().unlock();
        }
    }

    public void cluster() {
        this.f202048j.writeLock().lock();
        try {
            this.f202047i.cancel(true);
            ClusterManager<T>.a aVar = new a();
            this.f202047i = aVar;
            aVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, Float.valueOf(this.f202045g.getCameraPosition().getZoom()));
        } finally {
            this.f202048j.writeLock().unlock();
        }
    }

    public Algorithm<T> getAlgorithm() {
        return this.f202042d;
    }

    public MarkerManager.Collection getClusterMarkerCollection() {
        return this.f202041c;
    }

    @Override // com.tencent.tencentmap.mapsdk.map.TencentMap.InfoWindowAdapter
    public View getInfoWindow(Marker marker) {
        return getMarkerManager().getInfoWindow(marker);
    }

    public MarkerManager.Collection getMarkerCollection() {
        return this.f202040b;
    }

    public MarkerManager getMarkerManager() {
        return this.f202039a;
    }

    public ClusterRenderer<T> getRenderer() {
        return this.f202044f;
    }

    public boolean isClusterEnabled() {
        return this.f202049k;
    }

    @Override // com.tencent.tencentmap.mapsdk.map.TencentMap.OnMapCameraChangeListener
    public void onCameraChange(CameraPosition cameraPosition) {
    }

    @Override // com.tencent.tencentmap.mapsdk.map.TencentMap.OnMapCameraChangeListener
    public void onCameraChangeFinish(CameraPosition cameraPosition) {
        if (this.f202049k) {
            ClusterRenderer<T> clusterRenderer = this.f202044f;
            if (clusterRenderer instanceof TencentMap.OnMapCameraChangeListener) {
                ((TencentMap.OnMapCameraChangeListener) clusterRenderer).onCameraChangeFinish(cameraPosition);
            }
            CameraPosition cameraPosition2 = this.f202045g.getCameraPosition();
            CameraPosition cameraPosition3 = this.f202046h;
            if (cameraPosition3 == null || cameraPosition3.getZoom() != cameraPosition2.getZoom()) {
                this.f202046h = this.f202045g.getCameraPosition();
                cluster();
            }
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.map.TencentMap.OnInfoWindowClickListener
    public void onInfoWindowClick(Marker marker) {
        getMarkerManager().onInfoWindowClick(marker);
    }

    @Override // com.tencent.tencentmap.mapsdk.map.TencentMap.InfoWindowAdapter
    public void onInfoWindowDettached(Marker marker, View view) {
    }

    @Override // com.tencent.tencentmap.mapsdk.map.TencentMap.OnMarkerClickListener
    public boolean onMarkerClick(Marker marker) {
        return getMarkerManager().onMarkerClick(marker);
    }

    public void removeItem(T t16) {
        this.f202043e.writeLock().lock();
        try {
            this.f202042d.removeItem(t16);
        } finally {
            this.f202043e.writeLock().unlock();
        }
    }

    public void setAlgorithm(Algorithm<T> algorithm) {
        this.f202043e.writeLock().lock();
        try {
            Algorithm<T> algorithm2 = this.f202042d;
            if (algorithm2 != null) {
                algorithm.addItems(algorithm2.getItems());
            }
            this.f202042d = new PreCachingAlgorithmDecorator(algorithm);
            this.f202043e.writeLock().unlock();
            cluster();
        } catch (Throwable th6) {
            this.f202043e.writeLock().unlock();
            throw th6;
        }
    }

    public void setClusterEnabled(boolean z16) {
        if (this.f202049k ^ z16) {
            this.f202049k = z16;
            cluster();
        }
    }

    public void setClusterInfoWindowAdapter(ClusterInfoWindowAdapter<T> clusterInfoWindowAdapter) {
        this.f202052n = clusterInfoWindowAdapter;
        this.f202044f.setInfoWindowAdapter(clusterInfoWindowAdapter);
    }

    public void setClusterItemInfoWindowAdapter(ClusterItemInfoWindowAdapter<T> clusterItemInfoWindowAdapter) {
        this.f202055q = clusterItemInfoWindowAdapter;
        this.f202044f.setItemInfoWindowAdapter(clusterItemInfoWindowAdapter);
    }

    public void setOnClusterClickListener(OnClusterClickListener<T> onClusterClickListener) {
        this.f202054p = onClusterClickListener;
        this.f202044f.setOnClusterClickListener(onClusterClickListener);
    }

    public void setOnClusterInfoWindowClickListener(OnClusterInfoWindowClickListener<T> onClusterInfoWindowClickListener) {
        this.f202051m = onClusterInfoWindowClickListener;
        this.f202044f.setOnClusterInfoWindowClickListener(onClusterInfoWindowClickListener);
    }

    public void setOnClusterItemClickListener(OnClusterItemClickListener<T> onClusterItemClickListener) {
        this.f202050l = onClusterItemClickListener;
        this.f202044f.setOnClusterItemClickListener(onClusterItemClickListener);
    }

    public void setOnClusterItemInfoWindowClickListener(OnClusterItemInfoWindowClickListener<T> onClusterItemInfoWindowClickListener) {
        this.f202053o = onClusterItemInfoWindowClickListener;
        this.f202044f.setOnClusterItemInfoWindowClickListener(onClusterItemInfoWindowClickListener);
    }

    public void setRenderer(ClusterRenderer<T> clusterRenderer) {
        this.f202044f.setOnClusterClickListener(null);
        this.f202044f.setOnClusterItemClickListener(null);
        this.f202041c.a();
        this.f202040b.a();
        this.f202044f.onRemove();
        this.f202044f = clusterRenderer;
        clusterRenderer.onAdd();
        this.f202044f.setOnClusterClickListener(this.f202054p);
        this.f202044f.setOnClusterInfoWindowClickListener(this.f202051m);
        this.f202044f.setOnClusterItemClickListener(this.f202050l);
        this.f202044f.setOnClusterItemInfoWindowClickListener(this.f202053o);
        cluster();
    }

    public ClusterManager(Context context, TencentMap tencentMap, MarkerManager markerManager) {
        this.f202043e = new ReentrantReadWriteLock();
        this.f202048j = new ReentrantReadWriteLock();
        this.f202049k = true;
        this.f202045g = tencentMap;
        this.f202039a = markerManager;
        this.f202041c = markerManager.a();
        this.f202040b = markerManager.a();
        this.f202044f = new DefaultClusterRenderer(context, tencentMap, this);
        this.f202042d = new PreCachingAlgorithmDecorator(new NonHierarchicalDistanceBasedAlgorithm(context));
        this.f202047i = new a();
        this.f202044f.onAdd();
    }

    public class a extends AsyncTask<Float, Void, Set<? extends Cluster<T>>> {
        public a() {
        }

        @Override // android.os.AsyncTask
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Set<? extends Cluster<T>> doInBackground(Float... fArr) {
            ClusterManager.this.f202043e.readLock().lock();
            try {
                if (ClusterManager.this.f202049k && fArr != null) {
                    return ClusterManager.this.f202042d.getClusters(fArr[0].floatValue());
                }
                HashSet hashSet = new HashSet();
                Iterator<T> it = ClusterManager.this.f202042d.getItems().iterator();
                while (it.hasNext()) {
                    hashSet.add(new b(it.next()));
                }
                return hashSet;
            } finally {
                ClusterManager.this.f202043e.readLock().unlock();
            }
        }

        @Override // android.os.AsyncTask
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Set<? extends Cluster<T>> set) {
            ClusterManager.this.f202044f.onClustersChanged(set);
        }
    }
}
