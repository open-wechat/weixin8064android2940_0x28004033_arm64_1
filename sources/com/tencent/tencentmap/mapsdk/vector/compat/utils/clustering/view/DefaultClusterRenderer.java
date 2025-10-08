package com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.view;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import com.tencent.mapsdk.raster.model.BitmapDescriptor;
import com.tencent.mapsdk.raster.model.BitmapDescriptorFactory;
import com.tencent.mapsdk.raster.model.LatLng;
import com.tencent.mapsdk.raster.model.LatLngBounds;
import com.tencent.mapsdk.raster.model.Marker;
import com.tencent.mapsdk.raster.model.MarkerOptions;
import com.tencent.tencentmap.mapsdk.map.Projection;
import com.tencent.tencentmap.mapsdk.map.TencentMap;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.MarkerManager;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.a.h;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.a.i;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.a.l;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.Cluster;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.ClusterItem;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.ClusterManager;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.algo.NonHierarchicalDistanceBasedAlgorithm;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.algo.PreCachingAlgorithmDecorator;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.ui.IconGenerator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes11.dex */
public class DefaultClusterRenderer<T extends ClusterItem> implements ClusterRenderer<T> {

    /* renamed from: a */
    public static final boolean f202078a = true;

    /* renamed from: b */
    public static volatile boolean f202079b = false;

    /* renamed from: c */
    public static final TimeInterpolator f202080c = new DecelerateInterpolator();

    /* renamed from: d */
    public final TencentMap f202081d;

    /* renamed from: e */
    public final IconGenerator f202082e;

    /* renamed from: f */
    public final ClusterManager<T> f202083f;

    /* renamed from: g */
    public final float f202084g;

    /* renamed from: i */
    public ShapeDrawable f202086i;

    /* renamed from: n */
    public Set<? extends Cluster<T>> f202091n;

    /* renamed from: r */
    public float f202095r;
    public double sideLength;

    /* renamed from: t */
    public ClusterManager.OnClusterClickListener<T> f202097t;

    /* renamed from: u */
    public ClusterManager.OnClusterInfoWindowClickListener<T> f202098u;

    /* renamed from: v */
    public ClusterManager.ClusterInfoWindowAdapter<T> f202099v;

    /* renamed from: w */
    public ClusterManager.OnClusterItemClickListener<T> f202100w;

    /* renamed from: x */
    public ClusterManager.OnClusterItemInfoWindowClickListener<T> f202101x;

    /* renamed from: y */
    public ClusterManager.ClusterItemInfoWindowAdapter<T> f202102y;

    /* renamed from: h */
    public int[] f202085h = {10, 20, 50, 100, 200, 500, 1000};

    /* renamed from: j */
    public Set<MarkerWithPosition> f202087j = Collections.newSetFromMap(new ConcurrentHashMap());

    /* renamed from: k */
    public SparseArray<BitmapDescriptor> f202088k = new SparseArray<>();

    /* renamed from: l */
    public MarkerCache<T> f202089l = new MarkerCache<>();

    /* renamed from: m */
    public int f202090m = 4;

    /* renamed from: o */
    public boolean f202092o = true;

    /* renamed from: p */
    public Map<Marker, Cluster<T>> f202093p = new HashMap();

    /* renamed from: q */
    public Map<Cluster<T>, Marker> f202094q = new HashMap();

    /* renamed from: s */
    public final DefaultClusterRenderer<T>.ViewModifier f202096s = new ViewModifier();

    /* renamed from: com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.view.DefaultClusterRenderer$1 */
    public class AnonymousClass1 implements TencentMap.OnMarkerClickListener {
        public AnonymousClass1() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.tencent.tencentmap.mapsdk.map.TencentMap.OnMarkerClickListener
        public boolean onMarkerClick(Marker marker) {
            ClusterItem clusterItem = (ClusterItem) DefaultClusterRenderer.this.f202089l.get(marker);
            return (DefaultClusterRenderer.this.f202100w == null || clusterItem == null || !DefaultClusterRenderer.this.f202100w.onClusterItemClick(clusterItem)) ? false : true;
        }
    }

    /* renamed from: com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.view.DefaultClusterRenderer$2 */
    public class AnonymousClass2 implements TencentMap.OnInfoWindowClickListener {
        public AnonymousClass2() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.tencent.tencentmap.mapsdk.map.TencentMap.OnInfoWindowClickListener
        public void onInfoWindowClick(Marker marker) {
            if (DefaultClusterRenderer.this.f202101x != null) {
                DefaultClusterRenderer.this.f202101x.onClusterItemInfoWindowClick((ClusterItem) DefaultClusterRenderer.this.f202089l.get(marker));
            }
        }
    }

    /* renamed from: com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.view.DefaultClusterRenderer$3 */
    public class AnonymousClass3 implements TencentMap.InfoWindowAdapter {
        public AnonymousClass3() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.tencent.tencentmap.mapsdk.map.TencentMap.InfoWindowAdapter
        public View getInfoWindow(Marker marker) {
            ClusterItem clusterItem = (ClusterItem) DefaultClusterRenderer.this.f202089l.get(marker);
            if (DefaultClusterRenderer.this.f202102y == null || clusterItem == null) {
                return null;
            }
            return DefaultClusterRenderer.this.f202102y.getInfoWindow(clusterItem);
        }

