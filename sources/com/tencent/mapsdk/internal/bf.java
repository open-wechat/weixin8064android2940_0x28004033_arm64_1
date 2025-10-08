package com.tencent.mapsdk.internal;

import android.graphics.Bitmap;
import android.location.Location;
import android.os.Handler;
import com.tencent.map.lib.models.GeoPoint;
import com.tencent.map.tools.net.NetManager;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.engine.jni.models.TappedElement;
import com.tencent.tencentmap.mapsdk.maps.CameraUpdateFactory;
import com.tencent.tencentmap.mapsdk.maps.CustomLocationProvider;
import com.tencent.tencentmap.mapsdk.maps.LocationSource;
import com.tencent.tencentmap.mapsdk.maps.TencentMap;
import com.tencent.tencentmap.mapsdk.maps.model.BitmapDescriptor;
import com.tencent.tencentmap.mapsdk.maps.model.BitmapDescriptorFactory;
import com.tencent.tencentmap.mapsdk.maps.model.Circle;
import com.tencent.tencentmap.mapsdk.maps.model.CircleOptions;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;
import com.tencent.tencentmap.mapsdk.maps.model.LocationCompass;
import com.tencent.tencentmap.mapsdk.maps.model.LocationNavigationGravityline;
import com.tencent.tencentmap.mapsdk.maps.model.LocationRegion;
import com.tencent.tencentmap.mapsdk.maps.model.MyLocationStyle;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes11.dex */
public final class bf {

    /* renamed from: s, reason: collision with root package name */
    private static final int f30320s = 10;

    /* renamed from: a, reason: collision with root package name */
    final ab f30321a;

    /* renamed from: d, reason: collision with root package name */
    public boolean f30324d;

    /* renamed from: f, reason: collision with root package name */
    public WeakReference<TencentMap.OnMyLocationChangeListener> f30326f;

    /* renamed from: g, reason: collision with root package name */
    public WeakReference<TencentMap.OnMyLocationClickListener> f30327g;

    /* renamed from: k, reason: collision with root package name */
    public BitmapDescriptor f30331k;

    /* renamed from: l, reason: collision with root package name */
    public BitmapDescriptor f30332l;

    /* renamed from: m, reason: collision with root package name */
    public final ne f30333m;

    /* renamed from: n, reason: collision with root package name */
    public int f30334n;

    /* renamed from: o, reason: collision with root package name */
    LocationRegion f30335o;

    /* renamed from: t, reason: collision with root package name */
    private BitmapDescriptor f30339t;

    /* renamed from: b, reason: collision with root package name */
    public LocationSource f30322b = null;

    /* renamed from: c, reason: collision with root package name */
    public boolean f30323c = false;

    /* renamed from: e, reason: collision with root package name */
    public Circle f30325e = null;

    /* renamed from: h, reason: collision with root package name */
    public final List<WeakReference<LocationRegion.LocationRegionChangedListener>> f30328h = new CopyOnWriteArrayList();

    /* renamed from: i, reason: collision with root package name */
    public MyLocationStyle f30329i = new MyLocationStyle();

    /* renamed from: j, reason: collision with root package name */
    public Location f30330j = null;

    /* renamed from: p, reason: collision with root package name */
    final AtomicInteger f30336p = new AtomicInteger(0);

