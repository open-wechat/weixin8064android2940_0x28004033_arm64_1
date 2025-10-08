package com.tencent.mapsdk.vector;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.location.Location;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.map.lib.models.AnnocationText;
import com.tencent.map.lib.models.AnnocationTextResult;
import com.tencent.map.lib.models.GeoPoint;
import com.tencent.map.lib.models.IndoorCellInfo;
import com.tencent.map.lib.models.MaskLayer;
import com.tencent.map.lib.models.PolygonInfo;
import com.tencent.map.sdk.comps.vis.VisualLayer;
import com.tencent.map.sdk.comps.vis.VisualLayerOptions;
import com.tencent.map.sdk.utilities.visualization.aggregation.AggregationOverlayProvider;
import com.tencent.map.sdk.utilities.visualization.glmodel.GLModelOverlayProvider;
import com.tencent.map.sdk.utilities.visualization.heatmap.GradientVectorOverlayProvider;
import com.tencent.map.sdk.utilities.visualization.od.ArcLineOverlayProvider;
import com.tencent.map.sdk.utilities.visualization.scatterplot.BitmapScatterPlotOverlayProvider;
import com.tencent.map.sdk.utilities.visualization.scatterplot.DotScatterPlotOverlayProvider;
import com.tencent.map.sdk.utilities.visualization.trails.TrailOverlayProvider;
import com.tencent.map.tools.CallbackRunnable;
import com.tencent.map.tools.net.NetManager;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.engine.jni.models.TappedElement;
import com.tencent.mapsdk.internal.aa;
import com.tencent.mapsdk.internal.ab;
import com.tencent.mapsdk.internal.ad;
import com.tencent.mapsdk.internal.ad.AnonymousClass1;
import com.tencent.mapsdk.internal.ad.AnonymousClass4;
import com.tencent.mapsdk.internal.ad.AnonymousClass5;
import com.tencent.mapsdk.internal.ae;
import com.tencent.mapsdk.internal.af;
import com.tencent.mapsdk.internal.ai;
import com.tencent.mapsdk.internal.an;
import com.tencent.mapsdk.internal.ar;
import com.tencent.mapsdk.internal.av;
import com.tencent.mapsdk.internal.aw;
import com.tencent.mapsdk.internal.az;
import com.tencent.mapsdk.internal.ba;
import com.tencent.mapsdk.internal.bd;
import com.tencent.mapsdk.internal.bf;
import com.tencent.mapsdk.internal.bf.AnonymousClass2;
import com.tencent.mapsdk.internal.bg;
import com.tencent.mapsdk.internal.bh;
import com.tencent.mapsdk.internal.bi;
import com.tencent.mapsdk.internal.bj;
import com.tencent.mapsdk.internal.bk;
import com.tencent.mapsdk.internal.bl;
import com.tencent.mapsdk.internal.bu;
import com.tencent.mapsdk.internal.ee;
import com.tencent.mapsdk.internal.eq;
import com.tencent.mapsdk.internal.ev;
import com.tencent.mapsdk.internal.ey;
import com.tencent.mapsdk.internal.ez;
import com.tencent.mapsdk.internal.fa;
import com.tencent.mapsdk.internal.fb;
import com.tencent.mapsdk.internal.fe;
import com.tencent.mapsdk.internal.fg;
import com.tencent.mapsdk.internal.fi;
import com.tencent.mapsdk.internal.fj;
import com.tencent.mapsdk.internal.fk;
import com.tencent.mapsdk.internal.fl;
import com.tencent.mapsdk.internal.fm;
import com.tencent.mapsdk.internal.fo;
import com.tencent.mapsdk.internal.fp;
import com.tencent.mapsdk.internal.fq;
import com.tencent.mapsdk.internal.fr;
import com.tencent.mapsdk.internal.hg;
import com.tencent.mapsdk.internal.hl;
import com.tencent.mapsdk.internal.hr;
import com.tencent.mapsdk.internal.hs;
import com.tencent.mapsdk.internal.ik;
import com.tencent.mapsdk.internal.it;
import com.tencent.mapsdk.internal.iw;
import com.tencent.mapsdk.internal.jg;
import com.tencent.mapsdk.internal.jk;
import com.tencent.mapsdk.internal.jm;
import com.tencent.mapsdk.internal.ko;
import com.tencent.mapsdk.internal.ks;
import com.tencent.mapsdk.internal.kx;
import com.tencent.mapsdk.internal.la;
import com.tencent.mapsdk.internal.lb;
import com.tencent.mapsdk.internal.mo;
import com.tencent.mapsdk.internal.mz;
import com.tencent.mapsdk.internal.nd;
import com.tencent.mapsdk.internal.ne;
import com.tencent.mapsdk.internal.ne.c;
import com.tencent.mapsdk.internal.ne.d;
import com.tencent.mapsdk.internal.nk;
import com.tencent.mapsdk.internal.nl;
import com.tencent.mapsdk.internal.nn;
import com.tencent.mapsdk.internal.np;
import com.tencent.mapsdk.internal.nr;
import com.tencent.mapsdk.internal.ns;
import com.tencent.mapsdk.internal.nv;
import com.tencent.mapsdk.internal.nw;
import com.tencent.mapsdk.internal.ny;
import com.tencent.mapsdk.internal.oc;
import com.tencent.mapsdk.internal.of;
import com.tencent.mapsdk.internal.oh;
import com.tencent.mapsdk.internal.oi;
import com.tencent.mapsdk.internal.ok;
import com.tencent.mapsdk.internal.oq;
import com.tencent.mapsdk.internal.ox;
import com.tencent.mapsdk.internal.oz;
import com.tencent.mapsdk.internal.pb;
import com.tencent.mapsdk.internal.ph;
import com.tencent.mapsdk.internal.pl;
import com.tencent.mapsdk.internal.pq;
import com.tencent.mapsdk.internal.pw;
import com.tencent.mapsdk.internal.px;
import com.tencent.mapsdk.internal.py;
import com.tencent.mapsdk.internal.qa;
import com.tencent.mapsdk.internal.qj;
import com.tencent.mapsdk.internal.qm;
import com.tencent.mapsdk.internal.qr;
import com.tencent.mapsdk.internal.rt;
import com.tencent.mapsdk.internal.rw;
import com.tencent.mapsdk.internal.sj;
import com.tencent.mapsdk.internal.sl;
import com.tencent.mapsdk.internal.sm;
import com.tencent.mapsdk.internal.tf;
import com.tencent.mapsdk.internal.tk;
import com.tencent.mapsdk.internal.tk.AnonymousClass100;
import com.tencent.mapsdk.internal.tk.AnonymousClass102;
import com.tencent.mapsdk.internal.tk.AnonymousClass109;
import com.tencent.mapsdk.internal.tk.AnonymousClass110;
import com.tencent.mapsdk.internal.tk.AnonymousClass111;
import com.tencent.mapsdk.internal.tk.AnonymousClass115;
import com.tencent.mapsdk.internal.tk.AnonymousClass154;
import com.tencent.mapsdk.internal.tk.AnonymousClass160;
import com.tencent.mapsdk.internal.tk.AnonymousClass161;
import com.tencent.mapsdk.internal.tk.AnonymousClass164;
import com.tencent.mapsdk.internal.tk.AnonymousClass165;
import com.tencent.mapsdk.internal.tk.AnonymousClass166;
import com.tencent.mapsdk.internal.tk.AnonymousClass167;
import com.tencent.mapsdk.internal.tk.AnonymousClass168;
import com.tencent.mapsdk.internal.tk.AnonymousClass169;
import com.tencent.mapsdk.internal.tk.AnonymousClass170;
import com.tencent.mapsdk.internal.tk.AnonymousClass171;
import com.tencent.mapsdk.internal.tk.AnonymousClass172;
import com.tencent.mapsdk.internal.tk.AnonymousClass177;
import com.tencent.mapsdk.internal.tk.AnonymousClass178;
import com.tencent.mapsdk.internal.tk.AnonymousClass2;
import com.tencent.mapsdk.internal.tk.AnonymousClass27;
import com.tencent.mapsdk.internal.tk.AnonymousClass29;
import com.tencent.mapsdk.internal.tk.AnonymousClass33;
import com.tencent.mapsdk.internal.tk.AnonymousClass34;
import com.tencent.mapsdk.internal.tk.AnonymousClass45;
import com.tencent.mapsdk.internal.tk.AnonymousClass50;
import com.tencent.mapsdk.internal.tk.AnonymousClass51;
import com.tencent.mapsdk.internal.tk.AnonymousClass6;
import com.tencent.mapsdk.internal.tk.AnonymousClass63;
import com.tencent.mapsdk.internal.tr;
import com.tencent.mapsdk.internal.ty;
import com.tencent.mapsdk.internal.tz;
import com.tencent.mapsdk.internal.v;
import com.tencent.mapsdk.internal.w;
import com.tencent.mapsdk.internal.x;
import com.tencent.tencentmap.mapsdk.maps.CameraUpdate;
import com.tencent.tencentmap.mapsdk.maps.CameraUpdateFactory;
import com.tencent.tencentmap.mapsdk.maps.CustomLocationProvider;
import com.tencent.tencentmap.mapsdk.maps.CustomRender;
import com.tencent.tencentmap.mapsdk.maps.LocationSource;
import com.tencent.tencentmap.mapsdk.maps.MapParamConstants;
import com.tencent.tencentmap.mapsdk.maps.Projection;
import com.tencent.tencentmap.mapsdk.maps.TencentMap;
import com.tencent.tencentmap.mapsdk.maps.TencentMapContext;
import com.tencent.tencentmap.mapsdk.maps.TencentMapOptions;
import com.tencent.tencentmap.mapsdk.maps.UiSettings;
import com.tencent.tencentmap.mapsdk.maps.VisualSettings;
import com.tencent.tencentmap.mapsdk.maps.internal.TencentMapPro;
import com.tencent.tencentmap.mapsdk.maps.model.AoiLayer;
import com.tencent.tencentmap.mapsdk.maps.model.AoiLayerOptions;
import com.tencent.tencentmap.mapsdk.maps.model.Arc;
import com.tencent.tencentmap.mapsdk.maps.model.ArcOptions;
import com.tencent.tencentmap.mapsdk.maps.model.BitmapDescriptor;
import com.tencent.tencentmap.mapsdk.maps.model.CameraPosition;
import com.tencent.tencentmap.mapsdk.maps.model.Circle;
import com.tencent.tencentmap.mapsdk.maps.model.CircleOptions;
import com.tencent.tencentmap.mapsdk.maps.model.CustomLayer;
import com.tencent.tencentmap.mapsdk.maps.model.CustomLayerOptions;
import com.tencent.tencentmap.mapsdk.maps.model.GeometryConstants;
import com.tencent.tencentmap.mapsdk.maps.model.GroundOverlay;
import com.tencent.tencentmap.mapsdk.maps.model.GroundOverlayOptions;
import com.tencent.tencentmap.mapsdk.maps.model.IOverlay;
import com.tencent.tencentmap.mapsdk.maps.model.IndoorBuilding;
import com.tencent.tencentmap.mapsdk.maps.model.Language;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;
import com.tencent.tencentmap.mapsdk.maps.model.LatLngBounds;
import com.tencent.tencentmap.mapsdk.maps.model.LocationCompass;
import com.tencent.tencentmap.mapsdk.maps.model.LocationNavigationGravityline;
import com.tencent.tencentmap.mapsdk.maps.model.LocationRegion;
import com.tencent.tencentmap.mapsdk.maps.model.MapFontSize;
import com.tencent.tencentmap.mapsdk.maps.model.MapPoi;
import com.tencent.tencentmap.mapsdk.maps.model.MapRouteSection;
import com.tencent.tencentmap.mapsdk.maps.model.Marker;
import com.tencent.tencentmap.mapsdk.maps.model.MarkerOptions;
import com.tencent.tencentmap.mapsdk.maps.model.MyLocationConfig;
import com.tencent.tencentmap.mapsdk.maps.model.MyLocationStyle;
import com.tencent.tencentmap.mapsdk.maps.model.OverSeaTileProvider;
import com.tencent.tencentmap.mapsdk.maps.model.Polygon;
import com.tencent.tencentmap.mapsdk.maps.model.PolygonOptions;
import com.tencent.tencentmap.mapsdk.maps.model.Polyline;
import com.tencent.tencentmap.mapsdk.maps.model.PolylineOptions;
import com.tencent.tencentmap.mapsdk.maps.model.RestrictBoundsFitMode;
import com.tencent.tencentmap.mapsdk.maps.model.SubPoi;
import com.tencent.tencentmap.mapsdk.maps.model.TencentMapGestureListener;
import com.tencent.tencentmap.mapsdk.maps.model.TileOverlay;
import com.tencent.tencentmap.mapsdk.maps.model.TileOverlayOptions;
import com.tencent.tencentmap.mapsdk.maps.model.VectorHeatOverlay;
import com.tencent.tencentmap.mapsdk.maps.model.VectorHeatOverlayOptions;
import com.tencent.tencentmap.mapsdk.maps.model.VectorOverlay;
import com.tencent.tencentmap.mapsdk.maps.model.VectorOverlayProvider;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public class VectorMap extends bl {
    private static final int A = 2;
    private static final int B = 3;

    /* renamed from: a */
    public static final int f33908a = 0;

    /* renamed from: b */
    public static final int f33909b = 1;

    /* renamed from: c */
    public static final int f33910c = 2;

    /* renamed from: d */
    public static final int f33911d = 3;

    /* renamed from: e */
    public static final int f33912e = 4;

    /* renamed from: f */
    public static final int f33913f = 5;

    /* renamed from: g */
    public static final int f33914g = 11;

    /* renamed from: h */
    public static final int f33915h = 15;

    /* renamed from: i */
    public static final int f33916i = 18;

    /* renamed from: j */
    public static final float f33917j = MapParamConstants.MAX_SKEW_ANGLE;

    /* renamed from: k */
    public static final int f33918k = 0;

    /* renamed from: l */
    public static final int f33919l = 1;

    /* renamed from: m */
    public static final int f33920m = 2;

    /* renamed from: v */
    public static final int f33921v = 0;

    /* renamed from: w */
    public static final int f33922w = 1;

    /* renamed from: x */
    public static final int f33923x = 2;

    /* renamed from: y */
    public static final int f33924y = 3;

    /* renamed from: z */
    private static final int f33925z = 1;
    private ab F;

    /* renamed from: J */
    private UiSettings f33926J;
    private boolean K;
    private TencentMapPro L;
    private final tz M;
    private float N;

    /* renamed from: o */
    public final ne f33928o;

    /* renamed from: q */
    public bg f33930q;

    /* renamed from: t */
    public py f33933t;

    /* renamed from: n */
    public boolean f33927n = false;

    /* renamed from: p */
    public boolean f33929p = true;

    /* renamed from: r */
    public qa f33931r = null;

    /* renamed from: s */
    public bf f33932s = null;
    private MyLocationConfig C = null;
    private af D = null;
    private Projection E = null;
    private ae G = null;
    private boolean H = false;
    private boolean I = false;

    /* renamed from: u */
    public final Map<qa.b, Boolean> f33934u = new ConcurrentHashMap();
    private GeoPoint O = new GeoPoint();
    private int P = 0;

    /* renamed from: com.tencent.mapsdk.vector.VectorMap$1 */
    public class AnonymousClass1 implements bk.a {
        public AnonymousClass1() {
        }

        @Override // com.tencent.mapsdk.internal.bk.a
        public final void a() {
            VectorMap.this.aw();
            if (VectorMap.this.C.isMyLocationEnabled()) {
                VectorMap.this.setMyLocationEnabled(true);
            }
            Location myLocation = VectorMap.this.getMyLocation();
            if (myLocation != null) {
                VectorMap.this.animateCamera(CameraUpdateFactory.newLatLng(new LatLng(myLocation.getLatitude(), myLocation.getLongitude())));
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.vector.VectorMap$2 */
    public class AnonymousClass2 implements Runnable {
        public AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            VectorMap.this.f33928o.a(true, false);
        }
    }

    public VectorMap(ne neVar) {
        this.f33928o = neVar;
        this.M = (tz) neVar.f30438c;
    }

    private static int A() {
        return 20;
    }

    private String B() {
        return this.f33928o.M();
    }

    private String[] C() {
        ne neVar = this.f33928o;
        Rect rectQ = neVar.f31949k.q();
        Point[] pointArr = {new Point(rectQ.centerX(), rectQ.centerY()), new Point(rectQ.left, rectQ.top), new Point(rectQ.left, rectQ.bottom), new Point(rectQ.right, rectQ.top), new Point(rectQ.right, rectQ.bottom)};
        HashSet hashSet = new HashSet();
        for (int i16 = 0; i16 < 5; i16++) {
            Point point = pointArr[i16];
            String strA = neVar.a(new GeoPoint(point.y, point.x));
            if (!hr.a(strA)) {
                hashSet.add(strA);
            }
        }
        return (String[]) hashSet.toArray(new String[0]);
    }

    private Rect D() {
        return this.f33928o.f31949k.q();
    }

    private Rect E() {
        return this.f33928o.f31949k.r();
    }

    private int F() {
        return this.f33928o.f31949k.A.f33825b.f33860m;
    }

    private GeoPoint G() {
        return this.f33928o.f31949k.s();
    }

    private GeoPoint H() {
        return this.f33928o.f31949k.t();
    }

    private boolean I() {
        return this.f33928o.f31957s;
    }

    private static void J() {
    }

    private boolean K() {
        return this.f33928o.f31958t;
    }

    private boolean L() {
        ne neVar = this.f33928o;
        tk tkVar = neVar.f31947i;
        return tkVar != null && ((Integer) tkVar.a((CallbackRunnable<tk.AnonymousClass161>) tkVar.new AnonymousClass161(neVar.M()), (tk.AnonymousClass161) 0)).intValue() == 1;
    }

    private static boolean M() {
        return true;
    }

    private float N() {
        return this.f33928o.f31949k.A.f33825b.a();
    }

    private void O() {
        this.f33928o.f31949k.a((Runnable) null);
    }

    private void P() {
        this.f33928o.f31949k.b((Runnable) null);
    }

    private void Q() {
        this.f33928o.f31949k.p();
    }

    private boolean R() {
        return this.f33928o.f31949k.k();
    }

    private void S() {
        ad adVar = this.f33928o.f31949k;
        adVar.o();
        adVar.j();
    }

    private void T() {
        ad adVar = this.f33928o.f31949k;
        adVar.o();
        adVar.a(adVar.h(), MapParamConstants.MAX_SKEW_ANGLE, true);
    }

    private void U() {
        ad adVar = this.f33928o.f31949k;
        adVar.o();
        adVar.f30256o.e();
        adVar.a(0.0d, 0.0d);
    }

    private void V() {
        ad adVar = this.f33928o.f31949k;
        adVar.o();
        adVar.f30256o.e();
        adVar.a(adVar.h(), MapParamConstants.MAX_SKEW_ANGLE);
    }

    private void W() {
        tk tkVar = this.f33928o.f31947i;
        if (tkVar != null) {
            tkVar.c();
        }
    }

    private void X() {
        tk tkVar = this.f33928o.f31947i;
        if (tkVar != null) {
            tkVar.f();
        }
    }

    private void Y() {
        tk tkVar = this.f33928o.f31947i;
        if (tkVar != null) {
            tkVar.d();
        }
    }

    private void Z() {
        this.f33928o.f31960v.a();
    }

    private void aA() {
        this.f33927n = true;
    }

    private ArrayList<MapPoi> aB() {
        ne neVar = this.f33928o;
        if (neVar == null) {
            return null;
        }
        return neVar.Q();
    }

    private String aC() {
        tk tkVar;
        ne neVar = this.f33928o;
        if (neVar == null || (tkVar = neVar.f31947i) == null) {
            return null;
        }
        return (String) tkVar.a(tkVar.new AnonymousClass51(), (tk.AnonymousClass51) null);
    }

    private String aD() {
        tk tkVar;
        ne neVar = this.f33928o;
        if (neVar == null || (tkVar = neVar.f31947i) == null) {
            return null;
        }
        return tkVar.a();
    }

    private ne aE() {
        return this.f33928o;
    }

    private bg aF() {
        return this.f33930q;
    }

    private void aG() {
        bf bfVar = this.f33932s;
        if (bfVar != null) {
            bfVar.f30324d = false;
            bfVar.a();
            Circle circle = bfVar.f30325e;
            if (circle != null) {
                circle.remove();
                bfVar.f30325e = null;
            }
            LocationSource locationSource = bfVar.f30322b;
            if (locationSource != null) {
                locationSource.deactivate();
                bfVar.f30322b = null;
            }
            LocationRegion.LocationRegionChangedListener regionChangedListener = NetManager.getInstance().getRegionChangedListener();
            if (regionChangedListener != null) {
                Iterator<WeakReference<LocationRegion.LocationRegionChangedListener>> it = bfVar.f30328h.iterator();
                while (it.hasNext()) {
                    if (it.next().get() != regionChangedListener) {
                        it.remove();
                    }
                }
            }
            this.f33932s = null;
        }
        bg bgVar = this.f33930q;
        if (bgVar != null) {
            if (bgVar.f30343b != null) {
                ((VectorMap) bgVar.f30343b.e_).b(bgVar.f30352k);
                bgVar.f30343b.l();
                bgVar.f30343b = null;
            }
            if (bgVar.f30344c != null) {
                bgVar.f30344c = null;
            }
            hl.a aVar = hl.f31209b;
            if (aVar != null) {
                aVar.c();
            }
            this.f33930q = null;
        }
    }

    private void aH() {
        ae aeVar = this.G;
        if (aeVar != null) {
            if (aeVar.f30295a != null) {
                aeVar.f30295a = null;
            }
            this.G = null;
        }
        ab abVar = this.F;
        if (abVar != null) {
            if (abVar.f30207b != null) {
                abVar.f30207b = null;
            }
            this.F = null;
        }
        if (this.E != null) {
            this.E = null;
        }
        af afVar = this.D;
        if (afVar != null) {
            if (afVar.f30296a != null) {
                afVar.f30296a = null;
            }
            this.D = null;
        }
    }

    private long aa() {
        return this.f33928o.f31949k.f30256o.c();
    }

    private void ab() {
        this.f33928o.f31949k.f30256o.a();
    }

    private void ac() {
        this.f33928o.f31949k.f30256o.b();
    }

    private String ad() {
        return this.f33928o.toString();
    }

    private boolean ae() {
        return this.f33928o.f31949k.f30256o.f();
    }

    private void af() {
        this.f33928o.f31949k.f30256o.f30195e = 60;
    }

    private int ag() {
        return this.f33928o.f31949k.A.f33827d;
    }

    private Rect ah() {
        return this.f33928o.f31956r;
    }

    private void ai() {
        this.f33928o.f31949k.e();
    }

    private void aj() {
        this.f33928o.f31949k.f();
    }

    private void ak() {
        rw rwVar;
        ne neVar = this.f33928o;
        if (!neVar.f31958t || (rwVar = neVar.f31950l) == null) {
            return;
        }
        rwVar.f32719b.a();
    }

    private void al() {
        this.f33928o.K();
    }

    private int am() {
        return this.P;
    }

    private bf an() {
        return this.f33932s;
    }

    private String[] ao() {
        tk tkVar = this.f33928o.f31947i;
        if (tkVar != null) {
            return (String[]) tkVar.a(tkVar.new AnonymousClass164(), (tk.AnonymousClass164) null);
        }
        return null;
    }

    private String ap() {
        tk tkVar = this.f33928o.f31947i;
        if (tkVar != null) {
            return (String) tkVar.a(tkVar.new AnonymousClass167(), (tk.AnonymousClass167) null);
        }
        return null;
    }

    private Rect aq() {
        tk tkVar = this.f33928o.f31947i;
        if (tkVar != null) {
            return (Rect) tkVar.a(tkVar.new AnonymousClass166(), (tk.AnonymousClass166) null);
        }
        return null;
    }

    private v ar() {
        return this.f33928o.f31949k.g();
    }

    private void as() {
        this.f33928o.f31949k.j();
    }

    private nd at() {
        return this.f33928o.f31952n;
    }

    private v au() {
        return this.f33928o.f31961w;
    }

    private boolean av() {
        return this.f33928o.K.f32586f.v();
    }

    public void aw() {
        if (this.f33932s == null) {
            this.f33932s = new bf(this.f33928o, this.F);
        }
        if (this.C == null) {
            this.C = MyLocationConfig.newBuilder().build();
        }
    }

    private boolean ax() {
        return this.f33929p;
    }

    private String ay() {
        ne neVar = this.f33928o;
        if (neVar != null) {
            return neVar.G();
        }
        return null;
    }

    private boolean az() {
        return this.f33927n;
    }

    private static boolean d(int i16, int i17) {
        return GeometryConstants.BOUNDARY_WORLD.contains(i17, i16);
    }

    private void f(ez ezVar) {
        this.f33928o.f31951m.b(ezVar);
        this.f33928o.f31963y = true;
    }

    private void g(int i16) {
        tk tkVar = this.f33928o.f31947i;
        if (tkVar != null) {
            tkVar.a(tkVar.new AnonymousClass111(i16));
        }
    }

    private void i(int i16) {
        this.f33928o.f31949k.f30256o.a(i16);
    }

    private void j(int i16) {
        ne neVar = this.f33928o;
        if (neVar == null) {
            return;
        }
        if (i16 != 0) {
            if (i16 == 1) {
                neVar.a(false, false);
                int i17 = (getMapStyle() != 11 ? 18 : 17) - 1;
                if (this.P == 2) {
                    ad adVar = this.f33928o.f31949k;
                    adVar.a(i17, (Runnable) adVar.new AnonymousClass4());
                } else {
                    int iS = s();
                    if (iS > i17) {
                        i17 = iS;
                    }
                    a(this.O, i17);
                }
            } else if (i16 == 2) {
                int i18 = getMapStyle() != 11 ? 18 : 17;
                int iS2 = s();
                if (iS2 > i18) {
                    i18 = iS2;
                }
                if (this.O.getLatitudeE6() != 0) {
                    this.f33928o.f31949k.a(this.O.getLatitudeE6(), this.O.getLongitudeE6(), 2);
                }
                float f16 = this.N;
                ad adVar2 = this.f33928o.f31949k;
                adVar2.a(i18, (Runnable) adVar2.new AnonymousClass5(f16));
                new Handler().postDelayed(new Runnable() { // from class: com.tencent.mapsdk.vector.VectorMap.2
                    public AnonymousClass2() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        VectorMap.this.f33928o.a(true, false);
                    }
                }, 1000L);
            } else if (i16 == 3) {
                neVar.a(false, true);
            }
        } else {
            neVar.a(false, false);
        }
        this.P = i16;
    }

    private static int k(int i16) {
        if (i16 < 3) {
            i16 = 3;
        }
        if (i16 > 22) {
            return 22;
        }
        return i16;
    }

    private void l(int i16) {
        tk tkVar = this.f33928o.f31947i;
        if (tkVar == null || 0 == tkVar.f33082e) {
            return;
        }
        tkVar.a(tkVar.new AnonymousClass177(i16));
    }

    @Deprecated
    private void m(int i16) {
        ne neVar = this.f33928o;
        tk tkVar = neVar.f31947i;
        if (tkVar != null) {
            tkVar.f(i16);
            neVar.f31963y = true;
        }
    }

    @Deprecated
    private void n(int i16) {
        tk tkVar = this.f33928o.f31947i;
        if (tkVar != null) {
            tkVar.g(i16);
        }
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public AoiLayer addAoiLayer(String str, AoiLayerOptions aoiLayerOptions, AoiLayer.OnAoiLayerLoadListener onAoiLayerLoadListener) {
        py pyVar;
        super.addAoiLayer(str, aoiLayerOptions, onAoiLayerLoadListener);
        pw pwVar = null;
        if (!this.H && (pyVar = this.f33933t) != null) {
            Iterator<pw> it = pyVar.f32276a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                pw next = it.next();
                if (next.getId() != null && next.getId().equals(str)) {
                    pwVar = next;
                    break;
                }
            }
            if (pwVar == null) {
                pwVar = new pw(pyVar, str, aoiLayerOptions, pyVar);
                pyVar.f32276a.add(pwVar);
                if (onAoiLayerLoadListener != null) {
                    pyVar.f32279d.put(str, onAoiLayerLoadListener);
                }
            }
            pwVar.a(aoiLayerOptions);
            o();
        }
        return pwVar;
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public Arc addArc(ArcOptions arcOptions) {
        ne neVar;
        if (this.H || (neVar = this.f33928o) == null || arcOptions == null) {
            return null;
        }
        bh bhVar = neVar.M;
        pl plVar = new pl(arcOptions, bhVar.f30392i);
        ar arVar = new ar(plVar);
        bhVar.f30384a.put(plVar.getId(), arVar);
        bhVar.f30387d.add(arVar);
        bhVar.a((ev) plVar);
        return arVar;
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public Circle addCircle(CircleOptions circleOptions) {
        ne neVar;
        if (this.H || circleOptions == null || (neVar = this.f33928o) == null) {
            return null;
        }
        return neVar.M.a(circleOptions);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public CustomLayer addCustomLayer(CustomLayerOptions customLayerOptions) {
        ab abVar;
        ai aiVar;
        super.addCustomLayer(customLayerOptions);
        if (this.H || (abVar = this.F) == null || (aiVar = abVar.f30207b) == null) {
            return null;
        }
        return aiVar.a(customLayerOptions);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public GroundOverlay addGroundOverlay(GroundOverlayOptions groundOverlayOptions) {
        ne neVar;
        super.addGroundOverlay(groundOverlayOptions);
        GroundOverlay groundOverlay = null;
        if (!this.H && (neVar = this.f33928o) != null && groundOverlayOptions != null) {
            if (neVar.f31947i != null) {
                hg hgVar = neVar.f30440e;
                if (hgVar != null) {
                    hgVar.o().f31130a++;
                }
                groundOverlay = (GroundOverlay) neVar.f31951m.a((bi) new nv(neVar.f31947i.A(), groundOverlayOptions));
            }
            o();
        }
        return groundOverlay;
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public Marker addMarker(MarkerOptions markerOptions) {
        ne neVar;
        if (this.H || (neVar = this.f33928o) == null || markerOptions == null) {
            return null;
        }
        return neVar.M.a(markerOptions);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void addOnMapLoadedCallback(TencentMap.OnMapLoadedCallback onMapLoadedCallback) {
        ab abVar;
        ai aiVar;
        super.addOnMapLoadedCallback(onMapLoadedCallback);
        if (this.H || (abVar = this.F) == null || (aiVar = abVar.f30207b) == null) {
            return;
        }
        aiVar.a(onMapLoadedCallback);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public Polygon addPolygon(PolygonOptions polygonOptions) {
        ne neVar;
        if (this.H || (neVar = this.f33928o) == null || polygonOptions == null) {
            return null;
        }
        bh bhVar = neVar.M;
        pq pqVar = new pq(bhVar.f30392i, polygonOptions);
        aw awVar = new aw(pqVar);
        bhVar.f30384a.put(pqVar.getId(), awVar);
        bhVar.f30389f.add(awVar);
        bhVar.a((ev) pqVar);
        return awVar;
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public Polyline addPolyline(PolylineOptions polylineOptions) {
        ne neVar;
        if (this.H || (neVar = this.f33928o) == null || polylineOptions == null) {
            return null;
        }
        return neVar.M.a(polylineOptions);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void addTencentMapGestureListener(TencentMapGestureListener tencentMapGestureListener) {
        ab abVar;
        ai aiVar;
        super.addTencentMapGestureListener(tencentMapGestureListener);
        if (this.H || (abVar = this.F) == null || (aiVar = abVar.f30207b) == null) {
            return;
        }
        aiVar.a(tencentMapGestureListener);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public TileOverlay addTileOverlay(TileOverlayOptions tileOverlayOptions) {
        ab abVar;
        ai aiVar;
        super.addTileOverlay(tileOverlayOptions);
        if (this.H || (abVar = this.F) == null || (aiVar = abVar.f30207b) == null) {
            return null;
        }
        return aiVar.a(tileOverlayOptions);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public VectorHeatOverlay addVectorHeatOverlay(VectorHeatOverlayOptions vectorHeatOverlayOptions) {
        ne neVar;
        super.addVectorHeatOverlay(vectorHeatOverlayOptions);
        VectorHeatOverlay vectorHeatOverlay = null;
        if (!this.H && (neVar = this.f33928o) != null) {
            if (neVar.f31947i != null) {
                hg hgVar = neVar.f30440e;
                if (hgVar != null) {
                    hgVar.h().a();
                }
                vectorHeatOverlay = (VectorHeatOverlay) neVar.f31951m.a((bi) new nl(vectorHeatOverlayOptions));
            }
            o();
        }
        return vectorHeatOverlay;
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public <L extends VectorOverlay> L addVectorOverlay(VectorOverlayProvider vectorOverlayProvider) {
        ne neVar;
        super.addVectorOverlay(vectorOverlayProvider);
        if (this.H || (neVar = this.f33928o) == null) {
            return null;
        }
        L l16 = (L) neVar.a(vectorOverlayProvider);
        o();
        return l16;
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public VisualLayer addVisualLayer(VisualLayerOptions visualLayerOptions) {
        super.addVisualLayer(visualLayerOptions);
        ee eeVar = (ee) getMapComponent(ee.class);
        if (eeVar != null) {
            return eeVar.a(visualLayerOptions);
        }
        return null;
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void animateCamera(CameraUpdate cameraUpdate) {
        ab abVar;
        super.animateCamera(cameraUpdate);
        if (this.H || (abVar = this.F) == null || abVar.b()) {
            return;
        }
        this.F.a(cameraUpdate, 500L, (TencentMap.CancelableCallback) null);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public CameraPosition calculateMapOverLook(LatLngBounds latLngBounds, RectF rectF, float f16, float f17, int i16, int i17, int i18, int i19) {
        if (this.H || latLngBounds == null || rectF == null) {
            return null;
        }
        RectF rectF2 = new RectF();
        rectF2.left = (float) latLngBounds.getLonWest();
        rectF2.top = (float) latLngBounds.getLatNorth();
        rectF2.right = (float) latLngBounds.getLonEast();
        rectF2.bottom = (float) latLngBounds.getLatSouth();
        rectF.set(rectF.left + i16, rectF.top + i17, rectF.right - i18, rectF.bottom - i19);
        tk tkVar = this.f33928o.f31947i;
        if (tkVar.f33082e == 0) {
            return null;
        }
        return tkVar.f33081d.nativeCalcMapOverLook(tkVar.f33082e, rectF2, rectF, f16, f17);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public CameraPosition calculateZoomToSpanLevel(List<IOverlay> list, List<LatLng> list2, int i16, int i17, int i18, int i19) {
        ArrayList arrayList;
        super.calculateZoomToSpanLevel(list, list2, i16, i17, i18, i19);
        if (this.H || this.F == null) {
            return null;
        }
        int iAbs = Math.abs(i16);
        int iAbs2 = Math.abs(i17);
        int iAbs3 = Math.abs(i18);
        int iAbs4 = Math.abs(i19);
        if (list != null) {
            ArrayList arrayList2 = new ArrayList();
            for (IOverlay iOverlay : list) {
                if (iOverlay instanceof ez) {
                    arrayList2.add((ez) iOverlay);
                }
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        ai aiVar = this.F.f30207b;
        if (aiVar == null) {
            return null;
        }
        return aiVar.a(arrayList, list2, iAbs, iAbs2, iAbs3, iAbs4);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void clear() {
        super.clear();
        clearAllOverlays();
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void clearAllOverlays() {
        tz tzVar;
        super.clearAllOverlays();
        if (this.H || (tzVar = this.M) == null) {
            return;
        }
        tzVar.m();
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void clearCache() {
        super.clearCache();
        ks.f(mz.a(getMapContext().getContext(), (TencentMapOptions) null).c());
    }

    public void clearRouteNameSegments() {
        ne neVar = this.f33928o;
        if (neVar.C == null) {
            neVar.C = neVar.new d();
        }
        ne.d dVar = neVar.C;
        ne.this.f31947i.w();
        dVar.f31976a = null;
        dVar.f31977b = null;
    }

    @Override // com.tencent.mapsdk.internal.bl
    public final void e() {
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void enableAutoMaxSkew(boolean z16) {
        ne neVar;
        super.enableAutoMaxSkew(z16);
        if (this.H || (neVar = this.f33928o) == null) {
            return;
        }
        neVar.f31961w.f33842s = z16;
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void enableMultipleInfowindow(boolean z16) {
        ab abVar;
        ai aiVar;
        super.enableMultipleInfowindow(z16);
        if (this.H || (abVar = this.F) == null || (aiVar = abVar.f30207b) == null) {
            return;
        }
        aiVar.f(z16);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public String executeVisualLayerCommand(VisualLayer visualLayer, String str) {
        super.executeVisualLayerCommand(visualLayer, str);
        ee eeVar = (ee) getMapComponent(ee.class);
        if (eeVar != null) {
            return eeVar.a(visualLayer, str);
        }
        return null;
    }

    @Override // com.tencent.map.sdk.comps.indoor.IIndoor
    public String getActivedIndoorBuilding(LatLng latLng) {
        ab abVar;
        ai aiVar;
        IndoorBuilding indoorBuildingU;
        if (this.H || (abVar = this.F) == null || (aiVar = abVar.f30207b) == null || (indoorBuildingU = aiVar.u()) == null) {
            return null;
        }
        if (indoorBuildingU.getBuildingLatLng() != null && latLng != null) {
            latLng.latitude = indoorBuildingU.getBuildingLatLng().latitude;
            latLng.longitude = indoorBuildingU.getBuildingLatLng().longitude;
        }
        return indoorBuildingU.getBuildingName();
    }

    @Override // com.tencent.map.sdk.comps.indoor.IIndoor
    public String[] getActivedIndoorFloorNames() {
        ab abVar;
        ai aiVar;
        if (this.H || (abVar = this.F) == null || (aiVar = abVar.f30207b) == null) {
            return null;
        }
        return aiVar.s();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public List<LatLng> getBounderPoints(Marker marker) {
        ne neVar;
        av avVar;
        if (marker == null || (neVar = this.f33928o) == null || (avVar = (av) neVar.M.a(marker.getId(), av.class)) == null) {
            return null;
        }
        return avVar.f30302b.e();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public CameraPosition getCameraPosition() {
        ab abVar;
        if (this.H || (abVar = this.F) == null) {
            return null;
        }
        return abVar.a();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public String getCityName(LatLng latLng) {
        ab abVar;
        if (this.H || (abVar = this.F) == null) {
            return "";
        }
        ai aiVar = abVar.f30207b;
        if (aiVar == null) {
            return null;
        }
        return aiVar.a(latLng);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public String getDebugError() {
        ab abVar;
        ai aiVar;
        if (this.H || (abVar = this.F) == null || (aiVar = abVar.f30207b) == null) {
            return null;
        }
        return aiVar.z();
    }

    @Override // com.tencent.map.sdk.comps.indoor.IIndoor
    public int getIndoorFloorId() {
        ab abVar;
        ai aiVar;
        if (this.H || (abVar = this.F) == null || (aiVar = abVar.f30207b) == null) {
            return -1;
        }
        return aiVar.r();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public Language getLanguage() {
        ne neVar = this.f33928o;
        if (neVar.B == null) {
            neVar.B = neVar.new c();
        }
        ne.c cVar = neVar.B;
        if (ne.this.f31947i == null) {
            return Language.zh;
        }
        tk tkVar = ne.this.f31947i;
        return Language.wrap(tkVar.f33081d.nativeGetLanguage(tkVar.f33082e));
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public TencentMapContext getMapContext() {
        return this.f33928o;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public int getMapHeight() {
        bu buVar;
        tz tzVar = this.M;
        if (tzVar == null || tzVar.getMapRenderView() == null || (buVar = this.M.getMapRenderView().get()) == null) {
            return 0;
        }
        return buVar.getMapHeight();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public Rect getMapPadding() {
        return this.f33928o.f31949k.b();
    }

    public TencentMapPro getMapPro() {
        return this.L;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public int getMapStyle() {
        ab abVar;
        if (this.H || (abVar = this.F) == null) {
            return 0;
        }
        ai aiVar = abVar.f30207b;
        if (aiVar == null) {
            return -1;
        }
        return aiVar.f();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public int getMapType() {
        ab abVar;
        ai aiVar;
        if (this.H || (abVar = this.F) == null || (aiVar = abVar.f30207b) == null) {
            return 1000;
        }
        return aiVar.A();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public int getMapWidth() {
        bu buVar;
        tz tzVar = this.M;
        if (tzVar == null || tzVar.getMapRenderView() == null || (buVar = this.M.getMapRenderView().get()) == null) {
            return 0;
        }
        return buVar.getMapWidth();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public float getMaxZoomLevel() {
        ab abVar;
        if (this.H || (abVar = this.F) == null) {
            return 0.0f;
        }
        ai aiVar = abVar.f30207b;
        if (aiVar == null) {
            return -1.0f;
        }
        return aiVar.b();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public float getMinZoomLevel() {
        ab abVar;
        if (this.H || (abVar = this.F) == null) {
            return 0.0f;
        }
        ai aiVar = abVar.f30207b;
        if (aiVar == null) {
            return -1.0f;
        }
        return aiVar.c();
    }

    @Override // com.tencent.map.sdk.comps.mylocation.IMyLocation
    public Location getMyLocation() {
        if (this.H) {
            return null;
        }
        aw();
        bf bfVar = this.f33932s;
        if (bfVar.f30330j == null) {
            return null;
        }
        return new Location(bfVar.f30330j);
    }

    @Override // com.tencent.map.sdk.comps.mylocation.IMyLocation
    public MyLocationConfig getMyLocationConfig() {
        aw();
        return this.C;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public List<Marker> getScreenMarkers() {
        ArrayList arrayList = new ArrayList();
        Iterator<an> it = ((tr) this.f33928o.f30438c).ai().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public UiSettings getUiSettings() {
        if (this.H) {
            return null;
        }
        if (this.f33926J == null) {
            this.f33926J = new ty(this.G);
        }
        return this.f33926J;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public String getVersion() {
        ab abVar;
        ai aiVar;
        return (this.H || (abVar = this.F) == null || (aiVar = abVar.f30207b) == null) ? "" : aiVar.o();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public VisualSettings getVisualSettings() {
        ne neVar;
        if (this.H || (neVar = this.f33928o) == null) {
            return null;
        }
        return neVar.f31955q;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public float getZoomToSpanLevel(LatLng latLng, LatLng latLng2) {
        ab abVar;
        ai aiVar;
        if (this.H || (abVar = this.F) == null) {
            return 0.0f;
        }
        if (latLng == null || latLng2 == null || (aiVar = abVar.f30207b) == null) {
            return -1.0f;
        }
        return aiVar.a(latLng, latLng2);
    }

    @Override // com.tencent.mapsdk.internal.bl
    public final int h() {
        ne neVar = this.f33928o;
        if (neVar == null) {
            return -1;
        }
        return neVar.N;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public boolean isBlockRouteEnabled() {
        return false;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public boolean isDestroyed() {
        return this.H;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public boolean isHandDrawMapEnable() {
        ab abVar;
        ai aiVar;
        if (this.H || (abVar = this.F) == null || (aiVar = abVar.f30207b) == null) {
            return false;
        }
        return aiVar.w();
    }

    @Override // com.tencent.map.sdk.comps.mylocation.IMyLocation
    public boolean isMyLocationEnabled() {
        if (this.H) {
            return false;
        }
        aw();
        return this.C.isMyLocationEnabled();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public boolean isSateLiteEnable() {
        return getMapType() == 1011;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public boolean isTrafficEnabled() {
        ab abVar;
        ai aiVar;
        if (this.H || (abVar = this.F) == null || (aiVar = abVar.f30207b) == null) {
            return false;
        }
        return aiVar.h();
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void loadKMLFile(String str) {
        ab abVar;
        ai aiVar;
        super.loadKMLFile(str);
        if (this.H || (abVar = this.F) == null || (aiVar = abVar.f30207b) == null) {
            return;
        }
        aiVar.a(str);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void moveCamera(CameraUpdate cameraUpdate) {
        ab abVar;
        super.moveCamera(cameraUpdate);
        if (this.H || (abVar = this.F) == null || abVar.b()) {
            return;
        }
        this.F.a(cameraUpdate);
    }

    public final void o() {
        this.f33928o.f31963y = true;
    }

    public final int p() {
        tz tzVar = this.M;
        if (tzVar == null) {
            return 3;
        }
        TencentMapOptions.MapUserSetting mapUserSettingD = tzVar.d();
        int pendingMinScaleLevel = mapUserSettingD.getPendingMinScaleLevel() != -1 ? mapUserSettingD.getPendingMinScaleLevel() : mapUserSettingD.getMinScaleLevel();
        if (pendingMinScaleLevel != -1) {
            return pendingMinScaleLevel;
        }
        return 3;
    }

    public final int q() {
        tz tzVar = this.M;
        if (tzVar == null) {
            return 20;
        }
        TencentMapOptions.MapUserSetting mapUserSettingD = tzVar.d();
        int pendingMaxScaleLevel = mapUserSettingD.getPendingMaxScaleLevel() != -1 ? mapUserSettingD.getPendingMaxScaleLevel() : mapUserSettingD.getMaxScaleLevel();
        return pendingMaxScaleLevel != -1 ? pendingMaxScaleLevel : this.M.C() ? 19 : 20;
    }

    public final GeoPoint r() {
        return this.f33928o.f31949k.A.f33836m;
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void removeOnMapLoadedCallback(TencentMap.OnMapLoadedCallback onMapLoadedCallback) {
        ab abVar;
        ai aiVar;
        super.removeOnMapLoadedCallback(onMapLoadedCallback);
        if (this.H || (abVar = this.F) == null || (aiVar = abVar.f30207b) == null) {
            return;
        }
        aiVar.b(onMapLoadedCallback);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void removeTencentMapGestureListener(TencentMapGestureListener tencentMapGestureListener) {
        ab abVar;
        ai aiVar;
        super.removeTencentMapGestureListener(tencentMapGestureListener);
        if (this.H || (abVar = this.F) == null || (aiVar = abVar.f30207b) == null) {
            return;
        }
        aiVar.b(tencentMapGestureListener);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.map.sdk.comps.indoor.IIndoor
    public void resetIndoorCellInfo() {
        tk tkVar;
        super.resetIndoorCellInfo();
        if (this.H || this.F == null || (tkVar = this.f33928o.f31947i) == null) {
            return;
        }
        tkVar.a(tkVar.new AnonymousClass102());
    }

    public final int s() {
        return this.f33928o.f31949k.A.f33825b.f33860m;
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setBaseMapEnabled(boolean z16) {
        ne neVar;
        super.setBaseMapEnabled(z16);
        if (this.H || (neVar = this.f33928o) == null) {
            return;
        }
        neVar.k(z16);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setBuilding3dEffectEnable(boolean z16) {
        ne neVar;
        super.setBuilding3dEffectEnable(z16);
        if (this.H || (neVar = this.f33928o) == null) {
            return;
        }
        neVar.c(z16);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setBuildingBlackList(List<LatLngBounds> list) {
        super.setBuildingBlackList(list);
        tk tkVar = this.f33928o.f31947i;
        if (tkVar != null) {
            tkVar.a(list);
        }
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setBuildingEnable(boolean z16) {
        super.setBuildingEnable(z16);
        setBuilding3dEffectEnable(z16);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setCameraCenterProportion(float f16, float f17) {
        super.setCameraCenterProportion(f16, f17);
        setCameraCenterProportion(f16, f17, true);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setCustomRender(CustomRender customRender) {
        ne neVar;
        super.setCustomRender(customRender);
        if (this.H || (neVar = this.f33928o) == null) {
            return;
        }
        neVar.I = customRender;
        neVar.f31963y = true;
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setDrawPillarWith2DStyle(boolean z16) {
        ne neVar;
        super.setDrawPillarWith2DStyle(z16);
        if (this.H || (neVar = this.f33928o) == null) {
            return;
        }
        neVar.c(!z16);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setForeignLanguage(Language language) {
        ab abVar;
        super.setForeignLanguage(language);
        if (this.H || (abVar = this.F) == null) {
            return;
        }
        abVar.a(language);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setHandDrawMapEnable(boolean z16) {
        ab abVar;
        ai aiVar;
        super.setHandDrawMapEnable(z16);
        if (this.H || (abVar = this.F) == null || (aiVar = abVar.f30207b) == null) {
            return;
        }
        aiVar.e(z16);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.map.sdk.comps.indoor.IIndoor
    public void setIndoorCellInfo(List<IndoorCellInfo> list) {
        tk tkVar;
        super.setIndoorCellInfo(list);
        if (this.H || this.F == null || (tkVar = this.f33928o.f31947i) == null) {
            return;
        }
        tkVar.a(tkVar.new AnonymousClass100(list));
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.map.sdk.comps.indoor.IIndoor
    public void setIndoorEnabled(boolean z16) {
        ab abVar;
        ai aiVar;
        super.setIndoorEnabled(z16);
        if (this.H || (abVar = this.F) == null || (aiVar = abVar.f30207b) == null) {
            return;
        }
        aiVar.c(z16);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.map.sdk.comps.indoor.IIndoor
    public void setIndoorFloor(int i16) {
        ab abVar;
        ai aiVar;
        super.setIndoorFloor(i16);
        if (this.H || (abVar = this.F) == null || (aiVar = abVar.f30207b) == null) {
            return;
        }
        aiVar.c(i16);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.map.sdk.comps.indoor.IIndoor
    public void setIndoorMaskColor(int i16) {
        super.setIndoorMaskColor(i16);
        tk tkVar = this.f33928o.f31947i;
        if (0 != tkVar.f33082e) {
            tkVar.a(tkVar.new AnonymousClass169(i16));
        }
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setInfoWindowAdapter(TencentMap.InfoWindowAdapter infoWindowAdapter) {
        tz tzVar;
        super.setInfoWindowAdapter(infoWindowAdapter);
        if (this.H || (tzVar = this.M) == null) {
            return;
        }
        tzVar.f33696az = new WeakReference<>(infoWindowAdapter);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setLanguage(Language language) {
        super.setLanguage(language);
        if (this.H || this.F == null || !"bmw".equals(tf.f33002c)) {
            return;
        }
        ne neVar = this.f33928o;
        if (neVar.B == null) {
            neVar.B = neVar.new c();
        }
        ne.c cVar = neVar.B;
        tk tkVar = ne.this.f31947i;
        if (tkVar != null) {
            int languageType = language.getLanguageType();
            if (tkVar.f33082e != 0) {
                tkVar.f33081d.nativeSetLanguage(tkVar.f33082e, languageType);
            }
            ne.this.f31963y = true;
            ne.this.f31963y = true;
            cVar.a(language);
        }
        this.F.a(language);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setLocationCompassHidden(boolean z16) {
        super.setLocationCompassHidden(z16);
        this.f33928o.f(z16);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setLocationNavigationGravityLineHidden(boolean z16) {
        super.setLocationNavigationGravityLineHidden(z16);
        this.f33928o.g(z16);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.map.sdk.comps.mylocation.IMyLocation
    public void setLocationSource(LocationSource locationSource) {
        super.setLocationSource(locationSource);
        if (this.H) {
            return;
        }
        aw();
        MyLocationConfig myLocationConfigBuild = MyLocationConfig.newBuilder(this.C).setLocationSource(locationSource).build();
        this.C = myLocationConfigBuild;
        bf bfVar = this.f33932s;
        LocationSource locationSource2 = myLocationConfigBuild.getLocationSource();
        LogUtil.b(kx.f31663z, "setLocationSource " + locationSource2 + " enable " + bfVar.f30323c);
        if (locationSource2 != null) {
            LocationSource locationSource3 = bfVar.f30322b;
            if (locationSource3 != null) {
                locationSource3.deactivate();
            }
            bfVar.f30322b = locationSource2;
            locationSource2.activate(bfVar.f30337q);
            LocationRegion.LocationRegionChangedListener regionChangedListener = NetManager.getInstance().getRegionChangedListener();
            if (regionChangedListener != null) {
                bfVar.f30328h.add(new WeakReference<>(regionChangedListener));
            }
            if (CustomLocationProvider.getInstance().hasLocationSource()) {
                bfVar.f30324d = true;
                bfVar.f30338r.postDelayed(bfVar.new AnonymousClass2(), 1000L);
            }
        }
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setMapCenterAndScale(float f16, float f17, float f18) {
        bg bgVar;
        tr trVar;
        ne neVar;
        super.setMapCenterAndScale(f16, f17, f18);
        if (this.H || (bgVar = this.f33930q) == null || (neVar = (trVar = bgVar.f30343b).f33689as) == null) {
            return;
        }
        float f19 = neVar.f31949k.A.f33825b.f33859l;
        float fC = tz.c(f18);
        boolean z16 = ((double) Math.abs(f19 - fC)) > 1.0E-4d;
        trVar.f33691au = 0;
        ko.a(new tz.AnonymousClass1((f17 - trVar.f33690at) / 10.0f, f16, f17, f18, z16, fC));
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setMapFontSize(MapFontSize mapFontSize) {
        if (this.H || this.F == null || mapFontSize == null) {
            return;
        }
        ne neVar = this.f33928o;
        int value = mapFontSize.getValue();
        tk tkVar = neVar.f31947i;
        tkVar.a(tkVar.new AnonymousClass63(value));
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setMapFrameRate(float f16) {
        WeakReference<bu> weakReference;
        bu buVar;
        super.setMapFrameRate(f16);
        tz tzVar = this.M;
        if (tzVar == null || (weakReference = tzVar.f30453c) == null || (buVar = weakReference.get()) == null) {
            return;
        }
        buVar.a(f16);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setMapStyle(int i16) {
        ab abVar;
        ai aiVar;
        super.setMapStyle(i16);
        if (this.H || (abVar = this.F) == null || (aiVar = abVar.f30207b) == null) {
            return;
        }
        aiVar.a(i16);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setMapType(int i16) {
        ab abVar;
        ai aiVar;
        super.setMapType(i16);
        if (this.H || (abVar = this.F) == null || (aiVar = abVar.f30207b) == null) {
            return;
        }
        aiVar.f(i16);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setMaxZoomLevel(int i16) {
        super.setMaxZoomLevel(i16);
        if (this.H || this.F == null || i16 < getMinZoomLevel()) {
            return;
        }
        int iK = k(i16);
        int i17 = this.M.f33689as.f31961w.f33825b.f33860m;
        if (i17 > iK) {
            this.F.a(i17);
            this.M.d().setPendingMaxScaleLevel(iK);
        } else {
            this.F.a(iK);
            this.M.d().setMaxZoomLevel(iK);
            this.M.d().setPendingMaxScaleLevel(iK);
        }
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setMinZoomLevel(int i16) {
        super.setMinZoomLevel(i16);
        if (this.H || this.F == null || i16 > getMaxZoomLevel()) {
            return;
        }
        int iK = k(i16);
        int i17 = this.M.f33689as.f31961w.f33825b.f33860m;
        if (i17 < iK) {
            this.F.b(i17);
            this.M.d().setPendingMinScaleLevel(iK);
        } else {
            this.F.b(iK);
            this.M.d().setMinZoomLevel(iK);
            this.M.d().setPendingMinScaleLevel(iK);
        }
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.map.sdk.comps.mylocation.IMyLocation
    public void setMyLocationClickListener(TencentMap.OnMyLocationClickListener onMyLocationClickListener) {
        super.setMyLocationClickListener(onMyLocationClickListener);
        if (this.H) {
            return;
        }
        aw();
        MyLocationConfig myLocationConfigBuild = MyLocationConfig.newBuilder(this.C).setMyLocationClickListener(onMyLocationClickListener).build();
        this.C = myLocationConfigBuild;
        bf bfVar = this.f33932s;
        TencentMap.OnMyLocationClickListener myLocationClickListener = myLocationConfigBuild.getMyLocationClickListener();
        if (myLocationClickListener != null) {
            bfVar.f30327g = new WeakReference<>(myLocationClickListener);
        }
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.map.sdk.comps.mylocation.IMyLocation
    public void setMyLocationConfig(MyLocationConfig myLocationConfig) {
        aw();
        if (myLocationConfig != null) {
            this.C = MyLocationConfig.newBuilder(myLocationConfig).build();
        }
        setMyLocationEnabled(this.C.isMyLocationEnabled());
        LocationSource locationSource = this.f33932s.f30322b;
        if (locationSource == null || locationSource != this.C.getLocationSource()) {
            setLocationSource(this.C.getLocationSource());
        }
        setMyLocationStyle(this.C.getMyLocationStyle());
        setMyLocationClickListener(this.C.getMyLocationClickListener());
        setOnMyLocationChangeListener(this.C.getMyLocationChangeListener());
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.map.sdk.comps.mylocation.IMyLocation
    public void setMyLocationEnabled(boolean z16) {
        super.setMyLocationEnabled(z16);
        if (this.H) {
            return;
        }
        aw();
        if (!z16) {
            this.f33932s.a();
            this.C = MyLocationConfig.newBuilder(this.C).setMyLocationEnabled(false).build();
            return;
        }
        if (this.f33932s.f30323c) {
            return;
        }
        this.C = MyLocationConfig.newBuilder(this.C).setMyLocationEnabled(true).build();
        bf bfVar = this.f33932s;
        LogUtil.c(kx.f31663z, "enableMyLocation : " + bfVar.f30323c);
        if (bfVar.f30323c) {
            return;
        }
        bfVar.f30323c = true;
        bfVar.f30333m.e(false);
        bfVar.f30333m.f(false);
        bfVar.f30333m.g(false);
        Circle circle = bfVar.f30325e;
        if (circle != null) {
            circle.setVisible(true);
        }
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap, com.tencent.map.sdk.comps.mylocation.IMyLocation
    public void setMyLocationStyle(MyLocationStyle myLocationStyle) {
        BitmapDescriptor compassImage;
        Bitmap bitmap;
        super.setMyLocationStyle(myLocationStyle);
        aw();
        MyLocationConfig myLocationConfigBuild = MyLocationConfig.newBuilder(this.C).setMyLocationStyle(myLocationStyle).build();
        this.C = myLocationConfigBuild;
        bf bfVar = this.f33932s;
        MyLocationStyle myLocationStyle2 = myLocationConfigBuild.getMyLocationStyle();
        if (myLocationStyle2 != null) {
            bfVar.f30329i = myLocationStyle2;
            Circle circle = bfVar.f30325e;
            if (circle != null) {
                circle.setFillColor(myLocationStyle2.getFillColor());
                bfVar.f30325e.setStrokeColor(myLocationStyle2.getStrokeColor());
                bfVar.f30325e.setStrokeWidth(myLocationStyle2.getStrokeWidth());
                int circleLevel = myLocationStyle2.getCircleLevel();
                if (circleLevel != -1) {
                    bfVar.f30325e.setLevel(circleLevel);
                }
                bfVar.f30325e.setZIndex(myLocationStyle2.getCircleZIndex());
            }
            LogUtil.b(kx.f31663z, "mMyLocationId: " + bfVar.f30334n + ", mIcon " + bfVar.f30331k + ", enableShowMyLocation: " + bfVar.f30323c);
            if (!bfVar.f30323c || bfVar.f30331k == null) {
                return;
            }
            BitmapDescriptor myLocationIcon = myLocationStyle2.getMyLocationIcon();
            if (myLocationIcon == null) {
                myLocationIcon = bfVar.b();
            }
            Bitmap bitmap2 = myLocationIcon.getBitmap(bfVar.f30333m.getContext());
            if (bitmap2 != null && !bitmap2.isRecycled()) {
                String bitmapId = myLocationIcon.getFormater().getBitmapId();
                if (!bfVar.f30331k.getFormater().getBitmapId().equals(bitmapId)) {
                    bfVar.f30331k = myLocationStyle2.getMyLocationIcon() == null ? bfVar.b() : myLocationStyle2.getMyLocationIcon();
                    bfVar.f30334n = bfVar.f30333m.a(bitmapId, myLocationStyle2.getAnchorU(), myLocationStyle2.getAnchorV());
                }
            }
            int myLocationLevel = myLocationStyle2.getMyLocationLevel();
            if (myLocationLevel != -1) {
                bfVar.f30333m.b(myLocationLevel);
            }
            bfVar.f30333m.c(myLocationStyle2.getMyLocationZIndex());
            LocationCompass locationCompass = myLocationStyle2.getLocationCompass();
            if (locationCompass != null && locationCompass.getCompassImage() != null && (bitmap = (compassImage = locationCompass.getCompassImage()).getBitmap(bfVar.f30333m.getContext())) != null && !bitmap.isRecycled()) {
                String bitmapId2 = compassImage.getFormater().getBitmapId();
                BitmapDescriptor bitmapDescriptor = bfVar.f30332l;
                if (!(bitmapDescriptor != null ? bitmapDescriptor.getFormater().getBitmapId() : "").equals(bitmapId2)) {
                    bfVar.f30332l = compassImage;
                    bfVar.f30333m.c(bitmapId2);
                }
                BitmapDescriptor[] compassGroupImages = locationCompass.getCompassGroupImages();
                if (compassGroupImages != null && compassGroupImages.length == 4) {
                    String[] strArr = new String[compassGroupImages.length];
                    for (int i16 = 0; i16 < compassGroupImages.length; i16++) {
                        BitmapDescriptor bitmapDescriptor2 = compassGroupImages[i16];
                        if (bitmapDescriptor2 != null) {
                            bitmapDescriptor2.getBitmap(bfVar.f30333m.getContext());
                            strArr[i16] = compassGroupImages[i16].getFormater().getBitmapId();
                        } else {
                            strArr[i16] = "";
                        }
                    }
                    bfVar.f30333m.a(bitmapId2, strArr[0], strArr[1], strArr[2], strArr[3]);
                }
            }
            LocationNavigationGravityline locationNavigationGravityline = myLocationStyle2.getLocationNavigationGravityline();
            if (locationNavigationGravityline != null) {
                bfVar.f30333m.a(locationNavigationGravityline.getWidth(), locationNavigationGravityline.getColor(), locationNavigationGravityline.getDestination());
            }
        }
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setOnCameraChangeListener(TencentMap.OnCameraChangeListener onCameraChangeListener) {
        ab abVar;
        ai aiVar;
        super.setOnCameraChangeListener(onCameraChangeListener);
        if (this.H || (abVar = this.F) == null || (aiVar = abVar.f30207b) == null) {
            return;
        }
        aiVar.a(onCameraChangeListener);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setOnCompassClickedListener(TencentMap.OnCompassClickedListener onCompassClickedListener) {
        ab abVar;
        ai aiVar;
        super.setOnCompassClickedListener(onCompassClickedListener);
        if (this.H || (abVar = this.F) == null || (aiVar = abVar.f30207b) == null) {
            return;
        }
        aiVar.a(onCompassClickedListener);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.map.sdk.comps.indoor.IIndoor
    public void setOnIndoorStateChangeListener(TencentMap.OnIndoorStateChangeListener onIndoorStateChangeListener) {
        ab abVar;
        ai aiVar;
        super.setOnIndoorStateChangeListener(onIndoorStateChangeListener);
        if (this.H || (abVar = this.F) == null || (aiVar = abVar.f30207b) == null) {
            return;
        }
        aiVar.a(onIndoorStateChangeListener);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setOnInfoWindowClickListener(TencentMap.OnInfoWindowClickListener onInfoWindowClickListener) {
        tz tzVar;
        super.setOnInfoWindowClickListener(onInfoWindowClickListener);
        if (this.H || (tzVar = this.M) == null) {
            return;
        }
        tzVar.a(onInfoWindowClickListener);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setOnMapClickListener(TencentMap.OnMapClickListener onMapClickListener) {
        ab abVar;
        ai aiVar;
        super.setOnMapClickListener(onMapClickListener);
        if (this.H || (abVar = this.F) == null || (aiVar = abVar.f30207b) == null) {
            return;
        }
        aiVar.a(onMapClickListener);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setOnMapFrameFinished(TencentMap.OnMapFrameFinishCallback onMapFrameFinishCallback) {
        tz tzVar;
        super.setOnMapFrameFinished(onMapFrameFinishCallback);
        if (this.H || (tzVar = this.M) == null) {
            return;
        }
        tzVar.a(onMapFrameFinishCallback);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setOnMapLongClickListener(TencentMap.OnMapLongClickListener onMapLongClickListener) {
        ab abVar;
        ai aiVar;
        super.setOnMapLongClickListener(onMapLongClickListener);
        if (this.H || (abVar = this.F) == null || (aiVar = abVar.f30207b) == null) {
            return;
        }
        aiVar.a(onMapLongClickListener);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setOnMapPoiClickListener(TencentMap.OnMapPoiClickListener onMapPoiClickListener) {
        super.setOnMapPoiClickListener(onMapPoiClickListener);
        if (this.H || this.F == null) {
            return;
        }
        py pyVar = this.f33933t;
        if (pyVar != null) {
            pyVar.f32278c = onMapPoiClickListener;
        }
        this.M.a(onMapPoiClickListener);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setOnMarkerClickListener(TencentMap.OnMarkerClickListener onMarkerClickListener) {
        tz tzVar;
        super.setOnMarkerClickListener(onMarkerClickListener);
        if (this.H || (tzVar = this.M) == null) {
            return;
        }
        tzVar.a(onMarkerClickListener);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setOnMarkerCollisionStatusListener(TencentMap.OnMarkerCollisionStatusListener onMarkerCollisionStatusListener) {
        tz tzVar;
        super.setOnMarkerCollisionStatusListener(onMarkerCollisionStatusListener);
        if (this.H || (tzVar = this.M) == null) {
            return;
        }
        tzVar.a(onMarkerCollisionStatusListener);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setOnMarkerDragListener(TencentMap.OnMarkerDragListener onMarkerDragListener) {
        tz tzVar;
        super.setOnMarkerDragListener(onMarkerDragListener);
        if (this.H || (tzVar = this.M) == null) {
            return;
        }
        tzVar.a(onMarkerDragListener);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.map.sdk.comps.mylocation.IMyLocation
    public void setOnMyLocationChangeListener(TencentMap.OnMyLocationChangeListener onMyLocationChangeListener) {
        super.setOnMyLocationChangeListener(onMyLocationChangeListener);
        if (this.H) {
            return;
        }
        aw();
        MyLocationConfig myLocationConfigBuild = MyLocationConfig.newBuilder(this.C).setMyLocationChangeListener(onMyLocationChangeListener).build();
        this.C = myLocationConfigBuild;
        bf bfVar = this.f33932s;
        TencentMap.OnMyLocationChangeListener myLocationChangeListener = myLocationConfigBuild.getMyLocationChangeListener();
        if (myLocationChangeListener != null) {
            bfVar.f30326f = new WeakReference<>(myLocationChangeListener);
        }
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setOnPolygonClickListener(TencentMap.OnPolygonClickListener onPolygonClickListener) {
        tz tzVar;
        super.setOnPolygonClickListener(onPolygonClickListener);
        if (this.H || (tzVar = this.M) == null) {
            return;
        }
        tzVar.a(onPolygonClickListener);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setOnPolylineClickListener(TencentMap.OnPolylineClickListener onPolylineClickListener) {
        tz tzVar;
        super.setOnPolylineClickListener(onPolylineClickListener);
        if (this.H || (tzVar = this.M) == null) {
            return;
        }
        tzVar.a(onPolylineClickListener);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setOnScaleViewChangedListener(TencentMap.OnScaleViewChangedListener onScaleViewChangedListener) {
        ab abVar;
        ai aiVar;
        super.setOnScaleViewChangedListener(onScaleViewChangedListener);
        if (this.H || (abVar = this.F) == null || (aiVar = abVar.f30207b) == null) {
            return;
        }
        aiVar.a(onScaleViewChangedListener);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setOnTapMapViewInfoWindowHidden(boolean z16) {
        ab abVar;
        ai aiVar;
        super.setOnTapMapViewInfoWindowHidden(z16);
        if (this.H || (abVar = this.F) == null || (aiVar = abVar.f30207b) == null) {
            return;
        }
        aiVar.g(z16);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setOnTrafficEventClickListener(TencentMap.OnTrafficEventClickListener onTrafficEventClickListener) {
        ab abVar;
        ai aiVar;
        super.setOnTrafficEventClickListener(onTrafficEventClickListener);
        if (this.H || (abVar = this.F) == null || (aiVar = abVar.f30207b) == null) {
            return;
        }
        aiVar.a(onTrafficEventClickListener);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setOnVectorOverlayClickListener(TencentMap.OnVectorOverlayClickListener onVectorOverlayClickListener) {
        tz tzVar;
        super.setOnVectorOverlayClickListener(onVectorOverlayClickListener);
        if (this.H || (tzVar = this.M) == null) {
            return;
        }
        tzVar.f33689as.O = onVectorOverlayClickListener;
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setOverSeaEnable(boolean z16) {
        super.setOverSeaEnable(z16);
        tz tzVar = this.M;
        if (tzVar != null) {
            tzVar.m(z16);
        }
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setOverSeaTileProvider(OverSeaTileProvider overSeaTileProvider) {
        ne neVar;
        az azVar;
        super.setOverSeaTileProvider(overSeaTileProvider);
        if (this.H || (neVar = this.f33928o) == null || (azVar = neVar.f31953o) == null) {
            return;
        }
        azVar.a(overSeaTileProvider);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setPadding(int i16, int i17, int i18, int i19) {
        super.setPadding(i16, i17, i18, i19);
        bg bgVar = this.f33930q;
        if (bgVar != null) {
            bgVar.a(i16, i17, i18, i19, false);
        }
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setPointToCenter(int i16, int i17) {
        ey projection;
        super.setPointToCenter(i16, i17);
        if (this.H || this.F == null || (projection = getProjection()) == null) {
            return;
        }
        this.F.a(CameraUpdateFactory.newLatLng(projection.fromScreenLocation(new Point(i16, i17))));
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setPoisEnabled(boolean z16) {
        ab abVar;
        ai aiVar;
        super.setPoisEnabled(z16);
        if (this.H || (abVar = this.F) == null || (aiVar = abVar.f30207b) == null) {
            return;
        }
        aiVar.i(z16);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setRestrictBounds(LatLngBounds latLngBounds, RestrictBoundsFitMode restrictBoundsFitMode) {
        ab abVar;
        super.setRestrictBounds(latLngBounds, restrictBoundsFitMode);
        if (this.H || (abVar = this.F) == null) {
            return;
        }
        int iOrdinal = restrictBoundsFitMode == null ? 0 : restrictBoundsFitMode.ordinal();
        ai aiVar = abVar.f30207b;
        if (aiVar != null) {
            aiVar.a(latLngBounds, iOrdinal);
        }
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setSatelliteEnabled(boolean z16) {
        super.setSatelliteEnabled(z16);
        if (z16) {
            setMapType(1011);
        } else {
            setMapType(1000);
        }
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setSceneByTag(String str) {
        ne neVar;
        super.setSceneByTag(str);
        if (this.H || (neVar = this.f33928o) == null) {
            return;
        }
        neVar.f30440e.f31184c = str;
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setTencentMapGestureListener(TencentMapGestureListener tencentMapGestureListener) {
        super.setTencentMapGestureListener(tencentMapGestureListener);
        addTencentMapGestureListener(tencentMapGestureListener);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setTrafficEnabled(boolean z16) {
        ab abVar;
        ai aiVar;
        super.setTrafficEnabled(z16);
        if (this.H || (abVar = this.F) == null || (aiVar = abVar.f30207b) == null) {
            return;
        }
        aiVar.a(z16);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setTrafficMode(int i16, int i17) {
        super.setTrafficMode(i16, i17);
        if (this.H || this.F == null) {
            return;
        }
        tk tkVar = this.f33928o.f31947i;
        tkVar.b(tkVar.new AnonymousClass2(i16, i17));
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void showBuilding(boolean z16) {
        super.showBuilding(z16);
        tk tkVar = this.f33928o.f31947i;
        if (tkVar != null) {
            tkVar.a(tkVar.new AnonymousClass45(z16));
        }
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void snapshot(TencentMap.SnapshotReadyCallback snapshotReadyCallback, Bitmap.Config config, int i16) {
        ai aiVar;
        super.snapshot(snapshotReadyCallback, config, i16);
        ab abVar = this.F;
        if (abVar == null || (aiVar = abVar.f30207b) == null || snapshotReadyCallback == null) {
            return;
        }
        abVar.f30208c = snapshotReadyCallback;
        Handler handler = abVar.f30209d;
        if (aiVar != null) {
            aiVar.a(handler, config, i16);
        }
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void stopAnimation() {
        ab abVar;
        ai aiVar;
        super.stopAnimation();
        if (this.H || (abVar = this.F) == null || (aiVar = abVar.f30207b) == null) {
            return;
        }
        aiVar.d();
    }

    public final float t() {
        return this.f33928o.f31949k.A.f33825b.f33859l;
    }

    public final void u() {
        w wVar = this.f33928o.f31959u;
        if (wVar == null) {
            return;
        }
        wVar.c();
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void updateVectorOverlay(VectorOverlay vectorOverlay, VectorOverlayProvider vectorOverlayProvider) {
        ne neVar;
        super.updateVectorOverlay(vectorOverlay, vectorOverlayProvider);
        if (this.H || (neVar = this.f33928o) == null) {
            return;
        }
        if (neVar.f31947i != null) {
            if (vectorOverlayProvider instanceof AggregationOverlayProvider) {
                nk nkVar = (nk) neVar.f31951m.a(nk.class, ((nk) vectorOverlay).b());
                if (nkVar != null) {
                    nkVar.a((nk) new nl((AggregationOverlayProvider) vectorOverlayProvider));
                } else {
                    neVar.a(vectorOverlayProvider);
                }
            } else if (vectorOverlayProvider instanceof GradientVectorOverlayProvider) {
                nw nwVar = (nw) neVar.f31951m.a(nw.class, ((nw) vectorOverlay).b());
                if (nwVar != null) {
                    nwVar.a((nw) new ny((GradientVectorOverlayProvider) vectorOverlayProvider));
                } else {
                    neVar.a(vectorOverlayProvider);
                }
            } else if (vectorOverlayProvider instanceof ArcLineOverlayProvider) {
                nn nnVar = (nn) neVar.f31951m.a(nn.class, ((nn) vectorOverlay).b());
                if (nnVar != null) {
                    nnVar.a((nn) new np((ArcLineOverlayProvider) vectorOverlayProvider));
                } else {
                    neVar.a(vectorOverlayProvider);
                }
            } else if (vectorOverlayProvider instanceof DotScatterPlotOverlayProvider) {
                of ofVar = (of) neVar.f31951m.a(of.class, ((of) vectorOverlay).b());
                if (ofVar != null) {
                    ofVar.a((of) new oh(neVar.f31947i.A(), (DotScatterPlotOverlayProvider) vectorOverlayProvider));
                } else {
                    neVar.a(vectorOverlayProvider);
                }
            } else if (vectorOverlayProvider instanceof BitmapScatterPlotOverlayProvider) {
                of ofVar2 = (of) neVar.f31951m.a(of.class, ((of) vectorOverlay).b());
                if (ofVar2 != null) {
                    ofVar2.a((of) new oh(neVar.f31947i.A(), (BitmapScatterPlotOverlayProvider) vectorOverlayProvider));
                } else {
                    neVar.a(vectorOverlayProvider);
                }
            } else if (vectorOverlayProvider instanceof TrailOverlayProvider) {
                oi oiVar = (oi) neVar.f31951m.a(oi.class, ((oi) vectorOverlay).b());
                if (oiVar != null) {
                    oiVar.a((oi) new ok((TrailOverlayProvider) vectorOverlayProvider));
                } else {
                    neVar.a(vectorOverlayProvider);
                }
            } else if (vectorOverlayProvider instanceof GLModelOverlayProvider) {
                ns nsVar = (ns) neVar.f31951m.a(ns.class, ((ns) vectorOverlay).b());
                if (nsVar != null) {
                    nsVar.a((ns) new nr((GLModelOverlayProvider) vectorOverlayProvider));
                } else {
                    neVar.a(vectorOverlayProvider);
                }
            }
        }
        o();
    }

    public final float v() {
        return this.f33928o.f31949k.h();
    }

    public final float w() {
        return this.f33928o.f31949k.i();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    /* renamed from: x */
    public final ey getProjection() {
        ne neVar;
        return (this.H || (neVar = this.f33928o) == null) ? new x() : neVar.f31954p;
    }

    public final void y() {
        this.f33928o.f31949k.f30256o.e();
    }

    public final String z() {
        ne neVar = this.f33928o;
        if (neVar != null) {
            return neVar.H();
        }
        return null;
    }

    private static boolean b(GeoPoint geoPoint) {
        return eq.f30815a.contains(geoPoint.getLongitudeE6(), geoPoint.getLatitudeE6());
    }

    private String c(GeoPoint geoPoint) {
        return this.f33928o.a(geoPoint);
    }

    private synchronized void e(ez ezVar) {
        this.f33928o.f31951m.a(ezVar);
        this.f33928o.f31963y = true;
    }

    private void k(boolean z16) {
        ad adVar;
        ne neVar = this.f33928o;
        if (neVar == null || (adVar = neVar.f31949k) == null) {
            return;
        }
        adVar.L = z16;
    }

    @Override // com.tencent.mapsdk.internal.bl
    public final void a(Bundle bundle) throws SecurityException {
        ne neVar;
        sj sjVar;
        super.a(bundle);
        sm.a().a(this.f33928o.getContext());
        bj.a().a(this.f33928o.O());
        bg bgVar = new bg(this.f33928o, this.M.getMapRenderView(), this.f33928o.f30437b);
        this.f33930q = bgVar;
        this.D = new af(bgVar);
        this.F = new ab(this.f33930q);
        this.L = new TencentMapPro(this.f33930q, this.D);
        this.f33933t = new py(this.f33928o);
        this.G = new ae(this.f33930q.f30345d);
        AnonymousClass1 anonymousClass1 = new bk.a() { // from class: com.tencent.mapsdk.vector.VectorMap.1
            public AnonymousClass1() {
            }

            @Override // com.tencent.mapsdk.internal.bk.a
            public final void a() {
                VectorMap.this.aw();
                if (VectorMap.this.C.isMyLocationEnabled()) {
                    VectorMap.this.setMyLocationEnabled(true);
                }
                Location myLocation = VectorMap.this.getMyLocation();
                if (myLocation != null) {
                    VectorMap.this.animateCamera(CameraUpdateFactory.newLatLng(new LatLng(myLocation.getLatitude(), myLocation.getLongitude())));
                }
            }
        };
        bk bkVar = this.f33930q.f30345d;
        sl slVar = bkVar.f30416c;
        if (slVar != null) {
            slVar.f32876d = anonymousClass1;
        }
        ne neVar2 = this.f33928o;
        bi biVar = neVar2.f31951m;
        TencentMapOptions tencentMapOptions = neVar2.f30437b;
        if (tencentMapOptions != null && tencentMapOptions.getExtSurface() != null && (sjVar = bkVar.f30417d) != null) {
            List<sj.c> list = sjVar.f32838r;
            if (list != null && biVar != null) {
                list.add(biVar);
            }
            int extSurfaceWidth = tencentMapOptions.getExtSurfaceWidth();
            int extSurfaceHeight = tencentMapOptions.getExtSurfaceHeight();
            ViewGroup viewGroupAc = bkVar.f30415b.ac();
            if (viewGroupAc != null) {
                viewGroupAc.measure(View.MeasureSpec.makeMeasureSpec(extSurfaceWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(extSurfaceHeight, 1073741824));
            }
            bkVar.b(extSurfaceWidth, extSurfaceHeight);
        }
        if (CustomLocationProvider.getInstance().hasLocationSource()) {
            setLocationSource(CustomLocationProvider.getInstance().getLocationSource());
            CustomLocationProvider.getInstance().requestLatestLocation();
        }
        qa qaVar = new qa(this.f33930q);
        this.f33931r = qaVar;
        ne neVar3 = this.f33928o;
        qaVar.f32290a.a((qa.a) neVar3.f31951m, neVar3.f30437b);
        Iterator<qa.b> it = this.f33934u.keySet().iterator();
        while (it.hasNext()) {
            this.f33931r.a(it.next());
        }
        this.f33934u.clear();
        qa qaVar2 = this.f33931r;
        lb.a(la.Y, qaVar2.b());
        Iterator<AsyncTask> it5 = qaVar2.f32291b.iterator();
        while (it5.hasNext()) {
            it5.next().execute(new Object[0]);
        }
        tr trVar = qaVar2.f32292d;
        if (trVar != null && (neVar = trVar.f33689as) != null) {
            neVar.f30440e.s().a();
        }
        addOnMapLoadedCallback(this.f33928o.f30437b.getOnMapLoadedCallback());
        this.K = true;
    }

    private void c(boolean z16) {
        if (z16) {
            ne neVar = this.f33928o;
            tk tkVar = neVar.f31947i;
            if (tkVar != null) {
                tkVar.l();
                neVar.f31957s = true;
                return;
            }
            return;
        }
        ne neVar2 = this.f33928o;
        tk tkVar2 = neVar2.f31947i;
        if (tkVar2 != null) {
            tkVar2.m();
            neVar2.f31957s = false;
        }
    }

    private synchronized void d(ez ezVar) {
        this.f33928o.f31951m.a(ezVar);
        this.f33928o.f31963y = true;
    }

    private void h(int i16) {
        ad adVar = this.f33928o.f31949k;
        adVar.a(i16, (Runnable) adVar.new AnonymousClass4());
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setCameraCenterProportion(float f16, float f17, boolean z16) {
        ab abVar;
        ai aiVar;
        super.setCameraCenterProportion(f16, f17, z16);
        if (this.H || (abVar = this.F) == null || (aiVar = abVar.f30207b) == null) {
            return;
        }
        aiVar.a(f16, f17, z16);
    }

    private void b(int i16) {
        this.f33928o.f31949k.a(i16);
    }

    private String g(GeoPoint geoPoint) {
        tk tkVar = this.f33928o.f31947i;
        if (tkVar != null) {
            return (String) tkVar.a(tkVar.new AnonymousClass168(geoPoint), (tk.AnonymousClass168) null);
        }
        return null;
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void animateCamera(CameraUpdate cameraUpdate, TencentMap.CancelableCallback cancelableCallback) {
        ab abVar;
        super.animateCamera(cameraUpdate, cancelableCallback);
        if (this.H || (abVar = this.F) == null || abVar.b()) {
            return;
        }
        this.F.a(cameraUpdate, 500L, cancelableCallback);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setPadding(int i16, int i17, int i18, int i19, boolean z16) {
        super.setPadding(i16, i17, i18, i19, z16);
        bg bgVar = this.f33930q;
        if (bgVar != null) {
            bgVar.a(i16, i17, i18, i19, z16);
        }
    }

    private void i(int i16, int i17) {
        tk tkVar = this.f33928o.f31947i;
        if (tkVar != null) {
            tkVar.a(tkVar.new AnonymousClass29(i16, i17));
        }
    }

    private void l(boolean z16) {
        ad adVar;
        ne neVar = this.f33928o;
        if (neVar == null || (adVar = neVar.f31949k) == null) {
            return;
        }
        adVar.M = z16;
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.map.sdk.comps.indoor.IIndoor
    public void setIndoorFloor(String str, String str2) {
        ab abVar;
        super.setIndoorFloor(str, str2);
        if (this.H || (abVar = this.F) == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        abVar.f30207b.a(str, str2);
    }

    private void f(int i16) {
        this.f33928o.a(i16);
    }

    private void b(float f16, float f17) {
        this.f33928o.f31949k.b(f16, f17, true);
    }

    private void f(GeoPoint geoPoint) {
        a(geoPoint, s());
    }

    private void g(boolean z16) {
        this.f33928o.f31947i.g(z16);
    }

    private qr h(GeoPoint geoPoint) {
        tk tkVar = this.f33928o.f31947i;
        if (geoPoint == null) {
            geoPoint = new GeoPoint();
        }
        return (qr) tkVar.a(tkVar.new AnonymousClass165(geoPoint), (tk.AnonymousClass165) null);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void animateCamera(CameraUpdate cameraUpdate, long j16, TencentMap.CancelableCallback cancelableCallback) {
        ab abVar;
        super.animateCamera(cameraUpdate, j16, cancelableCallback);
        if (this.H || (abVar = this.F) == null || abVar.b()) {
            return;
        }
        this.F.a(cameraUpdate, j16, cancelableCallback);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void snapshot(TencentMap.SnapshotReadyCallback snapshotReadyCallback, Bitmap.Config config) {
        super.snapshot(snapshotReadyCallback, config);
        snapshot(snapshotReadyCallback, config, 0);
    }

    private void e(int i16, int i17) {
        tk tkVar = this.f33928o.f31947i;
        if (tkVar != null) {
            if (i17 < 0) {
                i17 = 0;
            }
            if (i17 > 255) {
                i17 = 255;
            }
            int i18 = 255 - i17;
            if (i18 == 0) {
                i18 = 1;
            }
            tkVar.a(tkVar.new AnonymousClass110(i16, i18));
        }
    }

    private void f(int i16, int i17) {
        ne neVar = this.f33928o;
        if (neVar != null) {
            neVar.H = i16;
            neVar.G = i17;
        }
    }

    private void i(boolean z16) {
        ad adVar = this.f33928o.f31949k;
        adVar.G = z16;
        adVar.f30267z.i().b(adVar.G);
    }

    private void d(GeoPoint geoPoint) {
        this.f33928o.f31949k.a(geoPoint.getLatitudeE6(), geoPoint.getLongitudeE6(), 1);
    }

    @Override // com.tencent.mapsdk.internal.bl, com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void snapshot(TencentMap.SnapshotReadyCallback snapshotReadyCallback) {
        super.snapshot(snapshotReadyCallback);
        snapshot(snapshotReadyCallback, Bitmap.Config.ARGB_8888);
    }

    private void b(ez ezVar) {
        this.f33928o.f31951m.a(ezVar);
        this.f33928o.f31963y = true;
    }

    @Deprecated
    private void g(int i16, int i17) {
        tk tkVar = this.f33928o.f31947i;
        if (tkVar != null) {
            tkVar.b(i16, i17);
        }
    }

    private void c(ez ezVar) {
        this.f33928o.f31951m.a(ezVar);
        this.f33928o.f31963y = true;
    }

    private void e(boolean z16) {
        tk tkVar = this.f33928o.f31947i;
        if (0 != tkVar.f33082e) {
            tkVar.a(tkVar.new AnonymousClass178(z16));
        }
    }

    private void f(boolean z16) {
        this.f33928o.e(z16);
    }

    private void h(boolean z16) {
        this.f33928o.K.f32586f.j(z16);
    }

    private int f(String str) {
        tk tkVar;
        ne neVar = this.f33928o;
        if (neVar == null || (tkVar = neVar.f31947i) == null) {
            return -1;
        }
        return ((Integer) tkVar.a((CallbackRunnable<tk.AnonymousClass50>) tkVar.new AnonymousClass50(str), (tk.AnonymousClass50) (-1))).intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean i(com.tencent.map.lib.models.GeoPoint r12) {
        /*
            r11 = this;
            com.tencent.mapsdk.internal.ne r0 = r11.f33928o
            com.tencent.mapsdk.internal.ad r0 = r0.f31949k
            r1 = 1
            if (r12 != 0) goto L8
            return r1
        L8:
            android.graphics.Rect r2 = r0.r()
            r3 = 0
            if (r2 == 0) goto L1c
            int r4 = r12.getLongitudeE6()
            int r5 = r12.getLatitudeE6()
            boolean r2 = r2.contains(r4, r5)
            goto L1d
        L1c:
            r2 = r3
        L1d:
            com.tencent.mapsdk.internal.ey r4 = r0.B
            com.tencent.mapsdk.internal.v r5 = r0.A
            com.tencent.map.lib.models.GeoPoint r5 = r5.f33836m
            com.tencent.mapsdk.internal.fu r4 = r4.a(r5)
            com.tencent.mapsdk.internal.ey r5 = r0.B
            com.tencent.mapsdk.internal.fu r12 = r5.a(r12)
            android.graphics.Rect r5 = r0.C
            if (r5 == 0) goto L5b
            double r5 = r4.f30905a
            double r7 = r12.f30905a
            double r5 = r5 - r7
            double r5 = java.lang.Math.abs(r5)
            double r7 = r4.f30906b
            double r9 = r12.f30906b
            double r7 = r7 - r9
            double r7 = java.lang.Math.abs(r7)
            android.graphics.Rect r12 = r0.C
            int r12 = r12.width()
            double r9 = (double) r12
            int r12 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r12 > 0) goto L59
            android.graphics.Rect r12 = r0.C
            int r12 = r12.height()
            double r4 = (double) r12
            int r12 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r12 <= 0) goto L5b
        L59:
            r12 = r3
            goto L5c
        L5b:
            r12 = r1
        L5c:
            if (r2 != 0) goto L61
            if (r12 != 0) goto L61
            return r1
        L61:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.vector.VectorMap.i(com.tencent.map.lib.models.GeoPoint):boolean");
    }

    private void d(int i16) {
        tk tkVar = this.f33928o.f31947i;
        if (tkVar != null) {
            tkVar.a(tkVar.new AnonymousClass172(i16));
        }
    }

    @Override // com.tencent.mapsdk.internal.bl
    public final void g() {
        ai aiVar;
        super.g();
        if (this.H) {
            return;
        }
        ab abVar = this.F;
        if (abVar != null && (aiVar = abVar.f30207b) != null) {
            aiVar.m();
        }
        qa qaVar = this.f33931r;
        if (qaVar != null) {
            qaVar.a();
        }
        py pyVar = this.f33933t;
        if (pyVar != null) {
            pyVar.f32278c = null;
            pyVar.f32276a.clear();
            pyVar.f32279d.clear();
        }
        sm.a();
        ae aeVar = this.G;
        if (aeVar != null) {
            if (aeVar.f30295a != null) {
                aeVar.f30295a = null;
            }
            this.G = null;
        }
        ab abVar2 = this.F;
        if (abVar2 != null) {
            if (abVar2.f30207b != null) {
                abVar2.f30207b = null;
            }
            this.F = null;
        }
        if (this.E != null) {
            this.E = null;
        }
        af afVar = this.D;
        if (afVar != null) {
            if (afVar.f30296a != null) {
                afVar.f30296a = null;
            }
            this.D = null;
        }
        bf bfVar = this.f33932s;
        if (bfVar != null) {
            bfVar.f30324d = false;
            bfVar.a();
            Circle circle = bfVar.f30325e;
            if (circle != null) {
                circle.remove();
                bfVar.f30325e = null;
            }
            LocationSource locationSource = bfVar.f30322b;
            if (locationSource != null) {
                locationSource.deactivate();
                bfVar.f30322b = null;
            }
            LocationRegion.LocationRegionChangedListener regionChangedListener = NetManager.getInstance().getRegionChangedListener();
            if (regionChangedListener != null) {
                Iterator<WeakReference<LocationRegion.LocationRegionChangedListener>> it = bfVar.f30328h.iterator();
                while (it.hasNext()) {
                    if (it.next().get() != regionChangedListener) {
                        it.remove();
                    }
                }
            }
            this.f33932s = null;
        }
        bg bgVar = this.f33930q;
        if (bgVar != null) {
            if (bgVar.f30343b != null) {
                ((VectorMap) bgVar.f30343b.e_).b(bgVar.f30352k);
                bgVar.f30343b.l();
                bgVar.f30343b = null;
            }
            if (bgVar.f30344c != null) {
                bgVar.f30344c = null;
            }
            hl.a aVar = hl.f31209b;
            if (aVar != null) {
                aVar.c();
            }
            this.f33930q = null;
        }
        this.f33934u.clear();
        this.H = true;
    }

    private void h(int i16, int i17) {
        this.f33928o.a(i16, i17);
    }

    private void b(fj fjVar) {
        ad adVar = this.f33928o.f31949k;
        synchronized (adVar.f30258q) {
            adVar.f30258q.remove(fjVar);
        }
    }

    private void e(String str) {
        this.f33928o.b(str);
    }

    private boolean h(float f16, float f17) {
        py pyVar;
        SubPoi subPoiA;
        px.d dVar;
        List<px.d> list;
        TappedElement tappedElementA = a(f16, f17);
        if (tappedElementA != null && (pyVar = this.f33933t) != null && pyVar.f32278c != null && tappedElementA.type == 4) {
            long j16 = tappedElementA.itemId;
            Iterator<pw> it = pyVar.f32276a.iterator();
            while (true) {
                subPoiA = null;
                dVar = null;
                dVar = null;
                dVar = null;
                px.d dVar2 = null;
                if (!it.hasNext()) {
                    break;
                }
                pw next = it.next();
                px pxVar = next.f32226b;
                if (pxVar != null && (dVar = pxVar.f32245a) != null && (list = dVar.f32263j) != null) {
                    Iterator<px.d> it5 = list.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            break;
                        }
                        px.d next2 = it5.next();
                        if (((oc) next.f32225a.f32277b.f31951m.a(oc.class, next2.f32254a)) != null && r7.a() == j16) {
                            dVar2 = next2;
                            break;
                        }
                    }
                }
                if (dVar2 != null) {
                    subPoiA = pw.a(next.getId(), dVar2);
                    break;
                }
            }
            if (subPoiA != null) {
                pyVar.f32278c.onClicked(subPoiA);
                return true;
            }
        }
        return false;
    }

    private void c(int i16) {
        this.f33928o.f31949k.a(i16);
    }

    private void d(float f16) {
        this.N = f16;
        ne neVar = this.f33928o;
        if (neVar != null) {
            neVar.a(f16);
            if (this.P != 2 || ae()) {
                return;
            }
            b(this.N);
        }
    }

    private void e(GeoPoint geoPoint) {
        boolean zContains;
        if (geoPoint == null) {
            zContains = false;
        } else {
            int latitudeE6 = geoPoint.getLatitudeE6();
            zContains = GeometryConstants.BOUNDARY_WORLD.contains(geoPoint.getLongitudeE6(), latitudeE6);
        }
        if (zContains) {
            this.f33928o.f31949k.a(geoPoint, (Runnable) null);
        }
    }

    @Override // com.tencent.mapsdk.internal.bl
    public final void f() {
        py pyVar;
        if (this.H || this.F == null || (pyVar = this.f33933t) == null) {
            return;
        }
        this.M.b(pyVar);
    }

    private void c(Rect rect, Rect rect2) {
        this.f33928o.f31949k.c(rect, rect2);
    }

    private void b(fe feVar) {
        ad adVar = this.f33928o.f31949k;
        synchronized (adVar.f30259r) {
            adVar.f30259r.remove(feVar);
        }
    }

    private boolean f(float f16, float f17) {
        bi biVar = this.f33928o.f31951m;
        TappedElement tappedElementA = biVar.f30399a.i().a(f16, f17);
        if (tappedElementA == null || tappedElementA.type != 3) {
            return false;
        }
        fa faVar = biVar.f30402d;
        if (faVar == null) {
            return true;
        }
        faVar.o_();
        return true;
    }

    private void d(boolean z16) {
        tk tkVar = this.f33928o.f31947i;
        if (tkVar == null || tkVar.f33082e == 0) {
            return;
        }
        tkVar.a(tkVar.new AnonymousClass171(z16));
    }

    private void c(float f16, float f17) {
        this.f33928o.f31949k.a(f16, f17, true);
    }

    private static float e(int i16) {
        return v.b.a(i16);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:138:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x00ee A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean e(float r12, float r13) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.vector.VectorMap.e(float, float):boolean");
    }

    private void d(float f16, float f17) {
        ne neVar = this.f33928o;
        if (neVar != null) {
            ad adVar = neVar.f31949k;
            adVar.E = f16;
            adVar.F = f17;
        }
    }

    public final void b(fq fqVar) {
        this.f33928o.f31949k.b(fqVar);
    }

    public final void c(float f16) {
        this.f33928o.f31949k.a(f16);
    }

    private void j(boolean z16) {
        this.f33929p = z16;
        this.f33928o.j(z16);
    }

    private void b(fg fgVar) {
        ad adVar = this.f33928o.f31949k;
        if (adVar.f30260s != null) {
            synchronized (adVar.f30261t) {
                adVar.f30260s.remove(fgVar);
            }
        }
    }

    private void c(float f16, float f17, boolean z16) {
        ad adVar = this.f33928o.f31949k;
        adVar.N = true;
        adVar.a(f16, f17, z16);
    }

    private void d(String str) {
        this.f33928o.a(str);
    }

    @Override // com.tencent.mapsdk.internal.bl
    public final void d() {
        ab abVar;
        if (this.H || (abVar = this.F) == null) {
            return;
        }
        ai aiVar = abVar.f30207b;
        if (aiVar != null) {
            aiVar.n();
        }
        this.I = true;
    }

    private void c(double d16) {
        this.f33928o.f31949k.a((float) d16);
    }

    public final void b(float f16) {
        this.f33928o.f31949k.b(f16);
    }

    public final void c(int i16, int i17) {
        this.f33928o.b(i16, i17);
    }

    private void c(String str) {
        tk tkVar = this.f33928o.f31947i;
        if (tkVar == null || 0 == tkVar.f33082e) {
            return;
        }
        tkVar.a(tkVar.new AnonymousClass154(str));
    }

    public final void b(boolean z16) {
        this.f33928o.a(z16);
    }

    private boolean b(String str, byte[] bArr) {
        oq oqVar;
        w wVar = this.f33928o.f31959u;
        if (wVar == null || (oqVar = wVar.f33871b) == null) {
            return false;
        }
        return w.a(new File(oqVar.e()), str, bArr, wVar.f33874e);
    }

    @Override // com.tencent.mapsdk.internal.bl
    public final void c() {
        ab abVar;
        if (this.H || (abVar = this.F) == null) {
            return;
        }
        ai aiVar = abVar.f30207b;
        if (aiVar != null) {
            aiVar.j();
        }
        this.I = false;
    }

    private void b(fk fkVar) {
        ad adVar = this.f33928o.f31949k;
        synchronized (adVar.f30265x) {
            adVar.f30265x.remove(fkVar);
        }
    }

    private void b(fo foVar) {
        this.f33928o.f31949k.b(foVar);
    }

    private void b(fm fmVar) {
        this.f33928o.f31949k.b(fmVar);
    }

    private void b(fl flVar) {
        ad adVar = this.f33928o.f31949k;
        synchronized (adVar.f30262u) {
            adVar.f30262u.remove(flVar);
        }
    }

    @Override // com.tencent.mapsdk.internal.bl
    public final boolean a() {
        return (!this.K || this.I || this.H) ? false : true;
    }

    private static boolean a(GeoPoint geoPoint) {
        if (geoPoint == null) {
            return false;
        }
        int latitudeE6 = geoPoint.getLatitudeE6();
        return GeometryConstants.BOUNDARY_WORLD.contains(geoPoint.getLongitudeE6(), latitudeE6);
    }

    private void a(oq oqVar) {
        ne neVar = this.f33928o;
        if (neVar != null) {
            neVar.a(oqVar);
        }
    }

    private void b(ph phVar) {
        this.f33928o.f31949k.b(phVar);
    }

    private void a(float f16, float f17, boolean z16) {
        this.f33928o.f31949k.b(f16, f17, z16);
    }

    private void b(fr frVar) {
        this.f33928o.f31949k.b(frVar);
    }

    private boolean a(String str) {
        tk tkVar = this.f33928o.f31947i;
        if (tkVar == null) {
            return false;
        }
        return ((Boolean) tkVar.a((CallbackRunnable<tk.AnonymousClass115>) tkVar.new AnonymousClass115(str), (tk.AnonymousClass115) Boolean.FALSE)).booleanValue();
    }

    private void b(rt rtVar) {
        List<rt> list;
        rw rwVar = this.f33928o.f31950l;
        if (rwVar == null || rtVar == null || (list = rwVar.f32719b.f32709a) == null) {
            return;
        }
        list.remove(rtVar);
    }

    private void a(ez ezVar) {
        this.f33928o.f31951m.a(ezVar);
        this.f33928o.f31963y = true;
    }

    private boolean g(float f16, float f17) {
        WeakReference<TencentMap.OnMyLocationClickListener> weakReference;
        TencentMap.OnMyLocationClickListener onMyLocationClickListener;
        bf bfVar = this.f33932s;
        boolean z16 = false;
        if (bfVar != null) {
            TappedElement tappedElementA = bfVar.f30333m.f31951m.f30399a.i().a(f16, f17);
            if (tappedElementA != null && tappedElementA.type == 6) {
                z16 = true;
            }
            if (z16 && (weakReference = bfVar.f30327g) != null && (onMyLocationClickListener = weakReference.get()) != null) {
                LatLng latLng = new LatLng();
                Location location = bfVar.f30330j;
                if (location != null) {
                    latLng.setAltitude(location.getAltitude());
                    latLng.setLongitude(bfVar.f30330j.getLongitude());
                    latLng.setLatitude(bfVar.f30330j.getLatitude());
                }
                return onMyLocationClickListener.onMyLocationClicked(latLng);
            }
        }
        return z16;
    }

    private void b(PolygonInfo polygonInfo) {
        this.f33928o.b(polygonInfo);
    }

    private void a(fj fjVar) {
        ad adVar = this.f33928o.f31949k;
        if (fjVar != null) {
            synchronized (adVar.f30258q) {
                if (!adVar.f30258q.contains(fjVar)) {
                    adVar.f30258q.add(fjVar);
                }
            }
        }
    }

    private void b(Rect rect, Rect rect2) {
        this.f33928o.f31949k.b(rect, rect2);
    }

    private void b(GeoPoint geoPoint, Runnable runnable) {
        this.f33928o.f31949k.a(geoPoint, runnable);
    }

    private void a(fe feVar) {
        ad adVar = this.f33928o.f31949k;
        if (feVar != null) {
            synchronized (adVar.f30259r) {
                if (!adVar.f30259r.contains(feVar)) {
                    adVar.f30259r.add(feVar);
                }
            }
        }
    }

    private void b(float f16, float f17, boolean z16) {
        this.f33928o.f31949k.a(f16, f17, z16);
    }

    private void b(Rect rect) {
        this.f33928o.f31949k.b(rect);
    }

    private void b(double d16) {
        this.f33928o.f31949k.a((360.0d - d16) % 360.0d, r1.i(), true);
    }

    public final void a(fq fqVar) {
        this.f33928o.f31949k.a(fqVar);
    }

    private void a(fg fgVar) {
        ad adVar = this.f33928o.f31949k;
        if (fgVar != null) {
            if (adVar.f30260s == null) {
                adVar.f30260s = new ArrayList();
            }
            synchronized (adVar.f30261t) {
                if (!adVar.f30260s.contains(fgVar)) {
                    adVar.f30260s.add(fgVar);
                }
            }
        }
    }

    private void b(fb fbVar) {
        az azVar;
        ne neVar = this.f33928o;
        if (neVar == null || (azVar = neVar.f31953o) == null) {
            return;
        }
        azVar.b(fbVar);
    }

    private void b(String str) {
        this.f33928o.f31947i.b(str);
    }

    public final void b(int i16, int i17) {
        this.f33928o.f31949k.a(i16, i17);
    }

    public final void a(int i16, int i17) {
        this.f33928o.f31949k.a(i16, i17, 1);
    }

    private void b(ba baVar) {
        ad adVar = this.f33928o.f31949k;
        if (adVar.f30263v != null) {
            synchronized (adVar.f30264w) {
                adVar.f30263v.remove(baVar);
            }
        }
    }

    public final void a(float f16) {
        this.f33928o.f31949k.a(f16);
    }

    public final void a(double d16) {
        this.f33928o.f31949k.c(d16);
    }

    private void b(int i16, float f16) {
        tk tkVar = this.f33928o.f31947i;
        if (tkVar != null) {
            tkVar.a(i16, f16);
        }
    }

    private boolean a(String str, byte[] bArr) {
        oq oqVar;
        w wVar = this.f33928o.f31959u;
        if (wVar == null || (oqVar = wVar.f33871b) == null) {
            return false;
        }
        return w.a(new File(oqVar.c()), str, bArr, wVar.f33873d);
    }

    private void b(fi fiVar) {
        this.f33928o.b(fiVar);
    }

    private void b(oz ozVar) {
        this.f33928o.b(ozVar);
    }

    @Override // com.tencent.mapsdk.internal.bl
    public final void b() {
        py pyVar;
        if (this.H || this.F == null || (pyVar = this.f33933t) == null) {
            return;
        }
        this.M.a(pyVar);
    }

    private void a(fk fkVar) {
        ad adVar = this.f33928o.f31949k;
        if (fkVar != null) {
            synchronized (adVar.f30265x) {
                if (!adVar.f30265x.contains(fkVar)) {
                    adVar.f30265x.add(fkVar);
                }
            }
        }
    }

    private void b(qa.b bVar) {
        if (bVar == null) {
            return;
        }
        qa qaVar = this.f33931r;
        if (qaVar != null) {
            qaVar.b(bVar);
        } else {
            this.f33934u.remove(bVar);
        }
    }

    private void a(fo foVar) {
        this.f33928o.f31949k.a(foVar);
    }

    public final void a(fm fmVar) {
        this.f33928o.f31949k.a(fmVar);
    }

    private void a(fl flVar) {
        ad adVar = this.f33928o.f31949k;
        if (flVar != null) {
            synchronized (adVar.f30262u) {
                if (!adVar.f30262u.contains(flVar)) {
                    adVar.f30262u.add(flVar);
                }
            }
        }
    }

    public final void a(fr frVar) {
        this.f33928o.f31949k.a(frVar);
    }

    private void a(ph phVar) {
        this.f33928o.f31949k.a(phVar);
    }

    public final void a(fa faVar) {
        this.f33928o.f31951m.f30402d = faVar;
    }

    private void a(ez ezVar, int i16, int i17, fp fpVar) {
        ne neVar = this.f33928o;
        Rect bound = ezVar.getBound(neVar.f31954p);
        if (bound == null || i16 <= 0 || i17 <= 0 || fpVar == null) {
            return;
        }
        neVar.f31960v.a(ezVar, bound, fpVar, i16, i17);
    }

    private void a(Rect rect, int i16, int i17, fp fpVar) {
        ne neVar = this.f33928o;
        if (rect == null) {
            rect = neVar.f31949k.q();
        }
        Rect rect2 = rect;
        if (rect2 == null || i16 <= 0 || i17 <= 0 || fpVar == null) {
            return;
        }
        neVar.f31960v.a(null, rect2, fpVar, i16, i17);
    }

    private iw a(int i16, Object obj, Object obj2) {
        ad adVar = this.f33928o.f31949k;
        if (i16 == 0) {
            return jg.a((it) adVar, 0, 1);
        }
        if (i16 == 1) {
            return jg.a((it) adVar, (jk) new ik(), new Object[]{obj, obj2});
        }
        if (i16 == 2) {
            return jg.a(adVar, 3, Math.log10(((Number) obj).doubleValue()) / Math.log10(2.0d), Math.log10(((Number) obj2).doubleValue()) / Math.log10(2.0d));
        }
        if (i16 == 3) {
            return jg.a(adVar, 2, adVar.h(), (((Number) obj2).doubleValue() - ((Number) obj).doubleValue()) + adVar.h());
        }
        if (i16 != 4) {
            return null;
        }
        return jg.a(adVar, 4, adVar.i(), (((Number) obj2).doubleValue() - ((Number) obj).doubleValue()) + adVar.i());
    }

    private double a(Rect rect, Rect rect2) {
        Rect rect3 = new Rect(this.f33928o.f31949k.f30267z.j());
        if (rect2 != null) {
            rect3.left += rect2.left;
            rect3.right -= rect2.right;
            rect3.top += rect2.top;
            rect3.bottom -= rect2.bottom;
        }
        return r0.a(rect, rect3);
    }

    private void a(rt rtVar) {
        List<rt> list;
        rw rwVar = this.f33928o.f31950l;
        if (rwVar == null || rtVar == null || (list = rwVar.f32719b.f32709a) == null) {
            return;
        }
        list.add(rtVar);
    }

    private int a(PolygonInfo polygonInfo) {
        return this.f33928o.a(polygonInfo);
    }

    private int a(int i16, int i17, int i18, int i19, int i26, float f16) {
        ne neVar = this.f33928o;
        if (neVar.f31947i == null) {
            return -1;
        }
        if (i16 < 0) {
            i16 = 0;
        }
        if (i16 > 255) {
            i16 = 255;
        }
        if (i17 < 0) {
            i17 = 0;
        }
        if (i17 > 255) {
            i17 = 255;
        }
        if (i18 < 0) {
            i18 = 0;
        }
        if (i18 > 255) {
            i18 = 255;
        }
        if (i19 < 0) {
            i19 = 0;
        }
        if (i19 > 255) {
            i19 = 255;
        }
        MaskLayer maskLayer = new MaskLayer();
        maskLayer.color = new int[]{i16, i17, i18, 255 - i19};
        Rect rect = neVar.f31956r;
        if (rect != null) {
            maskLayer.width = rect.width();
            maskLayer.height = neVar.f31956r.height();
        }
        maskLayer.zIndex = f16;
        maskLayer.layer = i26;
        tk tkVar = neVar.f31947i;
        return ((Integer) tkVar.a((CallbackRunnable<tk.AnonymousClass109>) tkVar.new AnonymousClass109(maskLayer), (tk.AnonymousClass109) 0)).intValue();
    }

    private void a(List<MapRouteSection> list, List<GeoPoint> list2) {
        ne neVar = this.f33928o;
        if (neVar.C == null) {
            neVar.C = neVar.new d();
        }
        ne.d dVar = neVar.C;
        dVar.f31976a = list;
        dVar.f31977b = list2;
        ne.this.f31947i.a(list, list2);
    }

    private List<Integer> a(Rect rect, int i16) {
        tk tkVar = this.f33928o.f31947i;
        return (List) tkVar.a(tkVar.new AnonymousClass34(rect, i16), (tk.AnonymousClass34) null);
    }

    private AnnocationTextResult a(AnnocationText annocationText) {
        tk tkVar = this.f33928o.f31947i;
        return (AnnocationTextResult) tkVar.a(tkVar.new AnonymousClass33(annocationText), (tk.AnonymousClass33) null);
    }

    private void a(int i16, float f16) {
        ad adVar = this.f33928o.f31949k;
        adVar.a(i16, (Runnable) adVar.new AnonymousClass5(f16));
    }

    private void a(GeoPoint geoPoint, Runnable runnable) {
        ad adVar = this.f33928o.f31949k;
        if (geoPoint != null) {
            adVar.a(geoPoint, adVar.A.f33825b.f33860m, runnable);
        }
    }

    private void a(GeoPoint geoPoint, int i16) {
        this.f33928o.f31949k.a(geoPoint, i16, (Runnable) null);
    }

    private void a(GeoPoint geoPoint, int i16, Runnable runnable) {
        this.f33928o.f31949k.a(geoPoint, i16, runnable);
    }

    private void a(GeoPoint geoPoint, float f16, Runnable runnable) {
        int i16;
        ad adVar = this.f33928o.f31949k;
        if (geoPoint != null) {
            adVar.f30256o.e();
            double d16 = adVar.A.f33825b.f33859l;
            double d17 = f16;
            double d18 = d17 / d16;
            if (d18 > 1.0d) {
                i16 = (int) (d18 / 0.5d);
            } else {
                if (d18 >= 1.0d) {
                    adVar.b(geoPoint, runnable);
                    return;
                }
                i16 = d18 != 1.0d ? (int) (0.5d / d18) : 0;
            }
            int iMax = Math.max(60, Math.min(120, (i16 >> 1) << 1));
            double dLog10 = Math.log10(d16) / Math.log10(2.0d);
            double dLog102 = Math.log10(d17) / Math.log10(2.0d);
            GeoPoint geoPoint2 = adVar.A.f33836m;
            int i17 = 0;
            while (i17 < iMax) {
                long j16 = iMax;
                int i18 = i17 + 1;
                long j17 = i18;
                double d19 = dLog10;
                double d26 = dLog102;
                double dPow = Math.pow(2.0d, mo.a(dLog10, dLog102, j16, j17));
                double dA = mo.a(geoPoint2.getLatitudeE6(), geoPoint.getLatitudeE6(), j16, j17);
                double dA2 = mo.a(geoPoint2.getLongitudeE6(), geoPoint.getLongitudeE6(), j16, j17);
                LogUtil.b("debug location anim zoomOut:" + dA + "," + dA2);
                adVar.b(new jm(120, new double[]{dPow, dA, dA2}));
                dLog10 = d19;
                dLog102 = d26;
                i17 = i18;
            }
            if (runnable != null) {
                adVar.b(new jm(runnable));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0021 A[PHI: r4
  0x0021: PHI (r4v4 int) = (r4v0 int), (r4v1 int) binds: [B:25:0x001f, B:28:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0036 A[PHI: r11
  0x0036: PHI (r11v8 int) = (r11v2 int), (r11v3 int) binds: [B:32:0x0034, B:35:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(com.tencent.map.lib.models.GeoPoint r11, android.graphics.Rect r12) {
        /*
            r10 = this;
            com.tencent.mapsdk.internal.ne r0 = r10.f33928o
            com.tencent.mapsdk.internal.ad r0 = r0.f31949k
            com.tencent.mapsdk.internal.ey r1 = r0.B
            com.tencent.mapsdk.internal.fu r11 = r1.a(r11)
            double r2 = r11.f30905a
            int r2 = (int) r2
            double r3 = r11.f30906b
            int r3 = (int) r3
            boolean r2 = r12.contains(r2, r3)
            if (r2 != 0) goto L5c
            double r2 = r11.f30905a
            int r4 = r12.left
            double r5 = (double) r4
            int r5 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            r6 = 0
            if (r5 >= 0) goto L24
        L21:
            double r4 = (double) r4
            double r4 = r4 - r2
            goto L2d
        L24:
            int r4 = r12.right
            double r8 = (double) r4
            int r5 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r5 <= 0) goto L2c
            goto L21
        L2c:
            r4 = r6
        L2d:
            double r2 = r11.f30906b
            int r11 = r12.top
            double r8 = (double) r11
            int r8 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r8 >= 0) goto L3a
        L36:
            double r11 = (double) r11
            double r6 = r11 - r2
            goto L42
        L3a:
            int r11 = r12.bottom
            double r8 = (double) r11
            int r12 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r12 <= 0) goto L42
            goto L36
        L42:
            com.tencent.mapsdk.internal.v r11 = r0.A
            com.tencent.map.lib.models.GeoPoint r11 = r11.f33836m
            com.tencent.mapsdk.internal.fu r11 = r1.a(r11)
            double r2 = r11.f30905a
            double r2 = r2 - r4
            r11.f30905a = r2
            double r2 = r11.f30906b
            double r2 = r2 - r6
            r11.f30906b = r2
            com.tencent.map.lib.models.GeoPoint r11 = r1.a(r11)
            r12 = 0
            r0.a(r11, r12)
        L5c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.vector.VectorMap.a(com.tencent.map.lib.models.GeoPoint, android.graphics.Rect):void");
    }

    public final void a(jm jmVar) {
        this.f33928o.f31949k.b(jmVar);
    }

    private void a(Rect rect) {
        this.f33928o.f31949k.a(rect);
    }

    private int a(int i16, int i17, int i18, int i19, boolean z16) {
        ad adVar = this.f33928o.f31949k;
        adVar.H = i16;
        adVar.I = i17;
        adVar.f30252J = i18;
        adVar.K = i19;
        Rect rect = adVar.C;
        if (rect != null && rect.width() > 0 && adVar.C.height() > 0) {
            if (i16 + i18 > adVar.C.width() || i17 + i19 > adVar.C.height()) {
                return -1;
            }
            PointF pointFA = adVar.a();
            adVar.a(pointFA.x, pointFA.y, z16);
            return 0;
        }
        adVar.a(adVar.new AnonymousClass1(z16));
        bd bdVar = adVar.f30267z;
        if (!(bdVar instanceof ne)) {
            return -2;
        }
        Context context = ((ne) bdVar).getContext();
        return (i16 + i18 > hs.b(context) || i17 + i19 > hs.c(context)) ? -1 : 0;
    }

    private void a(double d16, double d17) {
        aa aaVar = this.f33928o.f31949k.f30256o;
        synchronized (aaVar.f30193c) {
            while (!aaVar.f30192b.isEmpty()) {
                ArrayList<jm> arrayList = aaVar.f30192b;
                if (arrayList.get(arrayList.size() - 1).f31478z != 3) {
                    break;
                }
                ArrayList<jm> arrayList2 = aaVar.f30192b;
                double[] dArr = arrayList2.remove(arrayList2.size() - 1).A;
                d16 += dArr[0];
                d17 += dArr[1];
            }
            aaVar.a(new jm(3, new double[]{d16, d17}));
        }
    }

    public final void a(qm qmVar) {
        ad adVar = this.f33928o.f31949k;
        if (adVar.f30257p == null) {
            adVar.f30257p = adVar.f30266y.N();
        }
        qj qjVar = adVar.f30257p;
        qjVar.f32392b = qmVar;
        boolean zA = qmVar.a();
        az azVar = qjVar.f32394d;
        if (azVar != null) {
            if (zA) {
                azVar.b(qjVar);
            } else {
                azVar.a(qjVar);
            }
        }
    }

    private void a(fb fbVar) {
        az azVar;
        ne neVar = this.f33928o;
        if (neVar == null || (azVar = neVar.f31953o) == null) {
            return;
        }
        azVar.a(fbVar);
    }

    private void a(GeoPoint geoPoint, float f16, float f17, boolean z16) {
        this.N = f16;
        this.O.setLatitudeE6(geoPoint.getLatitudeE6());
        this.O.setLongitudeE6(geoPoint.getLongitudeE6());
        ne neVar = this.f33928o;
        if (neVar != null) {
            neVar.a(this.O, this.N, f17, z16);
            int i16 = this.P;
            if (i16 == 1 || i16 == 2) {
                a(this.O, s());
            }
            if (this.P != 2 || ae()) {
                return;
            }
            b(this.N);
        }
    }

    private void a(GeoPoint geoPoint, RectF rectF, boolean z16) {
        ne neVar;
        Rect rect;
        ne neVar2 = this.f33928o;
        if (neVar2 != null) {
            if (rectF != null && (rect = neVar2.F) != null) {
                rectF.left -= rect.left;
                rectF.top -= rect.top;
                rectF.right -= rect.right;
                rectF.bottom -= rect.bottom;
            }
            tk tkVar = neVar2.f31947i;
            if (tkVar != null) {
                int i16 = neVar2.H;
                int i17 = neVar2.G;
                if (0 == tkVar.f33082e || (neVar = tkVar.f33087j) == null) {
                    return;
                }
                neVar.a(tkVar.new AnonymousClass6(rectF, geoPoint, i16, i17, z16));
            }
        }
    }

    @Override // com.tencent.mapsdk.internal.bl
    public final void a(int i16) {
        super.a(i16);
        if (this.H || this.f33928o == null) {
            return;
        }
        LogUtil.b(kx.f31644g, "setIndoorConfigType:".concat(String.valueOf(i16)));
        tk tkVar = this.f33928o.f31947i;
        tkVar.a(tkVar.new AnonymousClass160(i16));
    }

    private void a(float f16, float f17, float f18, float f19) {
        tk tkVar = this.f33928o.f31947i;
        if (0 != tkVar.f33082e) {
            tkVar.a(tkVar.new AnonymousClass170(f16, f17, f18, f19));
        }
    }

    public final void a(String[] strArr) {
        this.f33928o.a(strArr);
    }

    private void a(ox oxVar) {
        this.f33928o.a(oxVar);
    }

    private void a(ad.a aVar) {
        this.f33928o.f31949k.D = aVar;
    }

    private void a(int i16, int i17, int i18, int i19) {
        tk tkVar;
        ne neVar = this.f33928o;
        if (neVar == null || (tkVar = neVar.f31947i) == null) {
            return;
        }
        tkVar.a(tkVar.new AnonymousClass27(i17, i16, i18, i19));
    }

    private void a(double d16, double d17, double d18, double d19, double d26) {
        this.f33928o.f31949k.a(d16, d17, d18, d19, d26, false, null);
    }

    public final void a(ba baVar) {
        this.f33928o.f31949k.a(baVar);
    }

    @Deprecated
    private void a(int i16, int i17, int i18) {
        tk tkVar = this.f33928o.f31947i;
        if (tkVar != null) {
            tkVar.a(i16, i17, i18);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(com.tencent.map.lib.models.GeoPoint r18, com.tencent.mapsdk.internal.iv r19) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.vector.VectorMap.a(com.tencent.map.lib.models.GeoPoint, com.tencent.mapsdk.internal.iv):void");
    }

    private float a(double d16, GeoPoint geoPoint) {
        ey eyVar;
        ne neVar = this.f33928o;
        if (geoPoint != null && neVar.f31961w != null && (eyVar = neVar.f31954p) != null) {
            double dMetersPerPixel = eyVar.metersPerPixel(geoPoint.getLatitudeE6() / 1000000.0d);
            if (dMetersPerPixel != 0.0d) {
                return (float) (d16 / dMetersPerPixel);
            }
        }
        return 0.0f;
    }

    private void a(fi fiVar) {
        this.f33928o.a(fiVar);
    }

    public final void a(oz ozVar) {
        this.f33928o.a(ozVar);
    }

    public final TappedElement a(float f16, float f17) {
        return this.f33928o.b(f16, f17);
    }

    @Override // com.tencent.mapsdk.internal.bl
    public final void a(boolean z16) {
        bg bgVar;
        bu buVar;
        if (this.H || (bgVar = this.f33930q) == null || (buVar = bgVar.f30342a.get()) == null) {
            return;
        }
        buVar.setZOrderMediaOverlay(z16);
    }

    public final void a(pb pbVar) {
        ne neVar = this.f33928o;
        if (neVar == null) {
            return;
        }
        neVar.f31935J = pbVar;
    }

    private void a(LatLngBounds latLngBounds, int i16) {
        ne neVar = this.f33928o;
        if (neVar == null) {
            return;
        }
        neVar.a(latLngBounds, i16);
    }

    public final void a(qa.b bVar) {
        if (bVar == null) {
            return;
        }
        qa qaVar = this.f33931r;
        if (qaVar != null) {
            qaVar.a(bVar);
        } else {
            this.f33934u.put(bVar, Boolean.TRUE);
        }
    }
}
