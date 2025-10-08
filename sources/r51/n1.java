package r51;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.map.sdk.comps.vis.VisualLayer;
import com.tencent.mapsdk.raster.model.BitmapDescriptor;
import com.tencent.mapsdk.raster.model.CameraPosition;
import com.tencent.mapsdk.raster.model.CustomLayer;
import com.tencent.mapsdk.raster.model.CustomLayerOptions;
import com.tencent.mapsdk.raster.model.IndoorInfo;
import com.tencent.mapsdk.raster.model.LatLng;
import com.tencent.mapsdk.raster.model.LatLngBounds;
import com.tencent.mapsdk.raster.model.Marker;
import com.tencent.mapsdk.raster.model.MarkerOptions;
import com.tencent.mapsdk.raster.model.OverlayLevel;
import com.tencent.mapsdk.raster.model.Polygon;
import com.tencent.mapsdk.raster.model.PolygonOptions;
import com.tencent.mapsdk.raster.model.Polyline;
import com.tencent.mapsdk.raster.model.PolylineOptions;
import com.tencent.mm.R;
import com.tencent.mm.plugin.location_soso.api.SoSoMapView;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tencentmap.mapsdk.map.CameraUpdate;
import com.tencent.tencentmap.mapsdk.map.CameraUpdateFactory;
import com.tencent.tencentmap.mapsdk.map.CancelableCallback;
import com.tencent.tencentmap.mapsdk.map.TencentMapOptions;
import com.tencent.tencentmap.mapsdk.maps.CustomLocationProvider;
import com.tencent.tencentmap.mapsdk.maps.TencentMap;
import com.tencent.tencentmap.mapsdk.maps.TencentMapInitializer;
import com.tencent.tencentmap.mapsdk.maps.model.Arc;
import com.tencent.tencentmap.mapsdk.maps.model.ArcOptions;
import com.tencent.tencentmap.mapsdk.maps.model.GroundOverlay;
import com.tencent.tencentmap.mapsdk.maps.model.GroundOverlayOptions;
import com.tencent.tencentmap.mapsdk.maps.model.MarkerCollisionItem;
import com.tencent.tencentmap.mapsdk.maps.model.MarkerCollisionRelation;
import com.tencent.tencentmap.mapsdk.maps.model.MarkerCollisionRelationUnit;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.animation.MarkerTranslateAnimator;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.Cluster;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.ClusterManager;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.view.DefaultClusterRenderer;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class n1 implements y2 {
    public static final long A0;

    /* renamed from: z0 */
    public static final String f342190z0;
    public final CustomLocationProvider.MyLocationSource C;
    public SurfaceView D;
    public final Runnable E;
    public c2 F;
    public s2 G;
    public boolean H;
    public q2 I;

    /* renamed from: J */
    public Runnable f342191J;
    public r2 K;
    public t1 L;
    public final Map M;
    public final ArrayList N;
    public final Queue O;
    public final CancelableCallback P;
    public final ArrayList Q;
    public final ArrayList R;
    public final Map S;
    public final Map T;
    public final Map U;
    public final ArrayList V;
    public final ArrayList W;
    public boolean X;
    public a3 Y;
    public final cd1.b Z;

    /* renamed from: a */
    public final Context f342192a;

    /* renamed from: a0 */
    public long f342193a0;

    /* renamed from: b */
    public final String f342194b;

    /* renamed from: b0 */
    public final AtomicBoolean f342195b0;

    /* renamed from: c */
    public final FrameLayout f342196c;

    /* renamed from: c0 */
    public final AtomicBoolean f342197c0;

    /* renamed from: d */
    public final ImageView f342198d;

    /* renamed from: d0 */
    public final Object f342199d0;

    /* renamed from: e */
    public final SoSoMapView f342200e;

    /* renamed from: e0 */
    public g2 f342201e0;

    /* renamed from: f */
    public boolean f342202f;

    /* renamed from: f0 */
    public final ArrayList f342203f0;

    /* renamed from: g */
    public b2 f342204g;

    /* renamed from: g0 */
    public final ArrayList f342205g0;

    /* renamed from: h */
    public f2 f342206h;

    /* renamed from: h0 */
    public final ArrayList f342207h0;

    /* renamed from: i */
    public e2 f342208i;

    /* renamed from: i0 */
    public final AtomicInteger f342209i0;

    /* renamed from: j */
    public j2 f342210j;

    /* renamed from: j0 */
    public final HashMap f342211j0;

    /* renamed from: k */
    public int f342212k;

    /* renamed from: k0 */
    public final HashMap f342213k0;

    /* renamed from: l */
    public String f342214l;

    /* renamed from: l0 */
    public l21.d f342215l0;

    /* renamed from: m */
    public String f342216m;

    /* renamed from: m0 */
    public boolean f342217m0;

    /* renamed from: n */
    public int f342218n;

    /* renamed from: n0 */
    public boolean f342219n0;

    /* renamed from: o */
    public boolean f342220o;

    /* renamed from: o0 */
    public final HashMap f342221o0;

    /* renamed from: p */
    public boolean f342222p;

    /* renamed from: p0 */
    public final HashMap f342223p0;

    /* renamed from: q0 */
    public final HashMap f342225q0;

    /* renamed from: r0 */
    public final HashMap f342227r0;

    /* renamed from: s */
    public volatile ClusterManager f342228s;

    /* renamed from: s0 */
    public s1 f342229s0;

    /* renamed from: t */
    public DefaultClusterRenderer f342230t;

    /* renamed from: t0 */
    public i2 f342231t0;

    /* renamed from: u0 */
    public int f342233u0;

    /* renamed from: v0 */
    public String f342235v0;

    /* renamed from: w0 */
    public boolean f342237w0;

    /* renamed from: x */
    public u2 f342238x;

    /* renamed from: x0 */
    public boolean f342239x0;

    /* renamed from: y */
    public t2 f342240y;

    /* renamed from: y0 */
    public final TencentMap.OnAuthResultCallback f342241y0;

    /* renamed from: q */
    public volatile HashMap f342224q = new HashMap();

    /* renamed from: r */
    public volatile HashMap f342226r = new HashMap();

    /* renamed from: u */
    public boolean f342232u = false;

    /* renamed from: v */
    public boolean f342234v = false;

    /* renamed from: w */
    public final Object f342236w = new Object();

    /* renamed from: z */
    public Location f342242z = null;
    public boolean A = false;
    public boolean B = false;

    static {
        String string = "E6FBZ-OLSCQ-UIU5C-GWLJ7-ABUPT-V7FJX";
        try {
            string = com.tencent.mm.sdk.platformtools.a3.f181960a.getPackageManager().getApplicationInfo(com.tencent.mm.sdk.platformtools.a3.f181960a.getPackageName(), 128).metaData.getString("TencentMapSubKey", "E6FBZ-OLSCQ-UIU5C-GWLJ7-ABUPT-V7FJX");
        } catch (PackageManager.NameNotFoundException e16) {
            com.tencent.mm.sdk.platformtools.m2.m("Luggage.AndroidPackageUtil", "", e16);
        }
        f342190z0 = string;
        A0 = 500L;
    }

    public n1(Context context, String str, Map map) {
        boolean z16 = false;
        h hVar = new h(this);
        this.C = hVar;
        this.E = new b(this);
        this.H = false;
        this.M = new ConcurrentHashMap();
        this.N = new ArrayList();
        this.O = new LinkedList();
        this.P = new g(this);
        this.Q = new ArrayList();
        this.R = new ArrayList();
        this.S = new ConcurrentHashMap();
        this.T = new ConcurrentHashMap();
        e1 e1Var = new e1(this);
        this.U = new ConcurrentHashMap();
        this.V = new ArrayList();
        this.W = new ArrayList();
        this.Z = new q0(this);
        this.f342193a0 = 0L;
        this.f342195b0 = new AtomicBoolean(false);
        this.f342197c0 = new AtomicBoolean(false);
        this.f342199d0 = new Object();
        this.f342203f0 = new ArrayList();
        this.f342205g0 = new ArrayList();
        this.f342207h0 = new ArrayList();
        this.f342209i0 = new AtomicInteger(100);
        this.f342211j0 = new HashMap();
        this.f342213k0 = new HashMap();
        this.f342221o0 = new HashMap();
        this.f342223p0 = new HashMap();
        this.f342225q0 = new HashMap();
        this.f342227r0 = new HashMap();
        this.f342233u0 = 0;
        this.f342235v0 = "";
        this.f342237w0 = false;
        this.f342239x0 = false;
        y0 y0Var = new y0(this);
        this.f342241y0 = y0Var;
        context = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.f342192a = context;
        this.f342194b = str;
        FrameLayout frameLayout = new FrameLayout(context);
        this.f342196c = frameLayout;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        frameLayout.setBackgroundColor(0);
        frameLayout.setLayoutParams(layoutParams);
        TencentMapOptions tencentMapOptionsV = v(map);
        if (map.containsKey("isOverseasUser") && ((Boolean) map.get("isOverseasUser")).booleanValue()) {
            z16 = true;
        }
        if (z16) {
            tencentMapOptionsV.setServiceProtocol(1, Integer.valueOf(R.raw.sdk_protocol));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "isOverseaUser:%b", Boolean.valueOf(z16));
        TencentMapInitializer.setAgreePrivacy(true);
        tencentMapOptionsV.setOnAuthResultCallback(y0Var);
        tencentMapOptionsV.setEnableLogger(true);
        CustomLocationProvider.getInstance().setMyLocationSource(null, hVar);
        SoSoMapView soSoMapView = new SoSoMapView(context, tencentMapOptionsV);
        this.f342200e = soSoMapView;
        frameLayout.addView(soSoMapView, new FrameLayout.LayoutParams(-1, -1));
        ImageView imageView = new ImageView(context);
        this.f342198d = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        frameLayout.addView(imageView, new ViewGroup.LayoutParams(-1, -1));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "map:%s, init", this);
        soSoMapView.getMap().setInfoWindowAdapter(e1Var);
        soSoMapView.getMap().setMapAnchor(0.5f, 0.5f);
        soSoMapView.getMap().enableMultipleInfowindow(true);
        soSoMapView.getMap().setMapStyle(this.f342218n);
        soSoMapView.getMap().setMapType(this.f342222p ? 1008 : 1000);
        soSoMapView.getMap().setHandDrawMapEnable(this.f342220o);
        soSoMapView.getMap().setOnInfoWindowClickListener(new v(this));
        soSoMapView.getMap().setOnMarkerClickListener(new g0(this));
        soSoMapView.getMap().setOnMapClickListener(new s0(this));
        soSoMapView.getMap().setOnMapLoadedListener(new z0(this));
        soSoMapView.getMap().setOnMapPoiClickListener(new a1(this));
        soSoMapView.getMap().setOnIndoorStateChangeListener(new b1(this));
        soSoMapView.getMap().setOnPolylineClickListener(new c1(this));
        soSoMapView.getMap().setOnMarkerCollisionStatusListener(new d1(this));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "map:%s onCreate", this);
        soSoMapView.onCreate(null);
        G();
    }

    public static void f(n1 n1Var) {
        SoSoMapView soSoMapView;
        if (n1Var.f342212k != 0 || (soSoMapView = n1Var.f342200e) == null || n1Var.f342197c0.get()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - n1Var.f342193a0 > 500) {
            n1Var.f342193a0 = jCurrentTimeMillis;
            if (n1Var.f342195b0.compareAndSet(false, true)) {
                soSoMapView.getMap().getScreenShot(new r0(n1Var));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0158  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Bitmap g(r51.n1 r11, float r12, float r13, android.graphics.Bitmap r14) {
        /*
            Method dump skipped, instructions count: 347
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r51.n1.g(r51.n1, float, float, android.graphics.Bitmap):android.graphics.Bitmap");
    }

    public static void h(n1 n1Var, String str, MarkerOptions markerOptions, o2 o2Var, Marker marker) {
        n1Var.getClass();
        if (o2Var == null) {
            return;
        }
        markerOptions.position(new LatLng(o2Var.f342263c, o2Var.f342264d));
        if (!x8.K0(null)) {
            markerOptions.title(null);
        }
        if (!x8.K0(o2Var.f342276p)) {
            markerOptions.contentDescription(o2Var.f342276p);
        }
        markerOptions.rotation(o2Var.f342266f);
        markerOptions.alpha(o2Var.f342267g);
        FrameLayout frameLayout = (FrameLayout) ((LayoutInflater) n1Var.f342192a.getSystemService("layout_inflater")).inflate(R.layout.a3o, (ViewGroup) null);
        n1Var.V(str, o2Var, marker, n1Var.f342215l0, (ImageView) frameLayout.findViewById(R.id.jbt), frameLayout, o2Var.f342261a);
        markerOptions.markerView(frameLayout);
        markerOptions.anchor(o2Var.f342271k, o2Var.f342272l);
        markerOptions.tag(str);
        markerOptions.infoWindowHideAnimation(new y(n1Var));
        markerOptions.infoWindowShowAnimation(new z(n1Var));
        markerOptions.visible(true);
        markerOptions.zIndex(o2Var.f342273m + 2);
        markerOptions.level(OverlayLevel.OverlayLevelAboveLabels);
        if (!x8.K0(o2Var.f342274n) && !x8.K0(o2Var.f342275o)) {
            markerOptions.indoorInfo(new IndoorInfo(o2Var.f342274n, o2Var.f342275o));
        }
        m2 m2Var = o2Var.f342279s;
        if (m2Var != null) {
            markerOptions.infoWindowOffset(m2Var.f342180p, m2Var.f342181q);
        }
        if (TextUtils.isEmpty(o2Var.f342277q) || !o2Var.f342277q.equals("poi")) {
            if (marker != null) {
                marker.setCollisions(MarkerCollisionItem.NONE);
            }
            markerOptions.setCollisions(MarkerCollisionItem.NONE);
        } else {
            if (marker != null) {
                marker.setCollisions(MarkerCollisionItem.POI);
            }
            markerOptions.setCollisions(MarkerCollisionItem.POI);
        }
    }

    public static Bitmap i(n1 n1Var, InputStream inputStream, String str, int i16) {
        n1Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "fetchBitmapFromStream:%s", str);
        InputStream inputStreamA = u31.b.a(inputStream);
        "HUAWEI".equals(Build.MANUFACTURER);
        inputStreamA.mark(8388608);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        try {
            com.tencent.mm.plugin.appbrand.jsapi.media.w1.a().O9(inputStreamA, null, options);
            try {
                inputStreamA.reset();
                if (options.inSampleSize <= 1) {
                    options.inSampleSize = 1;
                }
                while (true) {
                    int i17 = options.outHeight * options.outWidth;
                    int i18 = options.inSampleSize;
                    if ((i17 / i18) / i18 <= i16) {
                        options.inJustDecodeBounds = false;
                        options.inMutable = true;
                        return com.tencent.mm.plugin.appbrand.jsapi.media.w1.a().O9(inputStreamA, null, options);
                    }
                    options.inSampleSize = i18 + 1;
                }
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Map.DefaultTencentMapView", "decodeBitmapFromStream, exist exception, url=%s", str);
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Map.DefaultTencentMapView", th6, "", new Object[0]);
                return null;
            }
        } catch (IllegalArgumentException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Map.DefaultTencentMapView", "decodeBitmapFromStream, exist exception, url=%s", str);
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Map.DefaultTencentMapView", e16, "[CAUGHT EXCEPTION]", new Object[0]);
            return null;
        }
    }

    public w2 A() {
        LatLngBounds latLngBounds = this.f342200e.getProjection().getVisibleRegion().getLatLngBounds();
        x1 x1Var = new x1();
        x1Var.f342361a = new w1(latLngBounds.getSouthwest().getLatitude(), latLngBounds.getSouthwest().getLongitude());
        x1Var.f342362b = new w1(latLngBounds.getNortheast().getLatitude(), latLngBounds.getNortheast().getLongitude());
        x2 x2Var = new x2();
        x2Var.f342363a = x1Var;
        w2 w2Var = new w2();
        w2Var.f342356a = x2Var;
        return w2Var;
    }

    public final SurfaceView B(ViewGroup viewGroup) {
        if (viewGroup != null && viewGroup.getChildCount() != 0) {
            int childCount = viewGroup.getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                View childAt = viewGroup.getChildAt(i16);
                if (childAt instanceof SurfaceView) {
                    return (SurfaceView) childAt;
                }
                if (childAt instanceof ViewGroup) {
                    return B((ViewGroup) childAt);
                }
            }
        }
        return null;
    }

    public boolean C(boolean z16, boolean z17, int i16, int i17, g2 g2Var) {
        boolean z18;
        if (this.f342200e.getMap() == null) {
            z18 = false;
        } else {
            this.f342232u = true;
            v0 v0Var = new v0(this, i16, i17);
            if (Looper.myLooper() == Looper.getMainLooper()) {
                v0Var.run();
            } else {
                x3.h(v0Var);
            }
            z18 = true;
        }
        if (z18) {
            this.f342201e0 = g2Var;
            this.f342217m0 = z17;
            this.f342219n0 = z16;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "initMapMarkerCluster zoomOnClick:%b, enableDefaultStyle:%b", Boolean.valueOf(z17), Boolean.valueOf(z16));
        }
        return z18;
    }

    public void D(double d16, double d17, float f16, float f17, float f18, boolean z16) {
        com.tencent.tencentmap.mapsdk.map.TencentMap map;
        if ((f16 == -1.0f && f17 == -1.0f && f18 == -1.0f && d16 == -1.0d && d17 == -1.0d) || (map = this.f342200e.getMap()) == null) {
            return;
        }
        if (!z16) {
            CameraUpdate cameraUpdateH = H(map, f16, f17, f18, d16, d17);
            this.H = false;
            map.moveCamera(cameraUpdateH);
        } else {
            i iVar = new i(this, map, f16, f17, f18, d16, d17);
            LinkedList linkedList = (LinkedList) this.O;
            linkedList.add(iVar);
            if (linkedList.size() == 1) {
                iVar.run();
            }
        }
    }

    public void E(String str, ArrayList arrayList, long j16, boolean z16, double d16, h2 h2Var, p2 p2Var) {
        m1 m1VarZ = z(str);
        int i16 = 0;
        if (m1VarZ == null || m1VarZ.f342161c == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Map.DefaultTencentMapView", "get marker failed!", null);
            if (h2Var != null) {
                h2Var.a(false);
                return;
            }
            return;
        }
        if (arrayList == null || arrayList.size() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Map.DefaultTencentMapView", "keyFrame is empty, err, return", null);
            if (h2Var != null) {
                h2Var.a(false);
                return;
            }
            return;
        }
        synchronized (this.f342224q) {
            if (this.f342224q.containsKey(str)) {
                zc1.k0.b(new i0(this, (MarkerTranslateAnimator) this.f342224q.get(str)));
            }
        }
        LatLng[] latLngArr = new LatLng[arrayList.size()];
        for (Iterator it = arrayList.iterator(); it.hasNext(); it = it) {
            w1 w1Var = (w1) it.next();
            latLngArr[i16] = new LatLng(w1Var.f342354a, w1Var.f342355b);
            i16++;
        }
        MarkerTranslateAnimator markerTranslateAnimator = new MarkerTranslateAnimator(m1VarZ.f342161c, j16, latLngArr, z16, p2Var != null ? new j0(this, p2Var) : null);
        if (p2Var != null && d16 >= 0.0d) {
            markerTranslateAnimator.setPrecision(d16);
        }
        markerTranslateAnimator.addAnimatorListener(new k0(this, h2Var, str));
        synchronized (this.f342224q) {
            this.f342224q.put(str, markerTranslateAnimator);
        }
        zc1.k0.b(new l0(this, markerTranslateAnimator));
        if (m1VarZ.f342162d != null) {
            synchronized (this.f342226r) {
                if (this.f342226r.containsKey(str)) {
                    zc1.k0.b(new m0(this, (MarkerTranslateAnimator) this.f342226r.get(str)));
                }
            }
            MarkerTranslateAnimator markerTranslateAnimator2 = new MarkerTranslateAnimator(m1VarZ.f342162d, j16, latLngArr, z16);
            markerTranslateAnimator2.addAnimatorListener(new n0(this, str));
            synchronized (this.f342226r) {
                this.f342226r.put(str, markerTranslateAnimator2);
            }
            zc1.k0.b(new o0(this, markerTranslateAnimator2));
        }
    }

    public void F() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "map:%s onPause", this);
        int i16 = this.f342212k;
        SoSoMapView soSoMapView = this.f342200e;
        if (i16 == 0) {
            this.f342198d.setVisibility(0);
            SurfaceView surfaceViewB = this.D;
            if (surfaceViewB == null) {
                if (surfaceViewB == null) {
                    surfaceViewB = B(soSoMapView);
                    this.D = surfaceViewB;
                }
                this.D = surfaceViewB;
            }
            if (this.D != null) {
                x3.i(this.E, 100L);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Map.DefaultTencentMapView", "hideTencentMap err", null);
            }
            soSoMapView.setVisibility(4);
            soSoMapView.getMap().getScreenShot(new a(this));
        } else {
            soSoMapView.onPause();
        }
        this.f342202f = true;
        boolean z16 = this.X;
        cd1.b bVar = this.Z;
        if (z16) {
            ((se.e) ((cd1.c) uc.f.a(cd1.c.class))).h("gcj02", bVar, u());
            f3.g(this);
            return;
        }
        if (this.A) {
            ((se.e) ((cd1.c) uc.f.a(cd1.c.class))).h("gcj02", bVar, u());
            this.A = false;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "unregisterLocation from needGetMyLocation", null);
        }
    }

    public void G() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "map:%s onResume", this);
        int i16 = this.f342212k;
        SoSoMapView soSoMapView = this.f342200e;
        if (i16 == 0) {
            this.f342198d.setVisibility(4);
            soSoMapView.setVisibility(0);
            soSoMapView.onResume();
            SurfaceView surfaceViewB = this.D;
            if (surfaceViewB == null) {
                if (surfaceViewB == null) {
                    surfaceViewB = B(soSoMapView);
                    this.D = surfaceViewB;
                }
                this.D = surfaceViewB;
            }
            if (this.D != null) {
                x3.l(this.E);
                this.D.setVisibility(0);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Map.DefaultTencentMapView", "showTencentMap err", null);
            }
        } else {
            soSoMapView.onResume();
        }
        this.f342202f = false;
        if (this.X) {
            cd1.c cVar = (cd1.c) uc.f.a(cd1.c.class);
            ((se.e) cVar).f("gcj02", this.Z, u());
            f3.e(this);
        }
    }

    public final CameraUpdate H(com.tencent.tencentmap.mapsdk.map.TencentMap tencentMap, float f16, float f17, float f18, double d16, double d17) {
        if (f16 == -1.0f && f17 == -1.0f && f18 == -1.0f && d16 != -1.0d && d17 != -1.0d) {
            return CameraUpdateFactory.newLatLng(new LatLng(d16, d17));
        }
        CameraPosition cameraPosition = tencentMap.getCameraPosition();
        CameraPosition.Builder builderSkew = new CameraPosition.Builder(cameraPosition).bearing(cameraPosition.getBearing()).skew(cameraPosition.getSkew());
        tencentMap.getCameraPosition();
        tencentMap.getCameraPosition().getBearing();
        tencentMap.getCameraPosition().getSkew();
        if (f16 != -1.0f) {
            builderSkew.zoom(f16);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "map_scale zoom:%f", Float.valueOf(f16));
        }
        if (f17 != -1.0f) {
            builderSkew.bearing(f17);
        }
        if (f18 != -1.0f) {
            builderSkew.skew(f18);
        }
        if (d16 != -1.0d && d17 != -1.0d) {
            builderSkew.target(new LatLng(d16, d17));
        }
        return CameraUpdateFactory.newCameraPosition(builderSkew.build());
    }

    public final void I(m1 m1Var) {
        if (m1Var.f342161c == null) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            m1Var.f342161c.refreshInfoWindow();
        } else {
            x3.h(new b0(this, m1Var));
        }
    }

    public void J() {
        synchronized (this.V) {
            Iterator it = this.V.iterator();
            while (it.hasNext()) {
                ((g1) it.next()).f342116a.remove();
            }
            this.V.clear();
        }
    }

    public void K() {
        Map map = this.S;
        Iterator it = ((ConcurrentHashMap) map).values().iterator();
        while (it.hasNext()) {
            ((Polyline) it.next()).remove();
        }
        ((ConcurrentHashMap) map).clear();
    }

    public void L() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "map:%s removeAllMarker", this);
        for (m1 m1Var : ((ConcurrentHashMap) this.U).values()) {
            Marker marker = m1Var.f342161c;
            if (marker != null) {
                marker.remove();
            }
            Marker marker2 = m1Var.f342162d;
            if (marker2 != null) {
                if (marker2.getMarkerView() != null && (m1Var.f342162d.getMarkerView() instanceof ie1.f)) {
                    g3.a((ie1.f) m1Var.f342162d.getMarkerView());
                }
                m1Var.f342162d.remove();
            }
        }
        ((ConcurrentHashMap) this.U).clear();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "removeAllMapCluster", null);
        if (this.f342228s != null) {
            ArrayList arrayList = new ArrayList();
            synchronized (this.f342199d0) {
                arrayList.addAll(this.f342203f0);
                this.f342205g0.clear();
                this.f342203f0.clear();
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                this.f342228s.removeItem((l1) it.next());
            }
            this.f342228s.cluster();
            this.f342207h0.clear();
            this.f342213k0.clear();
        }
    }

    public void M() {
        synchronized (this.W) {
            Iterator it = this.W.iterator();
            while (it.hasNext()) {
                ((Polygon) it.next()).remove();
            }
            this.W.clear();
        }
    }

    public boolean N(int i16) {
        HashMap map = this.f342221o0;
        if (!map.containsKey("" + i16)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Map.DefaultTencentMapView", "removeGroundOverlay fail, groundOverlay not exist", null);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "removeGroundOverlay id:%d", Integer.valueOf(i16));
        GroundOverlay groundOverlay = (GroundOverlay) map.remove("" + i16);
        if (groundOverlay == null) {
            return false;
        }
        groundOverlay.remove();
        return true;
    }

    public boolean O(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "map:%s removeLabelMarker markerId:%s", this, str);
        m1 m1Var = (m1) ((ConcurrentHashMap) this.U).remove(str + "#label");
        if (m1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Map.DefaultTencentMapView", "marker:%s is null", str);
            return false;
        }
        Marker marker = m1Var.f342162d;
        if (marker == null) {
            return true;
        }
        if (marker.getMarkerView() != null && (m1Var.f342162d.getMarkerView() instanceof ie1.f)) {
            g3.a((ie1.f) m1Var.f342162d.getMarkerView());
        }
        m1Var.f342162d.remove();
        return true;
    }

    public boolean P(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "map:%s removeLine lineId:%s", this, str);
        Map map = this.S;
        Polyline polyline = (Polyline) ((ConcurrentHashMap) map).get(str);
        if (polyline == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Map.DefaultTencentMapView", "lineId:%s is null", str);
            return false;
        }
        polyline.remove();
        ((ConcurrentHashMap) map).remove(str);
        ((ConcurrentHashMap) this.T).remove(polyline.getId());
        return true;
    }

    public boolean Q(String str) {
        HashMap map = this.f342223p0;
        if (!map.containsKey("" + str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Map.DefaultTencentMapView", "removeMapVisualLayer fail, VisualLayer not exist", null);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "removeMapVisualLayer layerId:%s", str);
        VisualLayer visualLayer = (VisualLayer) map.remove("" + str);
        if (visualLayer == null) {
            return false;
        }
        VisualLayer.OnLayerStatusChangedListener onLayerStatusChangedListener = (VisualLayer.OnLayerStatusChangedListener) this.f342227r0.remove(str);
        if (onLayerStatusChangedListener != null) {
            visualLayer.removeLayerStatusChangedListener(onLayerStatusChangedListener);
        }
        visualLayer.remove();
        return true;
    }

    public boolean R(String str) {
        boolean z16;
        l1 l1Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "map:%s removeMarker markerId:%s", this, str);
        if (this.f342205g0.contains(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "removeMapMarkerClusterGeometry id:%s", str);
            if (this.f342228s != null && !TextUtils.isEmpty(str)) {
                synchronized (this.f342199d0) {
                    Iterator it = this.f342203f0.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            l1Var = null;
                            break;
                        }
                        l1Var = (l1) it.next();
                        if (str.contains(l1Var.f342152a)) {
                            break;
                        }
                    }
                }
                if (l1Var != null) {
                    this.f342228s.removeItem(l1Var);
                    synchronized (this.f342199d0) {
                        this.f342203f0.remove(l1Var);
                        this.f342205g0.remove(str);
                    }
                    this.f342213k0.remove(str);
                    if (l1Var.f342154c > 0) {
                        O("" + l1Var.f342154c);
                        this.f342207h0.remove(Integer.valueOf(l1Var.f342154c));
                        this.f342211j0.remove(Integer.valueOf(l1Var.f342154c));
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "remove MapMarker ClusterGeometry success id:%s", str);
                    this.f342228s.cluster();
                }
            }
        }
        m1 m1Var = (m1) ((ConcurrentHashMap) this.U).get(str);
        if (m1Var != null) {
            Marker marker = m1Var.f342161c;
            if (marker != null) {
                MarkerCollisionRelationUnit markerCollisionRelationUnit = m1Var.f342164f;
                if (markerCollisionRelationUnit != null) {
                    marker.removeCollisionUnit(markerCollisionRelationUnit);
                }
                m1Var.f342161c.remove();
            }
            Marker marker2 = m1Var.f342162d;
            if (marker2 != null) {
                if (marker2.getMarkerView() != null && (m1Var.f342162d.getMarkerView() instanceof ie1.f)) {
                    g3.a((ie1.f) m1Var.f342162d.getMarkerView());
                }
                m1Var.f342162d.remove();
            }
            synchronized (this.f342236w) {
                m1Var.f342163e = null;
            }
            ((ConcurrentHashMap) this.U).remove(str);
            z16 = true;
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Map.DefaultTencentMapView", "marker:%s is null", str);
            z16 = false;
        }
        m1 m1Var2 = (m1) ((ConcurrentHashMap) this.U).remove(str + "#label");
        if (m1Var2 == null) {
            return z16;
        }
        Marker marker3 = m1Var2.f342162d;
        if (marker3 != null) {
            marker3.remove();
        }
        Marker marker4 = m1Var2.f342161c;
        if (marker4 != null) {
            marker4.remove();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "remove labelMarker id:%s", str + "#label");
        return true;
    }

    public final void S(String str, Marker marker, ImageView imageView, FrameLayout frameLayout, boolean z16) {
        if (imageView != null) {
            if (z16) {
                imageView.setImageResource(R.drawable.bvh);
            } else {
                imageView.setImageBitmap(null);
            }
        }
        W(str, marker, frameLayout);
    }

    public void T(i2 i2Var) {
        this.f342231t0 = i2Var;
        if (i2Var != null) {
            if (this.f342239x0) {
                synchronized (this) {
                    this.f342239x0 = false;
                }
                this.f342231t0.onAuthSuccess();
            }
            if (this.f342237w0) {
                synchronized (this) {
                    this.f342237w0 = false;
                }
                this.f342231t0.onAuthFail(this.f342233u0, this.f342235v0);
            }
        }
    }

    public final void U(MarkerOptions markerOptions, o2 o2Var, boolean z16) {
        String str;
        n2 n2Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "setMarkerCollision", null);
        if (TextUtils.isEmpty(o2Var.f342277q)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Map.DefaultTencentMapView", "collision is null", null);
            return;
        }
        if (o2Var.f342277q.contains("marker")) {
            markerOptions.level(OverlayLevel.OverlayLevelAboveLabels);
            if (o2Var.f342278r.contains("alone")) {
                markerOptions.setMarkerCollisionRelation(MarkerCollisionRelation.ALONE);
            } else if (o2Var.f342278r.contains("together")) {
                markerOptions.setMarkerCollisionRelation(MarkerCollisionRelation.TOGETHER);
            }
        }
        String str2 = o2Var.f342277q;
        if (!z16 || (n2Var = o2Var.f342280t) == null) {
            str = "";
        } else {
            str = n2Var.f342256n;
            if (o2Var.f342278r.contains("alone") && !TextUtils.isEmpty(str)) {
                str2 = str;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "collision\uff1a%s, labelCollision:%s", o2Var.f342277q, str);
        if (z16 && o2Var.f342278r.contains("together")) {
            markerOptions.setCollisions(MarkerCollisionItem.NONE);
            return;
        }
        if (str2.contains("marker") && str2.contains("poi")) {
            markerOptions.setCollisions(MarkerCollisionItem.POI, MarkerCollisionItem.MARKER);
            return;
        }
        if (str2.contains("marker")) {
            markerOptions.setCollisions(MarkerCollisionItem.MARKER);
        } else if (str2.contains("poi")) {
            markerOptions.setCollisions(MarkerCollisionItem.POI);
        } else {
            markerOptions.setCollisions(MarkerCollisionItem.NONE);
        }
    }

    public final void V(String str, o2 o2Var, Marker marker, l21.d dVar, ImageView imageView, FrameLayout frameLayout, boolean z16) {
        float f16 = o2Var.f342269i;
        float f17 = o2Var.f342270j;
        if (dVar == null || x8.K0(o2Var.f342265e)) {
            S(str, marker, imageView, frameLayout, z16);
        } else {
            S(str, marker, imageView, frameLayout, false);
            zc1.k0.a().postToWorker(new u(this, o2Var, dVar, str, marker, imageView, frameLayout, z16, f16, f17));
        }
    }

    public final void W(String str, Marker marker, FrameLayout frameLayout) {
        Marker marker2;
        m1 m1VarZ = z(str);
        if (marker != null) {
            marker.setMarkerView(frameLayout);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "setMarkerView markerId:%s", str);
        } else {
            if (m1VarZ == null || (marker2 = m1VarZ.f342161c) == null) {
                return;
            }
            if (marker2 != null) {
                marker2.setMarkerView(frameLayout);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "setMarkerView, markerId:%s", str);
        }
    }

    public void X(int i16) {
        this.f342200e.getMap().setMaxZoomLevel(i16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "map_scale setMaxZoomLevel:%d", Integer.valueOf(i16));
    }

    public void Y(int i16) {
        this.f342200e.getMap().setMinZoomLevel(i16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "map_scale setMinZoomLevel:%d", Integer.valueOf(i16));
    }

    public void Z(q2 q2Var) {
        this.I = q2Var;
        SoSoMapView soSoMapView = this.f342200e;
        soSoMapView.getMap().setTencentMapGestureListener(new c(this));
        soSoMapView.getMap().setOnMapCameraChangeListener(new d(this));
    }

    @Override // r51.y2
    public void a(int i16, int i17) {
    }

    public final void a0(Marker marker) {
        if (marker == null) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            marker.showInfoWindow();
        } else {
            x3.h(new c0(this, marker));
        }
    }

    @Override // r51.y2
    public void b(Surface surface) {
    }

    public void b0(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "map:%s show location", this);
        this.X = z16;
        cd1.b bVar = this.Z;
        if (z16) {
            a3 a3Var = this.Y;
            if (a3Var != null && a3Var.f342076e != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppbrandMapLocationPoint", "resumeMapView", null);
                a3Var.f342076e.setVisible(true);
            }
            ((se.e) ((cd1.c) uc.f.a(cd1.c.class))).f("gcj02", bVar, u());
            f3.e(this);
            return;
        }
        a3 a3Var2 = this.Y;
        if (a3Var2 != null && a3Var2.f342076e != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppbrandMapLocationPoint", "pauseMapView", null);
            a3Var2.f342076e.setVisible(false);
        }
        ((se.e) ((cd1.c) uc.f.a(cd1.c.class))).h("gcj02", bVar, u());
        f3.g(this);
    }

    public void c(String str, o2 o2Var, l21.d dVar) {
        String str2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "map:%s _addMarker markerId:%s", this, str);
        if (this.f342197c0.get()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Map.DefaultTencentMapView", "map:%s _addMarker markerId:%s fail", this, str);
            return;
        }
        if (o2Var.f342262b > 0) {
            String str3 = "" + o2Var.f342262b;
            if (this.f342219n0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "cluster item use default style", null);
                return;
            }
            int i16 = o2Var.f342262b;
            if (i16 <= 0 || !this.f342207h0.contains(Integer.valueOf(i16))) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Map.DefaultTencentMapView", "cluster marker not exist, don't add, must remove exist label", null);
                O(str3);
                return;
            } else {
                j(str3, o2Var, dVar);
                str2 = str3;
            }
        } else {
            if (o2Var.f342261a) {
                double d16 = o2Var.f342263c;
                double d17 = o2Var.f342264d;
                if (this.f342200e.getMap() == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Map.DefaultTencentMapView", "addMapMarkerCluster map is null", null);
                } else {
                    if ((this.f342228s == null || this.f342230t == null) ? false : true) {
                        if (!this.f342205g0.contains(str) || x(str) == null) {
                            LatLng latLng = new LatLng(d16, d17);
                            l1 l1Var = new l1(str, latLng);
                            synchronized (this.f342199d0) {
                                this.f342203f0.add(l1Var);
                                this.f342205g0.add(str);
                            }
                            this.f342228s.addItem(l1Var);
                            this.f342228s.cluster();
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "addMapMarkerCluster mClusterItems:%d\uff0c id:%s\uff0c latitude:%f, longitude:%f", Integer.valueOf(this.f342203f0.size()), str, Double.valueOf(latLng.getLatitude()), Double.valueOf(latLng.getLongitude()));
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "cluster item is added!", null);
                        }
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Map.DefaultTencentMapView", "addMapMarkerCluster mClusterManager is not initialize", null);
                    }
                }
                j(str, o2Var, dVar);
            }
            str2 = str;
        }
        m1 m1Var = (m1) ((ConcurrentHashMap) this.U).get(str2);
        if (m1Var == null) {
            m1Var = new m1();
        }
        m1 m1Var2 = m1Var;
        m1Var2.f342155a = o2Var.f342268h;
        m1Var2.f342156b = o2Var;
        r(str2, m1Var2);
        if (!o2Var.f342261a && !TextUtils.isEmpty(str)) {
            MarkerOptions markerOptions = new MarkerOptions();
            markerOptions.position(new LatLng(o2Var.f342263c, o2Var.f342264d));
            if (!x8.K0(null)) {
                markerOptions.title(null);
            }
            if (!x8.K0(o2Var.f342276p)) {
                markerOptions.contentDescription(o2Var.f342276p);
            }
            markerOptions.rotation(o2Var.f342266f);
            markerOptions.alpha(o2Var.f342267g);
            FrameLayout frameLayout = (FrameLayout) ((LayoutInflater) this.f342192a.getSystemService("layout_inflater")).inflate(R.layout.a3o, (ViewGroup) null);
            V(str2, o2Var, null, dVar, (ImageView) frameLayout.findViewById(R.id.jbt), frameLayout, true);
            markerOptions.markerView(frameLayout);
            markerOptions.anchor(o2Var.f342271k, o2Var.f342272l);
            markerOptions.tag(str2);
            markerOptions.infoWindowHideAnimation(new o(this));
            markerOptions.infoWindowShowAnimation(new p(this));
            markerOptions.visible(true);
            markerOptions.zIndex(o2Var.f342273m + 2);
            markerOptions.level(OverlayLevel.OverlayLevelAboveLabels);
            if (!x8.K0(o2Var.f342274n) && !x8.K0(o2Var.f342275o)) {
                markerOptions.indoorInfo(new IndoorInfo(o2Var.f342274n, o2Var.f342275o));
            }
            m2 m2Var = o2Var.f342279s;
            if (m2Var != null) {
                markerOptions.infoWindowOffset(m2Var.f342180p, m2Var.f342181q);
            }
            U(markerOptions, o2Var, false);
            Marker markerAddMarker = this.f342200e.getMap().addMarker(markerOptions);
            m1Var2.f342161c = markerAddMarker;
            markerAddMarker.getZIndex();
            m2 m2Var2 = o2Var.f342279s;
            if (m2Var2 != null && m2Var2.f342178n == 1) {
                a0(m1Var2.f342161c);
            }
        }
        if ((o2Var.f342261a && o2Var.f342262b == -1) || o2Var.f342280t == null) {
            return;
        }
        o(str2, o2Var, m1Var2);
    }

    public void c0(String str, LinkedList linkedList, h2 h2Var) {
        m1 m1VarZ = z(str);
        if (m1VarZ == null || m1VarZ.f342161c == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Map.DefaultTencentMapView", "get marker failed!", null);
            if (h2Var != null) {
                h2Var.a(false);
                return;
            }
            return;
        }
        if (linkedList == null || linkedList.size() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Map.DefaultTencentMapView", "keyFrame is empty, err, return", null);
            if (h2Var != null) {
                h2Var.a(false);
                return;
            }
            return;
        }
        v1 v1Var = (v1) linkedList.get(0);
        v1Var.f342338b = m1VarZ.f342161c.getPosition().getLatitude();
        v1Var.f342337a = m1VarZ.f342161c.getPosition().getLongitude();
        int size = linkedList.size();
        for (int i16 = 1; i16 < size; i16++) {
            v1 v1Var2 = (v1) linkedList.get(i16 - 1);
            v1 v1Var3 = (v1) linkedList.get(i16);
            if (v1Var2.f342341e == 0.0f) {
                v1Var3.f342337a = v1Var2.f342339c;
                v1Var3.f342338b = v1Var2.f342340d;
            } else {
                v1Var3.f342337a = m1VarZ.f342161c.getPosition().getLongitude();
                v1Var3.f342338b = m1VarZ.f342161c.getPosition().getLatitude();
            }
        }
        Marker marker = m1VarZ.f342161c;
        SoSoMapView soSoMapView = this.f342200e;
        ie1.e eVar = new ie1.e(linkedList, marker, soSoMapView);
        eVar.f269478c.addListener(new e0(this, h2Var));
        zc1.k0.b(new f0(this, eVar));
        Marker marker2 = m1VarZ.f342162d;
        if (marker2 != null) {
            zc1.k0.b(new h0(this, new ie1.e(linkedList, marker2, soSoMapView)));
        }
    }

    public final void d(List list, int i16, int i17, int i18, int i19) {
        LatLngBounds.Builder builder = new LatLngBounds.Builder();
        builder.include(list);
        this.H = false;
        this.f342200e.getMap().animateCamera(CameraUpdateFactory.newLatLngBounds(builder.build(), i19, i17, i16, i18));
        this.f342191J = null;
    }

    public boolean d0(int i16, r1 r1Var, l21.d dVar) {
        if (r1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Map.DefaultTencentMapView", "updateGroundOverlay fail, options is null", null);
            return false;
        }
        HashMap map = this.f342221o0;
        if (!map.containsKey("" + i16)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Map.DefaultTencentMapView", "updateGroundOverlay fail, groundOverlay not exist", null);
            return false;
        }
        GroundOverlay groundOverlay = (GroundOverlay) map.get("" + i16);
        if (groundOverlay == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Map.DefaultTencentMapView", "updateGroundOverlay fail, groundOverlay is null", null);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "updateGroundOverlay id:%d", Integer.valueOf(i16));
        if (r1Var.f342308b != null && r1Var.f342309c != null) {
            com.tencent.tencentmap.mapsdk.maps.model.LatLng latLng = new com.tencent.tencentmap.mapsdk.maps.model.LatLng();
            w1 w1Var = r1Var.f342308b;
            latLng.longitude = w1Var.f342355b;
            latLng.latitude = w1Var.f342354a;
            com.tencent.tencentmap.mapsdk.maps.model.LatLng latLng2 = new com.tencent.tencentmap.mapsdk.maps.model.LatLng();
            w1 w1Var2 = r1Var.f342309c;
            latLng2.longitude = w1Var2.f342355b;
            latLng2.latitude = w1Var2.f342354a;
            groundOverlay.setLatLongBounds(new com.tencent.tencentmap.mapsdk.maps.model.LatLngBounds(latLng2, latLng));
        }
        groundOverlay.setAlpha(r1Var.f342310d);
        groundOverlay.setVisibility(r1Var.f342311e);
        groundOverlay.setZindex(r1Var.f342312f);
        if (dVar == null || TextUtils.isEmpty(r1Var.f342307a)) {
            if (dVar == null) {
                return true;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Map.DefaultTencentMapView", "groundOverlay icon path is null", null);
            return false;
        }
        String str = r1Var.f342307a;
        ((xc.b) dVar).c(str, null, new x0(this, str, groundOverlay, i16));
        return true;
    }

    public boolean e(Cluster cluster) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "onClusterClick", null);
        if (this.f342217m0) {
            LinkedList linkedList = new LinkedList();
            Iterator it = cluster.getItems().iterator();
            while (it.hasNext()) {
                linkedList.add(((l1) it.next()).f342153b);
            }
            d(linkedList, 0, 0, 0, 0);
        }
        g2 g2Var = this.f342201e0;
        if (g2Var == null) {
            return true;
        }
        g2Var.b(w(cluster, false));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j(java.lang.String r21, r51.o2 r22, l21.d r23) {
        /*
            Method dump skipped, instructions count: 367
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r51.n1.j(java.lang.String, r51.o2, l21.d):void");
    }

    public boolean k(p1 p1Var, d2 d2Var, l21.d dVar) {
        if (p1Var == null || x8.K0(p1Var.f342287e)) {
            return false;
        }
        Bitmap bitmapB = ((xc.b) dVar).b(p1Var.f342287e, null, null);
        if (bitmapB == null) {
            return false;
        }
        ImageView imageView = new ImageView(this.f342192a);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setImageBitmap(bitmapB);
        int i16 = p1Var.f342283a;
        int i17 = p1Var.f342284b;
        int iC = p1Var.f342286d;
        if (iC == 0) {
            iC = zc1.z.c(bitmapB.getHeight());
        }
        int iC2 = p1Var.f342285c;
        if (iC2 == 0) {
            iC2 = zc1.z.c(bitmapB.getWidth());
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iC2, iC);
        layoutParams.setMargins(i16, i17, 0, 0);
        boolean z16 = p1Var.f342288f;
        String str = p1Var.f342289g;
        imageView.setOnTouchListener(new k(this, z16, imageView));
        imageView.setOnClickListener(new l(this, z16, d2Var, str));
        zc1.k0.b(new m(this, imageView, layoutParams));
        return true;
    }

    public boolean l(q1 q1Var, l21.d dVar) {
        if (q1Var == null || x8.K0(q1Var.f342301c)) {
            return false;
        }
        MarkerOptions markerOptions = new MarkerOptions();
        markerOptions.position(new LatLng(q1Var.f342299a, q1Var.f342300b));
        Bitmap bitmapB = ((xc.b) dVar).b(q1Var.f342301c, null, null);
        if (bitmapB != null && !bitmapB.isRecycled()) {
            markerOptions.icon(new BitmapDescriptor(bitmapB));
        }
        markerOptions.rotation(q1Var.f342302d);
        Marker markerAddMarker = this.f342200e.getMap().addMarker(markerOptions);
        synchronized (this.V) {
            this.V.add(new g1(this, markerAddMarker));
        }
        return true;
    }

    public void m(String str) {
        if (!this.f342234v) {
            ArrayList arrayList = this.N;
            if (!arrayList.contains(str)) {
                arrayList.add(str);
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Map.DefaultTencentMapView", "addCustomLayer, wait map loaded callback", null);
            return;
        }
        CustomLayer customLayerAddCustomLayer = this.f342200e.getMap().addCustomLayer(new CustomLayerOptions().layerId(str));
        if (customLayerAddCustomLayer == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Map.DefaultTencentMapView", "addCustomLayer fail, layerId:%s", str);
            return;
        }
        Map map = this.M;
        CustomLayer customLayer = (CustomLayer) ((ConcurrentHashMap) map).remove(str);
        if (customLayer != null) {
            customLayer.remove();
        }
        ((ConcurrentHashMap) map).put(str, customLayerAddCustomLayer);
    }

    public boolean n(int i16, r1 r1Var, l21.d dVar) {
        if (i16 < 0 || r1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Map.DefaultTencentMapView", "addGroundOverlay fail, id < 0 or options is null", null);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "remove GroundOverlay id:%d, first ,and than add again", Integer.valueOf(i16));
        N(i16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "addGroundOverlay id:%d", Integer.valueOf(i16));
        GroundOverlayOptions groundOverlayOptions = new GroundOverlayOptions();
        if (r1Var.f342308b != null && r1Var.f342309c != null) {
            com.tencent.tencentmap.mapsdk.maps.model.LatLng latLng = new com.tencent.tencentmap.mapsdk.maps.model.LatLng();
            w1 w1Var = r1Var.f342308b;
            latLng.longitude = w1Var.f342355b;
            latLng.latitude = w1Var.f342354a;
            com.tencent.tencentmap.mapsdk.maps.model.LatLng latLng2 = new com.tencent.tencentmap.mapsdk.maps.model.LatLng();
            w1 w1Var2 = r1Var.f342309c;
            latLng2.longitude = w1Var2.f342355b;
            latLng2.latitude = w1Var2.f342354a;
            groundOverlayOptions.latLngBounds(new com.tencent.tencentmap.mapsdk.maps.model.LatLngBounds(latLng2, latLng));
        }
        groundOverlayOptions.alpha(r1Var.f342310d);
        groundOverlayOptions.visible(r1Var.f342311e);
        groundOverlayOptions.zIndex(r1Var.f342312f);
        if (dVar == null || TextUtils.isEmpty(r1Var.f342307a)) {
            if (dVar == null) {
                return true;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Map.DefaultTencentMapView", "groundOverlay icon path is null", null);
            return false;
        }
        String str = r1Var.f342307a;
        ((xc.b) dVar).c(str, null, new w0(this, str, groundOverlayOptions, i16));
        return true;
    }

    public final void o(String str, o2 o2Var, m1 m1Var) {
        ie1.f fVar;
        if (z(str + "#label") != null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Map.DefaultTencentMapView", "addLabelMarker label is exist, label id:%s", str + "#label");
            return;
        }
        if (o2Var == null || o2Var.f342280t == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Map.DefaultTencentMapView", "addLabelMarker labelStyle is null, label id:%s", str + "#label");
            return;
        }
        int i16 = o2Var.f342262b;
        if (i16 > 0 && !this.f342207h0.contains(Integer.valueOf(i16))) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Map.DefaultTencentMapView", "addLabelMarker marker is not exist, don't add, label id:%s", str + "#label");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "addLabelMarker label id:%s, content:%s", str + "#label", o2Var.f342280t.f342243a);
        MarkerOptions markerOptions = new MarkerOptions();
        markerOptions.position(new LatLng(o2Var.f342263c, o2Var.f342264d));
        LinkedList linkedList = g3.f342117a;
        synchronized (linkedList) {
            if (linkedList.size() <= 0) {
                fVar = null;
            } else {
                fVar = (ie1.f) linkedList.removeFirst();
                if (fVar != null && ViewGroup.class.isInstance(fVar.getParent())) {
                    ((ViewGroup) fVar.getParent()).removeView(fVar);
                }
            }
        }
        if (fVar == null) {
            fVar = new ie1.f(this.f342192a);
        }
        fVar.a();
        fVar.setTextColor(o2Var.f342280t.f342244b);
        fVar.setTextSize(o2Var.f342280t.f342245c);
        fVar.setText(o2Var.f342280t.f342243a);
        fVar.setTextPadding(o2Var.f342280t.f342253k);
        fVar.setGravity(o2Var.f342280t.f342252j);
        n2 n2Var = o2Var.f342280t;
        fVar.b(n2Var.f342249g, n2Var.f342250h, n2Var.f342251i, n2Var.f342248f);
        fVar.setX(o2Var.f342280t.f342246d);
        fVar.setY(o2Var.f342280t.f342247e);
        n2 n2Var2 = o2Var.f342280t;
        int i17 = n2Var2.f342255m;
        int i18 = n2Var2.f342254l;
        if (i17 > -1 && i18 > -1) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) fVar.f269482d.getLayoutParams();
            layoutParams.width = i17;
            layoutParams.height = i18;
            fVar.f269482d.setLayoutParams(layoutParams);
            fVar.invalidate();
        }
        fVar.measure(0, 0);
        markerOptions.anchor(fVar.getAnchorX(), fVar.getAnchorY());
        markerOptions.markerView(fVar);
        markerOptions.visible(true);
        markerOptions.tag(str + "#label");
        markerOptions.zIndex(o2Var.f342273m + 3);
        markerOptions.level(OverlayLevel.OverlayLevelAboveLabels);
        if (!x8.K0(o2Var.f342274n) && !x8.K0(o2Var.f342275o)) {
            markerOptions.indoorInfo(new IndoorInfo(o2Var.f342274n, o2Var.f342275o));
        }
        U(markerOptions, o2Var, true);
        if (m1Var == null) {
            m1Var = new m1();
            m1Var.f342156b = o2Var;
        }
        if (TextUtils.isEmpty(o2Var.f342277q) || !o2Var.f342277q.contains("marker")) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "addMarker for label", null);
            m1Var.f342162d = this.f342200e.getMap().addMarker(markerOptions);
        } else {
            Marker marker = m1Var.f342161c;
            if (marker != null) {
                MarkerCollisionRelationUnit markerCollisionRelationUnitAddCollisionUnit = marker.addCollisionUnit(jg5.x.h(markerOptions));
                m1Var.f342164f = markerCollisionRelationUnitAddCollisionUnit;
                Object[] objArr = new Object[1];
                objArr[0] = Boolean.valueOf(markerCollisionRelationUnitAddCollisionUnit != null);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "addCollisionUnit for label result:%b", objArr);
            }
        }
        m1Var.f342155a = o2Var.f342268h;
        r(str + "#label", m1Var);
    }

    @Override // r51.y2
    public void onTouchEvent(MotionEvent motionEvent) {
    }

    public void p(a2 a2Var, l21.d dVar) {
        PolylineOptions polylineOptions = new PolylineOptions();
        ArrayList arrayList = new ArrayList();
        for (w1 w1Var : a2Var.f342057b) {
            arrayList.add(new LatLng(w1Var.f342354a, w1Var.f342355b));
        }
        polylineOptions.addAll(arrayList);
        List list = a2Var.f342070o;
        if (list == null || list.size() <= 0) {
            int i16 = a2Var.f342068m;
            if (i16 != -1) {
                polylineOptions.color(i16);
            } else {
                polylineOptions.color(a2Var.f342058c);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "colorList size:%d ", Integer.valueOf(a2Var.f342070o.size()));
            int size = a2Var.f342070o.size();
            int[] iArr = new int[size];
            int[] iArr2 = new int[size];
            for (int i17 = 0; i17 < size; i17++) {
                iArr[i17] = ((Integer) a2Var.f342070o.get(i17)).intValue();
                iArr2[i17] = i17;
            }
            polylineOptions.colors(iArr, iArr2);
        }
        polylineOptions.setEnableGradient(a2Var.f342072q);
        polylineOptions.width(a2Var.f342059d);
        polylineOptions.setDottedLine(a2Var.f342060e);
        polylineOptions.edgeColor(a2Var.f342061f);
        polylineOptions.edgeWidth(a2Var.f342062g);
        if (a2Var.f342063h) {
            boolean zIsEmpty = TextUtils.isEmpty(a2Var.f342065j);
            Context context = this.f342192a;
            if (zIsEmpty) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "arrowIconPath:%s", a2Var.f342064i);
                Bitmap bitmapB = ((xc.b) dVar).b(a2Var.f342064i, null, null);
                polylineOptions.arrowTexture(new BitmapDescriptor(bitmapB));
                if (bitmapB == null) {
                    Resources resources = context.getResources();
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList2.add(Integer.valueOf(R.drawable.bvf));
                    arrayList2.add(resources);
                    Object obj = new Object();
                    Collections.reverse(arrayList2);
                    ie0.a.d(obj, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/jsapi/map/mapsdk/DefaultTencentMapView", "addLine", "(Lcom/tencent/mm/plugin/appbrand/jsapi/map/mapsdk/IMapView$LineOptions;Lcom/tencent/mm/plugin/appbrand/customize/IImageLoader;)V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
                    Bitmap bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList2.get(0), ((Integer) arrayList2.get(1)).intValue());
                    ie0.a.e(obj, bitmapDecodeResource, "com/tencent/mm/plugin/appbrand/jsapi/map/mapsdk/DefaultTencentMapView", "addLine", "(Lcom/tencent/mm/plugin/appbrand/jsapi/map/mapsdk/IMapView$LineOptions;Lcom/tencent/mm/plugin/appbrand/customize/IImageLoader;)V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
                    polylineOptions.arrowTexture(new BitmapDescriptor(bitmapDecodeResource));
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "reviseArrowIconPath:%s", a2Var.f342065j);
                Bitmap bitmapB2 = ((xc.b) dVar).b(a2Var.f342065j, null, null);
                polylineOptions.reviseArrowTexture(new BitmapDescriptor(bitmapB2));
                if (bitmapB2 == null) {
                    Resources resources2 = context.getResources();
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList3.add(Integer.valueOf(R.drawable.bvg));
                    arrayList3.add(resources2);
                    Object obj2 = new Object();
                    Collections.reverse(arrayList3);
                    ie0.a.d(obj2, arrayList3.toArray(), "com/tencent/mm/plugin/appbrand/jsapi/map/mapsdk/DefaultTencentMapView", "addLine", "(Lcom/tencent/mm/plugin/appbrand/jsapi/map/mapsdk/IMapView$LineOptions;Lcom/tencent/mm/plugin/appbrand/customize/IImageLoader;)V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
                    Bitmap bitmapDecodeResource2 = BitmapFactory.decodeResource((Resources) arrayList3.get(0), ((Integer) arrayList3.get(1)).intValue());
                    ie0.a.e(obj2, bitmapDecodeResource2, "com/tencent/mm/plugin/appbrand/jsapi/map/mapsdk/DefaultTencentMapView", "addLine", "(Lcom/tencent/mm/plugin/appbrand/jsapi/map/mapsdk/IMapView$LineOptions;Lcom/tencent/mm/plugin/appbrand/customize/IImageLoader;)V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
                    polylineOptions.reviseArrowTexture(new BitmapDescriptor(bitmapDecodeResource2));
                }
            }
        }
        polylineOptions.zIndex(1.0f);
        if (!x8.K0(a2Var.f342066k) && !x8.K0(a2Var.f342067l)) {
            polylineOptions.indoorInfo(new IndoorInfo(a2Var.f342066k, a2Var.f342067l));
        }
        polylineOptions.arrowGap(a2Var.f342069n);
        int iY = y(a2Var.f342071p);
        if (iY >= 0) {
            polylineOptions.level(iY);
        } else {
            polylineOptions.level(OverlayLevel.OverlayLevelAboveRoads);
        }
        polylineOptions.lineCap(true);
        polylineOptions.setTextStyle(a2Var.f342073r);
        polylineOptions.setSegmentTexts(a2Var.f342074s);
        Polyline polylineAddPolyline = this.f342200e.getMap().addPolyline(polylineOptions);
        if (polylineAddPolyline == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Map.DefaultTencentMapView", "polyline is null, return", null);
            return;
        }
        String str = x8.K0(a2Var.f342056a) ? a2Var.hashCode() + "" : a2Var.f342056a;
        Map map = this.S;
        String string = a2Var.toString();
        if (str != null) {
            string = str;
        }
        ((ConcurrentHashMap) map).put(string, polylineAddPolyline);
        ((ConcurrentHashMap) this.T).put(polylineAddPolyline.getId(), str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "add polyline innerId:%s, outerId:%s", polylineAddPolyline.getId(), str);
    }

    public boolean q(int i16, w1 w1Var, w1 w1Var2, w1 w1Var3, float f16, float f17, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "addMapArc id:%d", Integer.valueOf(i16));
        HashMap map = this.f342225q0;
        if (map.containsKey("" + i16)) {
            ((Arc) map.remove("" + i16)).remove();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "removeMapArc success id:%d first and add again", Integer.valueOf(i16));
        }
        ArcOptions arcOptions = new ArcOptions();
        com.tencent.tencentmap.mapsdk.maps.model.LatLng latLng = new com.tencent.tencentmap.mapsdk.maps.model.LatLng();
        latLng.latitude = w1Var.f342354a;
        latLng.longitude = w1Var.f342355b;
        com.tencent.tencentmap.mapsdk.maps.model.LatLng latLng2 = new com.tencent.tencentmap.mapsdk.maps.model.LatLng();
        latLng2.latitude = w1Var2.f342354a;
        latLng2.longitude = w1Var2.f342355b;
        if (w1Var3 != null) {
            com.tencent.tencentmap.mapsdk.maps.model.LatLng latLng3 = new com.tencent.tencentmap.mapsdk.maps.model.LatLng();
            latLng3.latitude = w1Var3.f342354a;
            latLng3.longitude = w1Var3.f342355b;
            arcOptions.pass(latLng3);
        }
        arcOptions.points(latLng, latLng2);
        arcOptions.angle(f16);
        arcOptions.width(f17);
        arcOptions.color(i17);
        Arc arcAddArc = this.f342200e.getMap().addArc(arcOptions);
        if (arcAddArc == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "addMapArc fail, id:%d", Integer.valueOf(i16));
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "addMapArc success, id:%d", Integer.valueOf(i16));
        map.put("" + i16, arcAddArc);
        return true;
    }

    public void r(String str, m1 m1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "map:%s addMarker markerId:%s", this, str);
        ((ConcurrentHashMap) this.U).put(str, m1Var);
    }

    public boolean s(v2 v2Var) {
        PolygonOptions polygonOptions = new PolygonOptions();
        ArrayList arrayList = new ArrayList();
        for (w1 w1Var : v2Var.f342343a) {
            arrayList.add(new LatLng(w1Var.f342354a, w1Var.f342355b));
        }
        polygonOptions.addAll(arrayList);
        polygonOptions.fillColor(v2Var.f342344b);
        polygonOptions.strokeColor(v2Var.f342346d);
        polygonOptions.strokeWidth(v2Var.f342345c);
        polygonOptions.zIndex(v2Var.f342347e);
        int iY = y(v2Var.f342348f);
        if (iY >= 0) {
            polygonOptions.level(iY);
        }
        int[] iArr = v2Var.f342349g;
        if (iArr != null && iArr.length >= 2 && (iArr[0] > 0 || iArr[1] > 0)) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(iArr[0]));
            arrayList2.add(Integer.valueOf(iArr[1]));
            polygonOptions.pattern(arrayList2);
        }
        Polygon polygonAddPolygon = this.f342200e.getMap().addPolygon(polygonOptions);
        synchronized (this.W) {
            this.W.add(polygonAddPolygon);
        }
        return true;
    }

    public final void t(float f16, float f17, Bitmap bitmap, ImageView imageView) {
        if (imageView == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Map.DefaultTencentMapView", "markerIcon is null, err", null);
            return;
        }
        if (f16 == 0.0f || f17 == 0.0f) {
            f16 = zc1.z.c(bitmap.getWidth());
            f17 = zc1.z.c(bitmap.getHeight());
        }
        if (f16 <= 0.0f || f17 <= 0.0f || (f16 == bitmap.getWidth() && f17 == bitmap.getHeight())) {
            imageView.setImageBitmap(bitmap);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            return;
        }
        Matrix matrix = new Matrix();
        matrix.postScale(f16 / bitmap.getWidth(), f17 / bitmap.getHeight());
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        je0.a aVar = new je0.a();
        ThreadLocal threadLocal = je0.c.f279565a;
        aVar.c(Boolean.TRUE);
        aVar.c(matrix);
        aVar.c(Integer.valueOf(height));
        aVar.c(Integer.valueOf(width));
        aVar.c(0);
        aVar.c(0);
        aVar.c(bitmap);
        Object obj = new Object();
        ie0.a.d(obj, aVar.b(), "com/tencent/mm/plugin/appbrand/jsapi/map/mapsdk/DefaultTencentMapView", "attachMarkerIcon", "(FFLandroid/graphics/Bitmap;Landroid/widget/ImageView;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) aVar.a(0), ((Integer) aVar.a(1)).intValue(), ((Integer) aVar.a(2)).intValue(), ((Integer) aVar.a(3)).intValue(), ((Integer) aVar.a(4)).intValue(), (Matrix) aVar.a(5), ((Boolean) aVar.a(6)).booleanValue());
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/appbrand/jsapi/map/mapsdk/DefaultTencentMapView", "attachMarkerIcon", "(FFLandroid/graphics/Bitmap;Landroid/widget/ImageView;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
        imageView.setImageBitmap(bitmapCreateBitmap);
    }

    public String toString() {
        return "DefaultTencentMapView{mapId=" + this.f342194b + '}';
    }

    public final Bundle u() {
        Bundle bundle = new Bundle();
        if (!f342190z0.equals(this.f342214l)) {
            String string = bundle.getString("smallAppKey");
            boolean z16 = x8.f182599a;
            if (string == null) {
                string = "";
            }
            bundle.putString("smallAppKey", string + this.f342214l + "#" + this.f342216m + ";");
        }
        return bundle;
    }

    public TencentMapOptions v(Map map) {
        TencentMapOptions tencentMapOptions = new TencentMapOptions();
        if (map == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Map.DefaultTencentMapView", "params is null, return", null);
            return tencentMapOptions;
        }
        String strE = c3.e(map, "theme", "normal");
        this.f342220o = strE.equals("handDraw");
        int iD = c3.d(map, "mapType", 1);
        this.f342212k = iD;
        tencentMapOptions.setMapType(iD);
        this.f342214l = c3.e(map, "subKey", "");
        this.f342216m = c3.e(map, "subId", "");
        this.f342222p = c3.d(map, "enableDarkMode", 0) == 1;
        boolean z16 = map.containsKey("enableMSAA") && ((Boolean) map.get("enableMSAA")).booleanValue();
        tencentMapOptions.setEnableMSAA(z16);
        if (x8.K0(this.f342214l)) {
            this.f342214l = f342190z0;
            this.f342216m = "";
        } else {
            this.f342222p = false;
        }
        tencentMapOptions.setSubInfo(this.f342214l, this.f342216m);
        this.f342218n = c3.d(map, "styleId", 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "[createTencentMapOptions]theme:%s isHandDraw:%b, mapType:%d, subId:%s, subKey:%s, styleId:%d enableDarkmode:%b", strE, Boolean.valueOf(this.f342220o), Integer.valueOf(this.f342212k), this.f342216m, this.f342214l, Integer.valueOf(this.f342218n), Boolean.valueOf(this.f342222p));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "enableMSAA:%b", Boolean.valueOf(z16));
        return tencentMapOptions;
    }

    public final JSONObject w(Cluster cluster, boolean z16) throws JSONException {
        int andIncrement;
        try {
            if (z16) {
                andIncrement = this.f342209i0.getAndIncrement();
                this.f342207h0.add(Integer.valueOf(andIncrement));
                this.f342211j0.put(Integer.valueOf(andIncrement), cluster);
                Iterator it = cluster.getItems().iterator();
                while (it.hasNext()) {
                    ((l1) it.next()).f342154c = andIncrement;
                }
            } else {
                Iterator it5 = cluster.getItems().iterator();
                andIncrement = it5.hasNext() ? ((l1) it5.next()).f342154c : 0;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clusterId", andIncrement);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("latitude", cluster.getPosition().getLatitude());
            jSONObject2.put("longitude", cluster.getPosition().getLongitude());
            jSONObject.put("center", jSONObject2);
            JSONArray jSONArray = new JSONArray();
            Iterator it6 = cluster.getItems().iterator();
            while (it6.hasNext()) {
                jSONArray.put(((l1) it6.next()).f342152a);
            }
            jSONObject.put("markerIds", jSONArray);
            return jSONObject;
        } catch (JSONException | Exception unused) {
            return null;
        }
    }

    public final l1 x(String str) {
        synchronized (this.f342199d0) {
            Iterator it = this.f342203f0.iterator();
            while (it.hasNext()) {
                l1 l1Var = (l1) it.next();
                if (str.contains(l1Var.f342152a)) {
                    return l1Var;
                }
            }
            return null;
        }
    }

    public final int y(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (str.equals("abovelabels")) {
            return OverlayLevel.OverlayLevelAboveLabels;
        }
        if (str.equals("abovebuildings")) {
            return OverlayLevel.OverlayLevelAboveBuildings;
        }
        if (str.equals("aboveroads")) {
            return OverlayLevel.OverlayLevelAboveRoads;
        }
        return -1;
    }

    public m1 z(String str) {
        return (m1) ((ConcurrentHashMap) this.U).get(str);
    }
}