    /* renamed from: q, reason: collision with root package name */
    public final LocationSource.OnLocationChangedListener f30337q = new LocationSource.OnLocationChangedListener() { // from class: com.tencent.mapsdk.internal.bf.1
        @Override // com.tencent.tencentmap.mapsdk.maps.LocationSource.OnLocationChangedListener
        public final void onLocationChanged(Location location) throws SecurityException {
            TencentMap.OnMyLocationChangeListener onMyLocationChangeListener;
            if (location == null) {
                return;
            }
            LogUtil.c(kx.f31663z, "new location changed : ".concat(String.valueOf(location)));
            bf bfVar = bf.this;
            Location location2 = bfVar.f30330j;
            if (location2 == null) {
                bfVar.f30330j = new Location(location);
            } else {
                try {
                    location2.set(location);
                } catch (Exception e16) {
                    LogUtil.e(kx.f31641d, "location input format exception:" + e16.fillInStackTrace());
                }
            }
            boolean zContains = location.getProvider().contains(CustomLocationProvider.NAME);
            boolean z16 = bf.this.f30336p.getAndIncrement() == 0 || bf.this.f30336p.get() >= 10;
            if ((zContains || z16) && !bf.this.f30328h.isEmpty()) {
                LogUtil.c(kx.f31663z, "check location region change times:" + bf.this.f30336p.get() + " fromCustomAuto:" + zContains);
                sm.a().a(bf.this.f30333m.getContext());
                sm.a();
                gc[] gcVarArrC = sm.c(sm.f32896c);
                gc gcVarB = y.b(GeoPoint.from(new LatLng(location.getLatitude(), location.getLongitude())));
                if (gcVarB == null || gcVarArrC == null) {
                    return;
                }
                if (bf.this.f30336p.get() >= 10) {
                    bf.this.f30336p.set(1);
                }
                boolean zA = sm.a(gcVarB, gcVarArrC);
                LocationRegion locationRegion = new LocationRegion();
                LocationRegion.RegionName regionName = zA ? LocationRegion.RegionName.INLAND_WITHOUT_SAR_OF_CHINA : LocationRegion.RegionName.EARTH;
                locationRegion.regionName = regionName;
                locationRegion.target = location;
                LocationRegion locationRegion2 = bf.this.f30335o;
                if (locationRegion2 == null || locationRegion2.regionName != regionName) {
                    LogUtil.c(kx.f31663z, "location region changed: isInlandWithoutSAROfChina = ".concat(String.valueOf(zA)));
                    Iterator<WeakReference<LocationRegion.LocationRegionChangedListener>> it = bf.this.f30328h.iterator();
                    while (it.hasNext()) {
                        LocationRegion.LocationRegionChangedListener locationRegionChangedListener = it.next().get();
                        if (locationRegionChangedListener != null) {
                            locationRegionChangedListener.onLocationRegionChanged(bf.this.f30335o, locationRegion);
                        }
                    }
                }
                bf.this.f30335o = locationRegion;
            }
            bf bfVar2 = bf.this;
            if (bfVar2.f30323c) {
                LogUtil.b(kx.f31663z, "updateMyLocation ".concat(String.valueOf(location)));
                bfVar2.a(location);
                MyLocationStyle myLocationStyle = bfVar2.f30329i;
                if (myLocationStyle != null) {
                    LatLng latLng = new LatLng(location.getLatitude(), location.getLongitude());
                    Circle circle = bfVar2.f30325e;
                    if (circle != null) {
                        circle.setCenter(latLng);
                        bfVar2.f30325e.setRadius(location.getAccuracy());
                    }
                    bfVar2.f30333m.a(GeoPoint.from(latLng), 0.0f, 0.0f, false);
                    int myLocationType = myLocationStyle.getMyLocationType();
                    if (myLocationType == 1) {
                        bfVar2.f30333m.a(location.getBearing());
                    } else if (myLocationType != 2) {
                        if (myLocationType != 3) {
                            bfVar2.f30333m.a(location.getBearing());
                            ab abVar = bfVar2.f30321a;
                            if (abVar != null) {
                                abVar.a(CameraUpdateFactory.newLatLng(latLng));
                            }
                        } else {
                            ab abVar2 = bfVar2.f30321a;
                            if (abVar2 != null) {
                                bfVar2.f30321a.a(CameraUpdateFactory.rotateTo(location.getBearing(), abVar2.a().tilt));
                            }
                        }
                    }
                }
                WeakReference<TencentMap.OnMyLocationChangeListener> weakReference = bfVar2.f30326f;
                if (weakReference == null || (onMyLocationChangeListener = weakReference.get()) == null) {
                    return;
                }
                onMyLocationChangeListener.onMyLocationChange(location);
            }
        }
    };

    /* renamed from: r, reason: collision with root package name */
    public final Handler f30338r = new Handler(ko.a("gesture"));