        @Override // com.tencent.tencentmap.mapsdk.map.TencentMap.InfoWindowAdapter
        public void onInfoWindowDettached(Marker marker, View view) {
        }
    }

    /* renamed from: com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.view.DefaultClusterRenderer$4 */
    public class AnonymousClass4 implements TencentMap.OnMarkerClickListener {
        public AnonymousClass4() {
        }

        @Override // com.tencent.tencentmap.mapsdk.map.TencentMap.OnMarkerClickListener
        public boolean onMarkerClick(Marker marker) {
            Cluster<T> cluster = (Cluster) DefaultClusterRenderer.this.f202093p.get(marker);
            return (DefaultClusterRenderer.this.f202097t == null || cluster == null || !DefaultClusterRenderer.this.f202097t.onClusterClick(cluster)) ? false : true;
        }
    }

    /* renamed from: com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.view.DefaultClusterRenderer$5 */
    public class AnonymousClass5 implements TencentMap.OnInfoWindowClickListener {
        public AnonymousClass5() {
        }

        @Override // com.tencent.tencentmap.mapsdk.map.TencentMap.OnInfoWindowClickListener
        public void onInfoWindowClick(Marker marker) {
            if (DefaultClusterRenderer.this.f202098u != null) {
                DefaultClusterRenderer.this.f202098u.onClusterInfoWindowClick((Cluster) DefaultClusterRenderer.this.f202093p.get(marker));
            }
        }
    }

    /* renamed from: com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.view.DefaultClusterRenderer$6 */
    public class AnonymousClass6 implements TencentMap.InfoWindowAdapter {
        public AnonymousClass6() {
        }

        @Override // com.tencent.tencentmap.mapsdk.map.TencentMap.InfoWindowAdapter
        public View getInfoWindow(Marker marker) {
            Cluster<T> cluster = (Cluster) DefaultClusterRenderer.this.f202093p.get(marker);
            if (DefaultClusterRenderer.this.f202099v == null || cluster == null) {
                return null;
            }
            return DefaultClusterRenderer.this.f202099v.getInfoWindow(cluster);
        }

        @Override // com.tencent.tencentmap.mapsdk.map.TencentMap.InfoWindowAdapter
        public void onInfoWindowDettached(Marker marker, View view) {
        }
    }

    public class AnimationTask extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        public final MarkerWithPosition f202109a;

        /* renamed from: b */
        public final Marker f202110b;

        /* renamed from: c */
        public final LatLng f202111c;

        /* renamed from: d */
        public final LatLng f202112d;

        /* renamed from: e */
        public boolean f202113e;

        /* renamed from: f */
        public MarkerManager f202114f;