    /* renamed from: com.tencent.mapsdk.internal.bf$2, reason: invalid class name */
    public class AnonymousClass2 implements Runnable {
        public AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            CustomLocationProvider.getInstance().requestLatestLocation();
            if (bf.this.f30324d) {
                if (CustomLocationProvider.getInstance().hasLocation()) {
                    bf.this.f30338r.postDelayed(this, 300000L);
                } else {
                    bf.this.f30338r.postDelayed(this, 60000L);
                }
            }
        }
    }

    public bf(ne neVar, ab abVar) {
        this.f30333m = neVar;
        this.f30321a = abVar;
    }

    private BitmapDescriptor h() {
        return this.f30331k;
    }

    private void b(Location location) {
        TencentMap.OnMyLocationChangeListener onMyLocationChangeListener;
        if (!this.f30323c || location == null) {
            return;
        }
        LogUtil.b(kx.f31663z, "updateMyLocation ".concat(String.valueOf(location)));
        a(location);
        MyLocationStyle myLocationStyle = this.f30329i;
        if (myLocationStyle != null) {
            LatLng latLng = new LatLng(location.getLatitude(), location.getLongitude());
            Circle circle = this.f30325e;
            if (circle != null) {
                circle.setCenter(latLng);
                this.f30325e.setRadius(location.getAccuracy());
            }
            this.f30333m.a(GeoPoint.from(latLng), 0.0f, 0.0f, false);
            int myLocationType = myLocationStyle.getMyLocationType();
            if (myLocationType == 1) {
                this.f30333m.a(location.getBearing());
            } else if (myLocationType != 2) {
                if (myLocationType != 3) {
                    this.f30333m.a(location.getBearing());
                    ab abVar = this.f30321a;
                    if (abVar != null) {
                        abVar.a(CameraUpdateFactory.newLatLng(latLng));
                    }
                } else {
                    ab abVar2 = this.f30321a;
                    if (abVar2 != null) {
                        this.f30321a.a(CameraUpdateFactory.rotateTo(location.getBearing(), abVar2.a().tilt));
                    }
                }
            }
        }
        WeakReference<TencentMap.OnMyLocationChangeListener> weakReference = this.f30326f;
        if (weakReference == null || (onMyLocationChangeListener = weakReference.get()) == null) {
            return;
        }
        onMyLocationChangeListener.onMyLocationChange(location);
    }

    private void c() {
        this.f30324d = false;
        a();
        Circle circle = this.f30325e;
        if (circle != null) {
            circle.remove();
            this.f30325e = null;
        }
        LocationSource locationSource = this.f30322b;
        if (locationSource != null) {
            locationSource.deactivate();
            this.f30322b = null;
        }
        LocationRegion.LocationRegionChangedListener regionChangedListener = NetManager.getInstance().getRegionChangedListener();
        if (regionChangedListener != null) {
            Iterator<WeakReference<LocationRegion.LocationRegionChangedListener>> it = this.f30328h.iterator();
            while (it.hasNext()) {
                if (it.next().get() != regionChangedListener) {
                    it.remove();
                }
            }
        }
    }

    private void d() {
        LogUtil.c(kx.f31663z, "enableMyLocation : " + this.f30323c);
        if (this.f30323c) {
            return;
        }
        this.f30323c = true;
        this.f30333m.e(false);
        this.f30333m.f(false);
        this.f30333m.g(false);
        Circle circle = this.f30325e;
        if (circle != null) {
            circle.setVisible(true);
        }
    }

    private boolean e() {
        return this.f30323c;
    }

    private Location f() {
        if (this.f30330j == null) {
            return null;
        }
        return new Location(this.f30330j);
    }

    private LocationSource g() {
        return this.f30322b;
    }

    public final void a() {
        LogUtil.b(kx.f31663z, "disableMyLocation " + this.f30323c);
        if (this.f30323c) {
            this.f30323c = false;
            this.f30333m.e(true);
            this.f30333m.f(true);
            this.f30333m.g(true);
            this.f30334n = 0;
            Circle circle = this.f30325e;
            if (circle != null) {
                circle.setVisible(false);
            }
        }
    }

    private void a(LocationSource locationSource) {
        LogUtil.b(kx.f31663z, "setLocationSource " + locationSource + " enable " + this.f30323c);
        if (locationSource == null) {
            return;
        }
        LocationSource locationSource2 = this.f30322b;
        if (locationSource2 != null) {
            locationSource2.deactivate();
        }
        this.f30322b = locationSource;
        locationSource.activate(this.f30337q);
        LocationRegion.LocationRegionChangedListener regionChangedListener = NetManager.getInstance().getRegionChangedListener();
        if (regionChangedListener != null) {
            this.f30328h.add(new WeakReference<>(regionChangedListener));
        }
        if (CustomLocationProvider.getInstance().hasLocationSource()) {
            this.f30324d = true;
            this.f30338r.postDelayed(new AnonymousClass2(), 1000L);
        }
    }

    public final BitmapDescriptor b() {
        if (this.f30339t == null) {
            this.f30339t = BitmapDescriptorFactory.fromAsset(this.f30333m, "navi_marker_location.png");
        }
        return this.f30339t;
    }

    public final void a(Location location) {
        BitmapDescriptor compassImage;
        Bitmap bitmap;
        LatLng latLng = new LatLng(location.getLatitude(), location.getLongitude());
        if (this.f30325e == null) {
            CircleOptions circleOptions = new CircleOptions();
            circleOptions.radius(location.getAccuracy()).center(latLng).fillColor(this.f30329i.getFillColor()).strokeColor(this.f30329i.getStrokeColor()).strokeWidth(this.f30329i.getStrokeWidth());
            int circleLevel = this.f30329i.getCircleLevel();
            if (circleLevel != -1) {
                circleOptions.level(circleLevel);
            }
            circleOptions.zIndex(this.f30329i.getCircleZIndex());
            bh bhVar = this.f30333m.M;
            this.f30325e = bhVar == null ? null : bhVar.a(circleOptions);
        }
        if (this.f30334n == 0) {
            BitmapDescriptor myLocationIcon = this.f30329i.getMyLocationIcon();
            if (myLocationIcon == null) {
                myLocationIcon = b();
            }
            Bitmap bitmap2 = myLocationIcon.getBitmap(this.f30333m.getContext());
            if (bitmap2 != null && !bitmap2.isRecycled()) {
                this.f30331k = myLocationIcon;
                this.f30334n = this.f30333m.a(myLocationIcon.getFormater().getBitmapId(), this.f30329i.getAnchorU(), this.f30329i.getAnchorV());
            }
            int myLocationLevel = this.f30329i.getMyLocationLevel();
            if (myLocationLevel != -1) {
                this.f30333m.b(myLocationLevel);
            }
            this.f30333m.c(this.f30329i.getMyLocationZIndex());
            LocationCompass locationCompass = this.f30329i.getLocationCompass();
            if (locationCompass != null && locationCompass.getCompassImage() != null && (bitmap = (compassImage = locationCompass.getCompassImage()).getBitmap(this.f30333m.getContext())) != null && !bitmap.isRecycled()) {
                this.f30332l = compassImage;
                this.f30333m.c(compassImage.getFormater().getBitmapId());
                BitmapDescriptor[] compassGroupImages = locationCompass.getCompassGroupImages();
                if (compassGroupImages != null && compassGroupImages.length == 4) {
                    String[] strArr = new String[compassGroupImages.length];
                    for (int i16 = 0; i16 < compassGroupImages.length; i16++) {
                        BitmapDescriptor bitmapDescriptor = compassGroupImages[i16];
                        if (bitmapDescriptor != null) {
                            bitmapDescriptor.getBitmap(this.f30333m.getContext());
                            strArr[i16] = compassGroupImages[i16].getFormater().getBitmapId();
                        } else {
                            strArr[i16] = "";
                        }
                    }
                    this.f30333m.a(compassImage.getFormater().getBitmapId(), strArr[0], strArr[1], strArr[2], strArr[3]);
                }
            }
            LocationNavigationGravityline locationNavigationGravityline = this.f30329i.getLocationNavigationGravityline();
            if (locationNavigationGravityline != null) {
                this.f30333m.a(locationNavigationGravityline.getWidth(), locationNavigationGravityline.getColor(), locationNavigationGravityline.getDestination());
            }
        }
    }

    private void b(LocationRegion.LocationRegionChangedListener locationRegionChangedListener) {
        if (locationRegionChangedListener != null) {
            Iterator<WeakReference<LocationRegion.LocationRegionChangedListener>> it = this.f30328h.iterator();
            while (it.hasNext()) {
                if (it.next().get() != locationRegionChangedListener) {
                    it.remove();
                }
            }
        }
    }

    private static /* synthetic */ void b(bf bfVar, Location location) {
        TencentMap.OnMyLocationChangeListener onMyLocationChangeListener;
        if (!bfVar.f30323c || location == null) {
            return;
        }
        LogUtil.b(kx.f31663z, "updateMyLocation ".concat(String.valueOf(location)));
        bfVar.a(location);
        MyLocationStyle myLocationStyle = bfVar.f30329i;
        if (myLocationStyle != null) {
            LatLng latLng = new LatLng(location.getLatitude(), location.getLongitude());
            Circle circle = bfVar.f30325e;
            if (circle != null) {
                circle.setCenter(latLng);
                bfVar.f30325e.setRadius(location.getAccuracy());
            }
            bfVar.f30333m.a(GeoPoint.from(latLng), 0.0f, 0.0f, false);
            int myLocationType = myLocationStyle.getMyLocationType();
            if (myLocationType == 1) {
                bfVar.f30333m.a(location.getBearing());
            } else if (myLocationType != 2) {
                if (myLocationType != 3) {
                    bfVar.f30333m.a(location.getBearing());
                    ab abVar = bfVar.f30321a;
                    if (abVar != null) {
                        abVar.a(CameraUpdateFactory.newLatLng(latLng));
                    }
                } else {
                    ab abVar2 = bfVar.f30321a;
                    if (abVar2 != null) {
                        bfVar.f30321a.a(CameraUpdateFactory.rotateTo(location.getBearing(), abVar2.a().tilt));
                    }
                }
            }
        }
        WeakReference<TencentMap.OnMyLocationChangeListener> weakReference = bfVar.f30326f;
        if (weakReference == null || (onMyLocationChangeListener = weakReference.get()) == null) {
            return;
        }
        onMyLocationChangeListener.onMyLocationChange(location);
    }

    private void a(MyLocationStyle myLocationStyle, Location location) {
        if (location == null || myLocationStyle == null) {
            return;
        }
        LatLng latLng = new LatLng(location.getLatitude(), location.getLongitude());
        Circle circle = this.f30325e;
        if (circle != null) {
            circle.setCenter(latLng);
            this.f30325e.setRadius(location.getAccuracy());
        }
        this.f30333m.a(GeoPoint.from(latLng), 0.0f, 0.0f, false);
        int myLocationType = myLocationStyle.getMyLocationType();
        if (myLocationType == 1) {
            this.f30333m.a(location.getBearing());
            return;
        }
        if (myLocationType != 2) {
            if (myLocationType != 3) {
                this.f30333m.a(location.getBearing());
                ab abVar = this.f30321a;
                if (abVar != null) {
                    abVar.a(CameraUpdateFactory.newLatLng(latLng));
                    return;
                }
                return;
            }
            ab abVar2 = this.f30321a;
            if (abVar2 != null) {
                this.f30321a.a(CameraUpdateFactory.rotateTo(location.getBearing(), abVar2.a().tilt));
            }
        }
    }

    private void a(MyLocationStyle myLocationStyle) {
        BitmapDescriptor compassImage;
        Bitmap bitmap;
        if (myLocationStyle == null) {
            return;
        }
        this.f30329i = myLocationStyle;
        Circle circle = this.f30325e;
        if (circle != null) {
            circle.setFillColor(myLocationStyle.getFillColor());
            this.f30325e.setStrokeColor(myLocationStyle.getStrokeColor());
            this.f30325e.setStrokeWidth(myLocationStyle.getStrokeWidth());
            int circleLevel = myLocationStyle.getCircleLevel();
            if (circleLevel != -1) {
                this.f30325e.setLevel(circleLevel);
            }
            this.f30325e.setZIndex(myLocationStyle.getCircleZIndex());
        }
        LogUtil.b(kx.f31663z, "mMyLocationId: " + this.f30334n + ", mIcon " + this.f30331k + ", enableShowMyLocation: " + this.f30323c);
        if (!this.f30323c || this.f30331k == null) {
            return;
        }
        BitmapDescriptor myLocationIcon = myLocationStyle.getMyLocationIcon();
        if (myLocationIcon == null) {
            myLocationIcon = b();
        }
        Bitmap bitmap2 = myLocationIcon.getBitmap(this.f30333m.getContext());
        if (bitmap2 != null && !bitmap2.isRecycled()) {
            String bitmapId = myLocationIcon.getFormater().getBitmapId();
            if (!this.f30331k.getFormater().getBitmapId().equals(bitmapId)) {
                this.f30331k = myLocationStyle.getMyLocationIcon() == null ? b() : myLocationStyle.getMyLocationIcon();
                this.f30334n = this.f30333m.a(bitmapId, myLocationStyle.getAnchorU(), myLocationStyle.getAnchorV());
            }
        }
        int myLocationLevel = myLocationStyle.getMyLocationLevel();
        if (myLocationLevel != -1) {
            this.f30333m.b(myLocationLevel);
        }
        this.f30333m.c(myLocationStyle.getMyLocationZIndex());
        LocationCompass locationCompass = myLocationStyle.getLocationCompass();
        if (locationCompass != null && locationCompass.getCompassImage() != null && (bitmap = (compassImage = locationCompass.getCompassImage()).getBitmap(this.f30333m.getContext())) != null && !bitmap.isRecycled()) {
            String bitmapId2 = compassImage.getFormater().getBitmapId();
            BitmapDescriptor bitmapDescriptor = this.f30332l;
            if (!(bitmapDescriptor != null ? bitmapDescriptor.getFormater().getBitmapId() : "").equals(bitmapId2)) {
                this.f30332l = compassImage;
                this.f30333m.c(bitmapId2);
            }
            BitmapDescriptor[] compassGroupImages = locationCompass.getCompassGroupImages();
            if (compassGroupImages != null && compassGroupImages.length == 4) {
                String[] strArr = new String[compassGroupImages.length];
                for (int i16 = 0; i16 < compassGroupImages.length; i16++) {
                    BitmapDescriptor bitmapDescriptor2 = compassGroupImages[i16];
                    if (bitmapDescriptor2 != null) {
                        bitmapDescriptor2.getBitmap(this.f30333m.getContext());
                        strArr[i16] = compassGroupImages[i16].getFormater().getBitmapId();
                    } else {
                        strArr[i16] = "";
                    }
                }
                this.f30333m.a(bitmapId2, strArr[0], strArr[1], strArr[2], strArr[3]);
            }
        }
        LocationNavigationGravityline locationNavigationGravityline = myLocationStyle.getLocationNavigationGravityline();
        if (locationNavigationGravityline != null) {
            this.f30333m.a(locationNavigationGravityline.getWidth(), locationNavigationGravityline.getColor(), locationNavigationGravityline.getDestination());
        }
    }

    private void a(TencentMap.OnMyLocationChangeListener onMyLocationChangeListener) {
        if (onMyLocationChangeListener == null) {
            return;
        }
        this.f30326f = new WeakReference<>(onMyLocationChangeListener);
    }

    private boolean a(float f16, float f17) {
        WeakReference<TencentMap.OnMyLocationClickListener> weakReference;
        TencentMap.OnMyLocationClickListener onMyLocationClickListener;
        TappedElement tappedElementA = this.f30333m.f31951m.f30399a.i().a(f16, f17);
        boolean z16 = tappedElementA != null && tappedElementA.type == 6;
        if (!z16 || (weakReference = this.f30327g) == null || (onMyLocationClickListener = weakReference.get()) == null) {
            return z16;
        }
        LatLng latLng = new LatLng();
        Location location = this.f30330j;
        if (location != null) {
            latLng.setAltitude(location.getAltitude());
            latLng.setLongitude(this.f30330j.getLongitude());
            latLng.setLatitude(this.f30330j.getLatitude());
        }
        return onMyLocationClickListener.onMyLocationClicked(latLng);
    }

    private void a(TencentMap.OnMyLocationClickListener onMyLocationClickListener) {
        if (onMyLocationClickListener == null) {
            return;
        }
        this.f30327g = new WeakReference<>(onMyLocationClickListener);
    }

    private void a(LocationRegion.LocationRegionChangedListener locationRegionChangedListener) {
        if (locationRegionChangedListener != null) {
            this.f30328h.add(new WeakReference<>(locationRegionChangedListener));
        }
    }
}