        public /* synthetic */ AnimationTask(DefaultClusterRenderer defaultClusterRenderer, MarkerWithPosition markerWithPosition, LatLng latLng, LatLng latLng2, AnonymousClass1 anonymousClass1) {
            this(markerWithPosition, latLng, latLng2);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f202113e) {
                DefaultClusterRenderer.this.f202094q.remove((Cluster) DefaultClusterRenderer.this.f202093p.get(this.f202110b));
                DefaultClusterRenderer.this.f202089l.remove(this.f202110b);
                DefaultClusterRenderer.this.f202093p.remove(this.f202110b);
                this.f202114f.a(this.f202110b);
            }
            this.f202109a.f202132b = this.f202112d;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            double animatedFraction = valueAnimator.getAnimatedFraction();
            double latitude = ((this.f202112d.getLatitude() - this.f202111c.getLatitude()) * animatedFraction) + this.f202111c.getLatitude();
            double longitude = this.f202112d.getLongitude() - this.f202111c.getLongitude();
            if (Math.abs(longitude) > 180.0d) {
                longitude -= Math.signum(longitude) * 360.0d;
            }
            this.f202110b.setPosition(new LatLng(latitude, (longitude * animatedFraction) + this.f202111c.getLongitude()));
        }

        public void perform() {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setInterpolator(DefaultClusterRenderer.f202080c);
            valueAnimatorOfFloat.addUpdateListener(this);
            valueAnimatorOfFloat.addListener(this);
            valueAnimatorOfFloat.start();
        }

        public void removeOnAnimationComplete(MarkerManager markerManager) {
            this.f202114f = markerManager;
            this.f202113e = true;
        }

        public AnimationTask(MarkerWithPosition markerWithPosition, LatLng latLng, LatLng latLng2) {
            this.f202109a = markerWithPosition;
            this.f202110b = markerWithPosition.f202131a;
            this.f202111c = latLng;
            this.f202112d = latLng2;
        }
    }

    public class CreateMarkerTask {

        /* renamed from: a */
        public final Cluster<T> f202116a;

        /* renamed from: b */
        public final Set<MarkerWithPosition> f202117b;

        /* renamed from: c */
        public final LatLng f202118c;

        public CreateMarkerTask(Cluster<T> cluster, Set<MarkerWithPosition> set, LatLng latLng) {
            this.f202116a = cluster;
            this.f202117b = set;
            this.f202118c = latLng;
        }

        public final void a(DefaultClusterRenderer<T>.MarkerModifier markerModifier) {
            MarkerWithPosition markerWithPosition;
            if (DefaultClusterRenderer.this.shouldRenderAsCluster(this.f202116a)) {
                MarkerOptions markerOptions = new MarkerOptions();
                LatLng position = this.f202118c;
                if (position == null) {
                    position = this.f202116a.getPosition();
                }
                MarkerOptions markerOptionsAnchor = markerOptions.position(position).anchor(0.5f, 0.5f);
                DefaultClusterRenderer.this.onBeforeClusterRendered(this.f202116a, markerOptionsAnchor);
                Marker markerA = DefaultClusterRenderer.this.f202083f.getClusterMarkerCollection().a(markerOptionsAnchor);
                DefaultClusterRenderer.this.f202093p.put(markerA, this.f202116a);
                DefaultClusterRenderer.this.f202094q.put(this.f202116a, markerA);
                MarkerWithPosition markerWithPosition2 = new MarkerWithPosition(markerA);
                LatLng latLng = this.f202118c;
                if (latLng != null) {
                    markerModifier.animate(markerWithPosition2, latLng, this.f202116a.getPosition());
                }
                DefaultClusterRenderer.this.onClusterRendered(this.f202116a, markerA);
                this.f202117b.add(markerWithPosition2);
                return;
            }
            for (T t16 : this.f202116a.getItems()) {
                Marker markerA2 = DefaultClusterRenderer.this.f202089l.get((MarkerCache) t16);
                if (markerA2 == null) {
                    MarkerOptions markerOptionsAnchor2 = new MarkerOptions().position(t16.getPosition()).anchor(0.5f, 0.5f);
                    LatLng latLng2 = this.f202118c;
                    if (latLng2 != null) {
                        markerOptionsAnchor2.position(latLng2);
                    }
                    DefaultClusterRenderer.this.onBeforeClusterItemRendered(t16, markerOptionsAnchor2);
                    markerA2 = DefaultClusterRenderer.this.f202083f.getMarkerCollection().a(markerOptionsAnchor2);
                    markerWithPosition = new MarkerWithPosition(markerA2);
                    DefaultClusterRenderer.this.f202089l.put(t16, markerA2);
                    LatLng latLng3 = this.f202118c;
                    if (latLng3 != null) {
                        markerModifier.animate(markerWithPosition, latLng3, t16.getPosition());
                    }
                } else {
                    markerWithPosition = new MarkerWithPosition(markerA2);
                }
                DefaultClusterRenderer.this.onClusterItemRendered(t16, markerA2);
                this.f202117b.add(markerWithPosition);
            }
        }
    }

    public static class MarkerCache<T> {

        /* renamed from: a */
        public Map<T, Marker> f202120a;

        /* renamed from: b */
        public Map<Marker, T> f202121b;

        public MarkerCache() {
            this.f202120a = new HashMap();
            this.f202121b = new HashMap();
        }

        public Marker get(T t16) {
            return this.f202120a.get(t16);
        }

        public void put(T t16, Marker marker) {
            this.f202120a.put(t16, marker);
            this.f202121b.put(marker, t16);
        }

        public void remove(Marker marker) {
            T t16 = this.f202121b.get(marker);
            this.f202121b.remove(marker);
            this.f202120a.remove(t16);
        }

        public T get(Marker marker) {
            return this.f202121b.get(marker);
        }

        public /* synthetic */ MarkerCache(AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    public class MarkerModifier extends Handler implements MessageQueue.IdleHandler {

        /* renamed from: a */
        public final Lock f202122a;

        /* renamed from: b */
        public final Condition f202123b;

        /* renamed from: c */
        public Queue<DefaultClusterRenderer<T>.CreateMarkerTask> f202124c;

        /* renamed from: d */
        public Queue<DefaultClusterRenderer<T>.CreateMarkerTask> f202125d;

        /* renamed from: e */
        public Queue<Marker> f202126e;

        /* renamed from: f */
        public Queue<Marker> f202127f;

        /* renamed from: g */
        public Queue<DefaultClusterRenderer<T>.AnimationTask> f202128g;

        /* renamed from: h */
        public boolean f202129h;

        public /* synthetic */ MarkerModifier(DefaultClusterRenderer defaultClusterRenderer, AnonymousClass1 anonymousClass1) {
            this();
        }

        public final void a() {
            try {
                if (!this.f202127f.isEmpty()) {
                    a(this.f202127f.poll());
                } else if (!this.f202128g.isEmpty()) {
                    this.f202128g.poll().perform();
                } else if (!this.f202125d.isEmpty()) {
                    this.f202125d.poll().a(this);
                } else if (!this.f202124c.isEmpty()) {
                    this.f202124c.poll().a(this);
                } else if (!this.f202126e.isEmpty()) {
                    a(this.f202126e.poll());
                }
            } catch (NullPointerException unused) {
                if (DefaultClusterRenderer.f202079b) {
                    cancel();
                }
            }
        }

        public void add(boolean z16, DefaultClusterRenderer<T>.CreateMarkerTask createMarkerTask) {
            this.f202122a.lock();
            sendEmptyMessage(0);
            if (z16) {
                this.f202125d.add(createMarkerTask);
            } else {
                this.f202124c.add(createMarkerTask);
            }
            this.f202122a.unlock();
        }

        public void animate(MarkerWithPosition markerWithPosition, LatLng latLng, LatLng latLng2) {
            this.f202122a.lock();
            this.f202128g.add(new AnimationTask(markerWithPosition, latLng, latLng2));
            this.f202122a.unlock();
        }

        public void animateThenRemove(MarkerWithPosition markerWithPosition, LatLng latLng, LatLng latLng2) {
            this.f202122a.lock();
            DefaultClusterRenderer<T>.AnimationTask animationTask = new AnimationTask(markerWithPosition, latLng, latLng2);
            animationTask.removeOnAnimationComplete(DefaultClusterRenderer.this.f202083f.getMarkerManager());
            this.f202128g.add(animationTask);
            this.f202122a.unlock();
        }

        public void cancel() {
            this.f202125d.clear();
            this.f202128g.clear();
            this.f202124c.clear();
            this.f202127f.clear();
            this.f202126e.clear();
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (!this.f202129h) {
                Looper.myQueue().addIdleHandler(this);
                this.f202129h = true;
            }
            removeMessages(0);
            this.f202122a.lock();
            try {
                int iMax = Math.max(Math.max(Math.max(this.f202127f.size(), this.f202128g.size()), this.f202126e.size()), Math.max(this.f202124c.size(), this.f202125d.size()));
                for (int i16 = 0; i16 < iMax; i16++) {
                    a();
                }
                if (isBusy()) {
                    sendEmptyMessageDelayed(0, 100L);
                } else {
                    this.f202129h = false;
                    Looper.myQueue().removeIdleHandler(this);
                    this.f202123b.signalAll();
                }
            } finally {
                this.f202122a.unlock();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:36:0x0030  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean isBusy() {
            /*
                r2 = this;
                java.util.concurrent.locks.Lock r0 = r2.f202122a     // Catch: java.lang.Throwable -> L37
                r0.lock()     // Catch: java.lang.Throwable -> L37
                java.util.Queue<com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.view.DefaultClusterRenderer<T>$CreateMarkerTask> r0 = r2.f202124c     // Catch: java.lang.Throwable -> L37
                boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L37
                if (r0 == 0) goto L30
                java.util.Queue<com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.view.DefaultClusterRenderer<T>$CreateMarkerTask> r0 = r2.f202125d     // Catch: java.lang.Throwable -> L37
                boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L37
                if (r0 == 0) goto L30
                java.util.Queue<com.tencent.mapsdk.raster.model.Marker> r0 = r2.f202127f     // Catch: java.lang.Throwable -> L37
                boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L37
                if (r0 == 0) goto L30
                java.util.Queue<com.tencent.mapsdk.raster.model.Marker> r0 = r2.f202126e     // Catch: java.lang.Throwable -> L37
                boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L37
                if (r0 == 0) goto L30
                java.util.Queue<com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.view.DefaultClusterRenderer<T>$AnimationTask> r0 = r2.f202128g     // Catch: java.lang.Throwable -> L37
                boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L37
                if (r0 != 0) goto L2e
                goto L30
            L2e:
                r0 = 0
                goto L31
            L30:
                r0 = 1
            L31:
                java.util.concurrent.locks.Lock r1 = r2.f202122a
                r1.unlock()
                return r0
            L37:
                r0 = move-exception
                java.util.concurrent.locks.Lock r1 = r2.f202122a
                r1.unlock()
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.view.DefaultClusterRenderer.MarkerModifier.isBusy():boolean");
        }

        @Override // android.os.MessageQueue.IdleHandler
        public boolean queueIdle() {
            sendEmptyMessage(0);
            return true;
        }

        public void remove(boolean z16, Marker marker) {
            this.f202122a.lock();
            sendEmptyMessage(0);
            if (z16) {
                this.f202127f.add(marker);
            } else {
                this.f202126e.add(marker);
            }
            this.f202122a.unlock();
        }

        public void waitUntilFree() {
            while (isBusy()) {
                sendEmptyMessage(0);
                this.f202122a.lock();
                try {
                    try {
                        if (isBusy()) {
                            this.f202123b.await();
                        }
                    } catch (InterruptedException e16) {
                        throw new RuntimeException(e16);
                    }
                } finally {
                    this.f202122a.unlock();
                }
            }
        }

        public MarkerModifier() {
            super(Looper.getMainLooper());
            ReentrantLock reentrantLock = new ReentrantLock();
            this.f202122a = reentrantLock;
            this.f202123b = reentrantLock.newCondition();
            this.f202124c = new LinkedList();
            this.f202125d = new LinkedList();
            this.f202126e = new LinkedList();
            this.f202127f = new LinkedList();
            this.f202128g = new LinkedList();
        }

        public final void a(Marker marker) {
            DefaultClusterRenderer.this.f202094q.remove((Cluster) DefaultClusterRenderer.this.f202093p.get(marker));
            DefaultClusterRenderer.this.f202089l.remove(marker);
            DefaultClusterRenderer.this.f202093p.remove(marker);
            DefaultClusterRenderer.this.f202083f.getMarkerManager().a(marker);
        }
    }

    public static class MarkerWithPosition {

        /* renamed from: a */
        public final Marker f202131a;

        /* renamed from: b */
        public LatLng f202132b;

        public /* synthetic */ MarkerWithPosition(Marker marker, AnonymousClass1 anonymousClass1) {
            this(marker);
        }

        public boolean equals(Object obj) {
            if (obj instanceof MarkerWithPosition) {
                return this.f202131a.equals(((MarkerWithPosition) obj).f202131a);
            }
            return false;
        }

        public int hashCode() {
            return this.f202131a.hashCode();
        }

        public MarkerWithPosition(Marker marker) {
            this.f202131a = marker;
            this.f202132b = marker.getPosition();
        }
    }

    public class RenderTask implements Runnable {

        /* renamed from: a */
        public final Set<? extends Cluster<T>> f202133a;

        /* renamed from: b */
        public Runnable f202134b;

        /* renamed from: c */
        public Projection f202135c;

        /* renamed from: d */
        public i f202136d;

        /* renamed from: e */
        public float f202137e;

        /* renamed from: f */
        public double f202138f;

        public /* synthetic */ RenderTask(DefaultClusterRenderer defaultClusterRenderer, Set set, double d16, AnonymousClass1 anonymousClass1) {
            this(set, d16);
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList arrayList;
            Marker marker;
            if (this.f202133a.equals(DefaultClusterRenderer.this.f202091n) && !DefaultClusterRenderer.this.f202092o) {
                this.f202134b.run();
                return;
            }
            if (DefaultClusterRenderer.this.f202092o) {
                DefaultClusterRenderer.this.f202092o = false;
            }
            ArrayList arrayList2 = null;
            MarkerModifier markerModifier = new MarkerModifier();
            float f16 = this.f202137e;
            boolean z16 = f16 > DefaultClusterRenderer.this.f202095r;
            float f17 = f16 - DefaultClusterRenderer.this.f202095r;
            Set<MarkerWithPosition> set = DefaultClusterRenderer.this.f202087j;
            LatLngBounds latLngBounds = this.f202135c.getVisibleRegion().getLatLngBounds();
            if (DefaultClusterRenderer.this.f202091n == null || !DefaultClusterRenderer.f202078a) {
                arrayList = null;
            } else {
                arrayList = new ArrayList();
                for (Cluster<T> cluster : DefaultClusterRenderer.this.f202091n) {
                    if (DefaultClusterRenderer.this.shouldRenderAsCluster(cluster) && latLngBounds.contains(cluster.getPosition())) {
                        arrayList.add(this.f202136d.a(cluster.getPosition()));
                    }
                }
            }
            Set setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
            for (Cluster<T> cluster2 : this.f202133a) {
                if (DefaultClusterRenderer.this.f202091n == null || !DefaultClusterRenderer.this.f202091n.contains(cluster2) || !DefaultClusterRenderer.this.shouldRenderAsCluster(cluster2) || (marker = (Marker) DefaultClusterRenderer.this.f202094q.get(cluster2)) == null) {
                    boolean zContains = latLngBounds.contains(cluster2.getPosition());
                    if (z16 && zContains && DefaultClusterRenderer.f202078a) {
                        h hVarB = DefaultClusterRenderer.b(arrayList, this.f202136d.a(cluster2.getPosition()), this.f202138f);
                        if (hVarB != null) {
                            markerModifier.add(true, new CreateMarkerTask(cluster2, setNewSetFromMap, this.f202136d.a(hVarB)));
                        } else {
                            markerModifier.add(true, new CreateMarkerTask(cluster2, setNewSetFromMap, null));
                        }
                    } else {
                        markerModifier.add(zContains, new CreateMarkerTask(cluster2, setNewSetFromMap, null));
                    }
                } else {
                    setNewSetFromMap.add(new MarkerWithPosition(marker));
                }
            }
            markerModifier.waitUntilFree();
            set.removeAll(setNewSetFromMap);
            if (DefaultClusterRenderer.f202078a) {
                arrayList2 = new ArrayList();
                for (Cluster<T> cluster3 : this.f202133a) {
                    if (DefaultClusterRenderer.this.shouldRenderAsCluster(cluster3) && latLngBounds.contains(cluster3.getPosition())) {
                        arrayList2.add(this.f202136d.a(cluster3.getPosition()));
                    }
                }
            }
            for (MarkerWithPosition markerWithPosition : set) {
                boolean zContains2 = latLngBounds.contains(markerWithPosition.f202132b);
                if (z16 || f17 <= -3.0f || !zContains2 || !DefaultClusterRenderer.f202078a) {
                    markerModifier.remove(zContains2, markerWithPosition.f202131a);
                } else {
                    h hVarB2 = DefaultClusterRenderer.b(arrayList2, this.f202136d.a(markerWithPosition.f202132b), this.f202138f);
                    if (hVarB2 != null) {
                        markerModifier.animateThenRemove(markerWithPosition, markerWithPosition.f202132b, this.f202136d.a(hVarB2));
                    } else {
                        markerModifier.remove(true, markerWithPosition.f202131a);
                    }
                }
            }
            markerModifier.waitUntilFree();
            DefaultClusterRenderer.this.f202087j = setNewSetFromMap;
            DefaultClusterRenderer.this.f202091n = this.f202133a;
            DefaultClusterRenderer.this.f202095r = f16;
            this.f202134b.run();
        }

        public void setCallback(Runnable runnable) {
            this.f202134b = runnable;
        }

        public void setMapZoom(float f16) {
            this.f202137e = f16;
            this.f202136d = new i(Math.pow(2.0d, Math.min(f16, DefaultClusterRenderer.this.f202095r) - 1.0f) * 256.0d);
        }

        public void setProjection(Projection projection) {
            this.f202135c = projection;
        }

        public RenderTask(Set<? extends Cluster<T>> set, double d16) {
            this.f202133a = set;
            this.f202138f = d16;
        }
    }

    public DefaultClusterRenderer(Context context, TencentMap tencentMap, ClusterManager<T> clusterManager) {
        this.f202081d = tencentMap;
        float f16 = context.getResources().getDisplayMetrics().density;
        this.f202084g = f16;
        IconGenerator iconGenerator = new IconGenerator(context);
        this.f202082e = iconGenerator;
        iconGenerator.setContentView(a(context));
        iconGenerator.setTextAppearance(R.style.TextAppearance, -1118482, 16.0f, 1);
        iconGenerator.setBackground(d());
        this.f202083f = clusterManager;
        if ((clusterManager.getAlgorithm() instanceof PreCachingAlgorithmDecorator ? ((PreCachingAlgorithmDecorator) clusterManager.getAlgorithm()).getAlgorithm() : clusterManager.getAlgorithm()) instanceof NonHierarchicalDistanceBasedAlgorithm) {
            this.sideLength = (((NonHierarchicalDistanceBasedAlgorithm) r5).getMaxDistanceAtZoom() + 0.5d) * f16;
        } else {
            this.sideLength = f16 * 35.0f;
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.view.ClusterRenderer
    public void cancel() {
        f202079b = true;
        onRemove();
    }

    public int getBucket(Cluster<T> cluster) {
        int size = cluster.getSize();
        int[] iArr = this.f202085h;
        if (iArr == null) {
            return size;
        }
        int i16 = 0;
        if (size <= iArr[0]) {
            return size;
        }
        while (true) {
            int[] iArr2 = this.f202085h;
            if (i16 >= iArr2.length - 1) {
                return iArr2[iArr2.length - 1];
            }
            int i17 = i16 + 1;
            if (size < iArr2[i17]) {
                return iArr2[i16];
            }
            i16 = i17;
        }
    }

    public int[] getBuckets() {
        return this.f202085h;
    }

    public Cluster<T> getCluster(Marker marker) {
        return this.f202093p.get(marker);
    }

    public T getClusterItem(Marker marker) {
        return this.f202089l.get(marker);
    }

    public String getClusterText(int i16) {
        int[] iArr = this.f202085h;
        if (iArr != null && i16 >= iArr[0]) {
            return String.valueOf(i16) + "+";
        }
        return String.valueOf(i16);
    }

    public int getColor(int i16) {
        float fMin = 300.0f - Math.min(i16, 300.0f);
        return Color.HSVToColor(new float[]{((fMin * fMin) / 90000.0f) * 220.0f, 1.0f, 0.6f});
    }

    public Marker getMarker(T t16) {
        return this.f202089l.get((MarkerCache<T>) t16);
    }

    public int getMinClusterSize() {
        return this.f202090m;
    }

    @Override // com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.view.ClusterRenderer
    public void onAdd() {
        this.f202083f.getMarkerCollection().a(new TencentMap.OnMarkerClickListener() { // from class: com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.view.DefaultClusterRenderer.1
            public AnonymousClass1() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.tencent.tencentmap.mapsdk.map.TencentMap.OnMarkerClickListener
            public boolean onMarkerClick(Marker marker) {
                ClusterItem clusterItem = (ClusterItem) DefaultClusterRenderer.this.f202089l.get(marker);
                return (DefaultClusterRenderer.this.f202100w == null || clusterItem == null || !DefaultClusterRenderer.this.f202100w.onClusterItemClick(clusterItem)) ? false : true;
            }
        });
        this.f202083f.getMarkerCollection().a(new TencentMap.OnInfoWindowClickListener() { // from class: com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.view.DefaultClusterRenderer.2
            public AnonymousClass2() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.tencent.tencentmap.mapsdk.map.TencentMap.OnInfoWindowClickListener
            public void onInfoWindowClick(Marker marker) {
                if (DefaultClusterRenderer.this.f202101x != null) {
                    DefaultClusterRenderer.this.f202101x.onClusterItemInfoWindowClick((ClusterItem) DefaultClusterRenderer.this.f202089l.get(marker));
                }
            }
        });
        this.f202083f.getMarkerCollection().a(new TencentMap.InfoWindowAdapter() { // from class: com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.view.DefaultClusterRenderer.3
            public AnonymousClass3() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.tencent.tencentmap.mapsdk.map.TencentMap.InfoWindowAdapter
            public View getInfoWindow(Marker marker) {
                ClusterItem clusterItem = (ClusterItem) DefaultClusterRenderer.this.f202089l.get(marker);
                if (DefaultClusterRenderer.this.f202102y == null || clusterItem == null) {
                    return null;
                }
                return DefaultClusterRenderer.this.f202102y.getInfoWindow(clusterItem);
            }

            @Override // com.tencent.tencentmap.mapsdk.map.TencentMap.InfoWindowAdapter
            public void onInfoWindowDettached(Marker marker, View view) {
            }
        });
        this.f202083f.getClusterMarkerCollection().a(new TencentMap.OnMarkerClickListener() { // from class: com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.view.DefaultClusterRenderer.4
            public AnonymousClass4() {
            }

            @Override // com.tencent.tencentmap.mapsdk.map.TencentMap.OnMarkerClickListener
            public boolean onMarkerClick(Marker marker) {
                Cluster<T> cluster = (Cluster) DefaultClusterRenderer.this.f202093p.get(marker);
                return (DefaultClusterRenderer.this.f202097t == null || cluster == null || !DefaultClusterRenderer.this.f202097t.onClusterClick(cluster)) ? false : true;
            }
        });
        this.f202083f.getClusterMarkerCollection().a(new TencentMap.OnInfoWindowClickListener() { // from class: com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.view.DefaultClusterRenderer.5
            public AnonymousClass5() {
            }

            @Override // com.tencent.tencentmap.mapsdk.map.TencentMap.OnInfoWindowClickListener
            public void onInfoWindowClick(Marker marker) {
                if (DefaultClusterRenderer.this.f202098u != null) {
                    DefaultClusterRenderer.this.f202098u.onClusterInfoWindowClick((Cluster) DefaultClusterRenderer.this.f202093p.get(marker));
                }
            }
        });
        this.f202083f.getClusterMarkerCollection().a(new TencentMap.InfoWindowAdapter() { // from class: com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.view.DefaultClusterRenderer.6
            public AnonymousClass6() {
            }

            @Override // com.tencent.tencentmap.mapsdk.map.TencentMap.InfoWindowAdapter
            public View getInfoWindow(Marker marker) {
                Cluster<T> cluster = (Cluster) DefaultClusterRenderer.this.f202093p.get(marker);
                if (DefaultClusterRenderer.this.f202099v == null || cluster == null) {
                    return null;
                }
                return DefaultClusterRenderer.this.f202099v.getInfoWindow(cluster);
            }

            @Override // com.tencent.tencentmap.mapsdk.map.TencentMap.InfoWindowAdapter
            public void onInfoWindowDettached(Marker marker, View view) {
            }
        });
    }

    public void onBeforeClusterItemRendered(T t16, MarkerOptions markerOptions) {
    }

    public void onBeforeClusterRendered(Cluster<T> cluster, MarkerOptions markerOptions) {
        int bucket = getBucket(cluster);
        BitmapDescriptor bitmapDescriptorFromBitmap = this.f202088k.get(bucket);
        if (bitmapDescriptorFromBitmap == null) {
            this.f202086i.getPaint().setColor(getColor(bucket));
            bitmapDescriptorFromBitmap = BitmapDescriptorFactory.fromBitmap(this.f202082e.makeIcon(getClusterText(bucket)));
            this.f202088k.put(bucket, bitmapDescriptorFromBitmap);
        }
        markerOptions.icon(bitmapDescriptorFromBitmap);
    }

    public void onClusterItemRendered(T t16, Marker marker) {
    }

    public void onClusterRendered(Cluster<T> cluster, Marker marker) {
    }

    @Override // com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.view.ClusterRenderer
    public void onClustersChanged(Set<? extends Cluster<T>> set) {
        this.f202096s.queue(set);
    }

    @Override // com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.view.ClusterRenderer
    public void onRemove() {
        this.f202083f.getMarkerCollection().a((TencentMap.OnMarkerClickListener) null);
        this.f202083f.getClusterMarkerCollection().a((TencentMap.OnMarkerClickListener) null);
    }

    public void setBuckets(int[] iArr) {
        this.f202085h = iArr;
    }

    @Override // com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.view.ClusterRenderer
    public void setInfoWindowAdapter(ClusterManager.ClusterInfoWindowAdapter clusterInfoWindowAdapter) {
        this.f202099v = clusterInfoWindowAdapter;
    }

    @Override // com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.view.ClusterRenderer
    public void setItemInfoWindowAdapter(ClusterManager.ClusterItemInfoWindowAdapter clusterItemInfoWindowAdapter) {
        this.f202102y = clusterItemInfoWindowAdapter;
    }

    public void setMinClusterSize(int i16) {
        this.f202090m = i16;
        ClusterManager<T> clusterManager = this.f202083f;
        if (clusterManager != null) {
            this.f202092o = true;
            clusterManager.cluster();
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.view.ClusterRenderer
    public void setOnClusterClickListener(ClusterManager.OnClusterClickListener<T> onClusterClickListener) {
        this.f202097t = onClusterClickListener;
    }

    @Override // com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.view.ClusterRenderer
    public void setOnClusterInfoWindowClickListener(ClusterManager.OnClusterInfoWindowClickListener<T> onClusterInfoWindowClickListener) {
        this.f202098u = onClusterInfoWindowClickListener;
    }

    @Override // com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.view.ClusterRenderer
    public void setOnClusterItemClickListener(ClusterManager.OnClusterItemClickListener<T> onClusterItemClickListener) {
        this.f202100w = onClusterItemClickListener;
    }

    @Override // com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.view.ClusterRenderer
    public void setOnClusterItemInfoWindowClickListener(ClusterManager.OnClusterItemInfoWindowClickListener<T> onClusterItemInfoWindowClickListener) {
        this.f202101x = onClusterItemInfoWindowClickListener;
    }

    public boolean shouldRenderAsCluster(Cluster<T> cluster) {
        return cluster.getSize() > this.f202090m;
    }

    public final LayerDrawable d() {
        this.f202086i = new ShapeDrawable(new OvalShape());
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.getPaint().setColor(-2130706433);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{shapeDrawable, this.f202086i});
        int i16 = (int) (this.f202084g * 3.0f);
        layerDrawable.setLayerInset(1, i16, i16, i16, i16);
        return layerDrawable;
    }

    public Marker getMarker(Cluster<T> cluster) {
        return this.f202094q.get(cluster);
    }

    public class ViewModifier extends Handler {

        /* renamed from: a */
        public boolean f202140a;

        /* renamed from: b */
        public DefaultClusterRenderer<T>.RenderTask f202141b;

        /* renamed from: com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.view.DefaultClusterRenderer$ViewModifier$1 */
        public class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ViewModifier.this.sendEmptyMessage(1);
            }
        }

        public ViewModifier() {
            this.f202140a = false;
            this.f202141b = null;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Projection projection;
            DefaultClusterRenderer<T>.RenderTask renderTask;
            if (message.what == 1) {
                this.f202140a = false;
                if (this.f202141b != null) {
                    sendEmptyMessage(0);
                    return;
                }
                return;
            }
            removeMessages(0);
            if (this.f202140a || this.f202141b == null || (projection = DefaultClusterRenderer.this.f202081d.getProjection()) == null) {
                return;
            }
            synchronized (this) {
                renderTask = this.f202141b;
                this.f202141b = null;
                this.f202140a = true;
            }
            renderTask.setCallback(new Runnable() { // from class: com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.view.DefaultClusterRenderer.ViewModifier.1
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    ViewModifier.this.sendEmptyMessage(1);
                }
            });
            renderTask.setProjection(projection);
            try {
                renderTask.setMapZoom(DefaultClusterRenderer.this.f202081d.getCameraPosition().getZoom());
                new Thread(renderTask).start();
            } catch (NullPointerException unused) {
                boolean unused2 = DefaultClusterRenderer.f202079b;
            }
        }

        public void queue(Set<? extends Cluster<T>> set) {
            synchronized (this) {
                DefaultClusterRenderer defaultClusterRenderer = DefaultClusterRenderer.this;
                this.f202141b = new RenderTask(set, defaultClusterRenderer.sideLength);
            }
            sendEmptyMessage(0);
        }

        public /* synthetic */ ViewModifier(DefaultClusterRenderer defaultClusterRenderer, AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    public static h b(List<h> list, h hVar, double d16) {
        h hVar2 = null;
        if (list != null && !list.isEmpty()) {
            double d17 = d16 * d16;
            for (h hVar3 : list) {
                double dA = a(hVar3, hVar);
                if (dA < d17) {
                    hVar2 = hVar3;
                    d17 = dA;
                }
            }
        }
        return hVar2;
    }

    public final l a(Context context) {
        l lVar = new l(context);
        lVar.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        lVar.setId(IconGenerator.SQUARE_TEXT_VIEW_ID);
        int i16 = (int) (this.f202084g * 12.0f);
        lVar.setPadding(i16, i16, i16, i16);
        return lVar;
    }

    public static double a(h hVar, h hVar2) {
        double d16 = hVar.f202009a - hVar2.f202009a;
        double d17 = hVar.f202010b - hVar2.f202010b;
        return (d16 * d16) + (d17 * d17);
    }
}
