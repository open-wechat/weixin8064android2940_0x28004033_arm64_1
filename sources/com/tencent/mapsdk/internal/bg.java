package com.tencent.mapsdk.internal;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.common.internal.Constants;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.map.lib.models.GeoPoint;
import com.tencent.map.tools.CallbackRunnable;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.internal.ac;
import com.tencent.mapsdk.internal.ad;
import com.tencent.mapsdk.internal.bk;
import com.tencent.mapsdk.internal.ey;
import com.tencent.mapsdk.internal.hl;
import com.tencent.mapsdk.internal.ne;
import com.tencent.mapsdk.internal.ne.d;
import com.tencent.mapsdk.internal.qh.AnonymousClass1;
import com.tencent.mapsdk.internal.sj;
import com.tencent.mapsdk.internal.th;
import com.tencent.mapsdk.internal.tk;
import com.tencent.mapsdk.internal.tk.AnonymousClass162;
import com.tencent.mapsdk.internal.tk.AnonymousClass171;
import com.tencent.mapsdk.internal.tk.AnonymousClass27;
import com.tencent.mapsdk.internal.tk.AnonymousClass36;
import com.tencent.mapsdk.internal.tk.AnonymousClass50;
import com.tencent.mapsdk.internal.tk.AnonymousClass51;
import com.tencent.mapsdk.internal.tz;
import com.tencent.mapsdk.internal.v;
import com.tencent.mapsdk.vector.VectorMap;
import com.tencent.tencentmap.mapsdk.maps.CameraUpdate;
import com.tencent.tencentmap.mapsdk.maps.TencentMap;
import com.tencent.tencentmap.mapsdk.maps.TencentMapOptions;
import com.tencent.tencentmap.mapsdk.maps.model.CamerParameter;
import com.tencent.tencentmap.mapsdk.maps.model.CameraPosition;
import com.tencent.tencentmap.mapsdk.maps.model.CustomLayer;
import com.tencent.tencentmap.mapsdk.maps.model.CustomLayerOptions;
import com.tencent.tencentmap.mapsdk.maps.model.IOverlay;
import com.tencent.tencentmap.mapsdk.maps.model.IndoorBuilding;
import com.tencent.tencentmap.mapsdk.maps.model.IndoorLevel;
import com.tencent.tencentmap.mapsdk.maps.model.Language;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;
import com.tencent.tencentmap.mapsdk.maps.model.LatLngBounds;
import com.tencent.tencentmap.mapsdk.maps.model.MapPoi;
import com.tencent.tencentmap.mapsdk.maps.model.MapRouteSection;
import com.tencent.tencentmap.mapsdk.maps.model.OverSeaTileProvider;
import com.tencent.tencentmap.mapsdk.maps.model.TencentMapGestureListener;
import com.tencent.tencentmap.mapsdk.maps.model.TencentMapGestureListenerList;
import com.tencent.tencentmap.mapsdk.maps.model.TileOverlay;
import com.tencent.tencentmap.mapsdk.maps.model.TileOverlayOptions;
import com.tencent.tencentmap.mapsdk.maps.model.VisibleRegion;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.wcdb.core.Database;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class bg implements ai, aj, al, fn {
    private long A;
    private TencentMap.CancelableCallback B;

    /* renamed from: a */
    public final WeakReference<bu> f30342a;

    /* renamed from: b */
    public volatile tr f30343b;

    /* renamed from: c */
    public Context f30344c;

    /* renamed from: d */
    public bk f30345d;

    /* renamed from: e */
    public rr f30346e;

    /* renamed from: f */
    public qh f30347f;

    /* renamed from: g */
    public qu f30348g;

    /* renamed from: h */
    CameraPosition f30349h;

    /* renamed from: l */
    private String f30353l;

    /* renamed from: n */
    private re f30355n;

    /* renamed from: w */
    private float f30364w;

    /* renamed from: x */
    private final ey f30365x;

    /* renamed from: y */
    private CameraUpdate f30366y;

    /* renamed from: z */
    private CameraUpdate f30367z;

    /* renamed from: m */
    private qa f30354m = null;

    /* renamed from: o */
    private final GeoPoint f30356o = null;

    /* renamed from: p */
    private final GeoPoint f30357p = null;

    /* renamed from: q */
    private int f30358q = 0;

    /* renamed from: r */
    private int f30359r = 0;

    /* renamed from: s */
    private int f30360s = 0;

    /* renamed from: t */
    private int f30361t = 0;

    /* renamed from: i */
    final byte[] f30350i = new byte[0];

    /* renamed from: u */
    private int f30362u = 0;

    /* renamed from: v */
    private int f30363v = 1000;
    private ad.a C = new ad.a() { // from class: com.tencent.mapsdk.internal.bg.1
        public AnonymousClass1() {
        }

        @Override // com.tencent.mapsdk.internal.ad.a
        public final void a(jm jmVar) {
            tr trVar;
            VectorMap vectorMap;
            if (jmVar.f31478z == 10000 && (jmVar instanceof th) && (trVar = bg.this.f30343b) != null && (vectorMap = (VectorMap) trVar.e_) != null) {
                th thVar = (th) jmVar;
                if (thVar.Q) {
                    vectorMap.b((trVar.Z / 2) - thVar.R, (trVar.f33596aa / 2) - thVar.S);
                }
                if (thVar.f33055h) {
                    vectorMap.b(thVar.K, thVar.L);
                }
                if (thVar.N || thVar.M || thVar.O) {
                    vectorMap.f33928o.f31949k.a((float) thVar.P);
                }
                if (thVar.T) {
                    int i16 = thVar.f33025aa;
                    int i17 = thVar.f33026ab;
                    vectorMap.a(i16, i17);
                    if (thVar.f33054g) {
                        trVar.b(i16, i17);
                    }
                }
                if (thVar.f33027ac) {
                    vectorMap.b(thVar.f33031ag);
                }
                if (thVar.f33032ah) {
                    vectorMap.a(thVar.f33036al);
                }
                if (thVar.Q) {
                    vectorMap.b(thVar.R - (trVar.Z / 2), thVar.S - (trVar.f33596aa / 2));
                }
            }
        }
    };

    /* renamed from: j */
    public final th.a f30351j = new th.a() { // from class: com.tencent.mapsdk.internal.bg.2
        public AnonymousClass2() {
        }

        @Override // com.tencent.mapsdk.internal.th.a
        public final float a() {
            if (bg.this.f30343b == null) {
                return 0.0f;
            }
            return ((VectorMap) bg.this.f30343b.e_).t();
        }

        @Override // com.tencent.mapsdk.internal.th.a
        public final int b() {
            if (bg.this.f30343b == null) {
                return 0;
            }
            return ((VectorMap) bg.this.f30343b.e_).q();
        }

        @Override // com.tencent.mapsdk.internal.th.a
        public final GeoPoint c() {
            if (bg.this.f30343b == null) {
                return null;
            }
            return ((VectorMap) bg.this.f30343b.e_).r();
        }

        @Override // com.tencent.mapsdk.internal.th.a
        public final float d() {
            if (bg.this.f30343b == null) {
                return 0.0f;
            }
            return ((VectorMap) bg.this.f30343b.e_).v();
        }

        @Override // com.tencent.mapsdk.internal.th.a
        public final float e() {
            if (bg.this.f30343b == null) {
                return 0.0f;
            }
            return ((VectorMap) bg.this.f30343b.e_).w();
        }

        @Override // com.tencent.mapsdk.internal.th.a
        public final float f() {
            if (bg.this.f30343b == null) {
                return 0.0f;
            }
            return bg.this.D();
        }

        @Override // com.tencent.mapsdk.internal.th.a
        public final GeoPoint g() {
            if (bg.this.f30343b == null) {
                return null;
            }
            return bg.this.f30343b.t();
        }

        @Override // com.tencent.mapsdk.internal.th.a
        public final boolean h() {
            if (bg.this.f30343b == null) {
                return false;
            }
            return bg.this.f30343b.f33615n.f30216f;
        }

        @Override // com.tencent.mapsdk.internal.th.a
        public final void a(Runnable runnable) {
            if (runnable == null || bg.this.f30343b == null) {
                return;
            }
            ko.a(runnable, 100L);
        }
    };

    /* renamed from: k */
    public fq f30352k = new fq() { // from class: com.tencent.mapsdk.internal.bg.6

        /* renamed from: com.tencent.mapsdk.internal.bg$6$1 */
        public class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (bg.this.f30343b == null) {
                    return;
                }
                bg.this.f30343b.a(((VectorMap) bg.this.f30343b.e_).f33928o.f31961w.a());
            }
        }

        public AnonymousClass6() {
        }

        @Override // com.tencent.mapsdk.internal.fq
        public final void u() {
            ko.a(new Runnable() { // from class: com.tencent.mapsdk.internal.bg.6.1
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    if (bg.this.f30343b == null) {
                        return;
                    }
                    bg.this.f30343b.a(((VectorMap) bg.this.f30343b.e_).f33928o.f31961w.a());
                }
            });
        }
    };

    /* renamed from: com.tencent.mapsdk.internal.bg$1 */
    public class AnonymousClass1 implements ad.a {
        public AnonymousClass1() {
        }

        @Override // com.tencent.mapsdk.internal.ad.a
        public final void a(jm jmVar) {
            tr trVar;
            VectorMap vectorMap;
            if (jmVar.f31478z == 10000 && (jmVar instanceof th) && (trVar = bg.this.f30343b) != null && (vectorMap = (VectorMap) trVar.e_) != null) {
                th thVar = (th) jmVar;
                if (thVar.Q) {
                    vectorMap.b((trVar.Z / 2) - thVar.R, (trVar.f33596aa / 2) - thVar.S);
                }
                if (thVar.f33055h) {
                    vectorMap.b(thVar.K, thVar.L);
                }
                if (thVar.N || thVar.M || thVar.O) {
                    vectorMap.f33928o.f31949k.a((float) thVar.P);
                }
                if (thVar.T) {
                    int i16 = thVar.f33025aa;
                    int i17 = thVar.f33026ab;
                    vectorMap.a(i16, i17);
                    if (thVar.f33054g) {
                        trVar.b(i16, i17);
                    }
                }
                if (thVar.f33027ac) {
                    vectorMap.b(thVar.f33031ag);
                }
                if (thVar.f33032ah) {
                    vectorMap.a(thVar.f33036al);
                }
                if (thVar.Q) {
                    vectorMap.b(thVar.R - (trVar.Z / 2), thVar.S - (trVar.f33596aa / 2));
                }
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.bg$3 */
    public class AnonymousClass3 implements ey.a {

        /* renamed from: a */
        final /* synthetic */ boolean f30370a;

        /* renamed from: b */
        final /* synthetic */ TencentMap.CancelableCallback f30371b;

        /* renamed from: c */
        final /* synthetic */ long f30372c;

        /* renamed from: com.tencent.mapsdk.internal.bg$3$1 */
        public class AnonymousClass1 implements Runnable {

            /* renamed from: a */
            final /* synthetic */ float f30374a;

            /* renamed from: b */
            final /* synthetic */ GeoPoint f30375b;

            public AnonymousClass1(float f16, GeoPoint geoPoint) {
                f = f16;
                geoPoint = geoPoint;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (bg.this.f30343b == null) {
                    return;
                }
                AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                if (!z) {
                    VectorMap vectorMap = (VectorMap) bg.this.f30343b.e_;
                    GeoPoint geoPoint = geoPoint;
                    vectorMap.f33928o.f31949k.a(geoPoint.getLatitudeE6(), geoPoint.getLongitudeE6(), 1);
                    ((VectorMap) bg.this.f30343b.e_).a(bg.this.a(f));
                    return;
                }
                double dB = (((int) bg.this.b()) - (Math.log(1.0f / bg.this.a(f)) / Math.log(2.0d))) - 2.0d;
                if (dB < 0.0d) {
                    dB = 0.0d;
                }
                th thVar = new th();
                thVar.b(geoPoint.getLatitudeE6(), geoPoint.getLongitudeE6());
                thVar.a((float) dB);
                AnonymousClass3 anonymousClass32 = AnonymousClass3.this;
                thVar.f33024a = bg.this.f30351j;
                thVar.f33053f = cancelableCallback;
                thVar.a(j);
                ((VectorMap) bg.this.f30343b.e_).a(thVar);
            }
        }

        public AnonymousClass3(boolean z16, TencentMap.CancelableCallback cancelableCallback, long j16) {
            z = z16;
            cancelableCallback = cancelableCallback;
            j = j16;
        }

        @Override // com.tencent.mapsdk.internal.ey.a
        public final void a(float f16, GeoPoint geoPoint) {
            if (bg.this.f30343b == null) {
                return;
            }
            ko.a(new Runnable() { // from class: com.tencent.mapsdk.internal.bg.3.1

                /* renamed from: a */
                final /* synthetic */ float f30374a;

                /* renamed from: b */
                final /* synthetic */ GeoPoint f30375b;

                public AnonymousClass1(float f162, GeoPoint geoPoint2) {
                    f = f162;
                    geoPoint = geoPoint2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    if (bg.this.f30343b == null) {
                        return;
                    }
                    AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                    if (!z) {
                        VectorMap vectorMap = (VectorMap) bg.this.f30343b.e_;
                        GeoPoint geoPoint2 = geoPoint;
                        vectorMap.f33928o.f31949k.a(geoPoint2.getLatitudeE6(), geoPoint2.getLongitudeE6(), 1);
                        ((VectorMap) bg.this.f30343b.e_).a(bg.this.a(f));
                        return;
                    }
                    double dB = (((int) bg.this.b()) - (Math.log(1.0f / bg.this.a(f)) / Math.log(2.0d))) - 2.0d;
                    if (dB < 0.0d) {
                        dB = 0.0d;
                    }
                    th thVar = new th();
                    thVar.b(geoPoint.getLatitudeE6(), geoPoint.getLongitudeE6());
                    thVar.a((float) dB);
                    AnonymousClass3 anonymousClass32 = AnonymousClass3.this;
                    thVar.f33024a = bg.this.f30351j;
                    thVar.f33053f = cancelableCallback;
                    thVar.a(j);
                    ((VectorMap) bg.this.f30343b.e_).a(thVar);
                }
            });
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.bg$4 */
    public class AnonymousClass4 implements ey.a {
        public AnonymousClass4() {
        }

        @Override // com.tencent.mapsdk.internal.ey.a
        public final void a(float f16, GeoPoint geoPoint) {
            LatLng latLngA = kr.a(geoPoint);
            double dLog = 20.0d - (Math.log(1.0f / f16) / Math.log(2.0d));
            if (dLog < 0.0d) {
                dLog = 0.0d;
            }
            bg bgVar = bg.this;
            bgVar.f30349h = new CameraPosition(latLngA, (float) dLog, ((VectorMap) bgVar.f30343b.e_).w(), ((VectorMap) bg.this.f30343b.e_).v());
            synchronized (bg.this.f30350i) {
                bg.this.f30350i.notifyAll();
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.bg$5 */
    public class AnonymousClass5 implements ey.a {

        /* renamed from: a */
        final /* synthetic */ TencentMap.AsyncOperateCallback f30378a;

        public AnonymousClass5(TencentMap.AsyncOperateCallback asyncOperateCallback) {
            asyncOperateCallback = asyncOperateCallback;
        }

        @Override // com.tencent.mapsdk.internal.ey.a
        public final void a(float f16, GeoPoint geoPoint) {
            LatLng latLngA = kr.a(geoPoint);
            double dLog = 20.0d - (Math.log(1.0f / f16) / Math.log(2.0d));
            if (dLog < 0.0d) {
                dLog = 0.0d;
            }
            bg bgVar = bg.this;
            bgVar.f30349h = new CameraPosition(latLngA, (float) dLog, ((VectorMap) bgVar.f30343b.e_).w(), ((VectorMap) bg.this.f30343b.e_).v());
            TencentMap.AsyncOperateCallback asyncOperateCallback = asyncOperateCallback;
            if (asyncOperateCallback != null) {
                asyncOperateCallback.onOperateFinished(bg.this.f30349h);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.bg$6 */
    public class AnonymousClass6 implements fq {

        /* renamed from: com.tencent.mapsdk.internal.bg$6$1 */
        public class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (bg.this.f30343b == null) {
                    return;
                }
                bg.this.f30343b.a(((VectorMap) bg.this.f30343b.e_).f33928o.f31961w.a());
            }
        }

        public AnonymousClass6() {
        }

        @Override // com.tencent.mapsdk.internal.fq
        public final void u() {
            ko.a(new Runnable() { // from class: com.tencent.mapsdk.internal.bg.6.1
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    if (bg.this.f30343b == null) {
                        return;
                    }
                    bg.this.f30343b.a(((VectorMap) bg.this.f30343b.e_).f33928o.f31961w.a());
                }
            });
        }
    }

    public bg(bd bdVar, WeakReference<bu> weakReference, TencentMapOptions tencentMapOptions) {
        this.f30343b = null;
        this.f30344c = null;
        this.f30353l = null;
        this.f30345d = null;
        this.f30355n = null;
        this.f30346e = null;
        this.f30364w = 1.0f;
        Context applicationContext = bdVar.getContext().getApplicationContext();
        this.f30344c = applicationContext;
        this.f30364w = hs.a(applicationContext);
        this.f30342a = weakReference;
        this.f30343b = (tr) bdVar.d();
        if (hl.f31209b == null || hl.a.b() == 0) {
            hl.f31209b = new hl.a(this.f30344c, this.f30343b.f30456f, Math.max(10, tencentMapOptions.getMaxIconMemoryCacheSize()) * 1048576);
        } else {
            hl.a.a();
        }
        this.f30343b.a(this);
        this.f30365x = ((VectorMap) this.f30343b.e_).getProjection();
        ((VectorMap) this.f30343b.e_).f33928o.f31949k.D = this.C;
        ((VectorMap) this.f30343b.e_).a(this.f30352k);
        if (tencentMapOptions != null && !hr.a(tencentMapOptions.getSubKey())) {
            this.f30353l = tencentMapOptions.getSubKey();
        }
        re reVar = this.f30343b.f33689as.K;
        this.f30355n = reVar;
        this.f30347f = new qh(this.f30344c, reVar, this.f30343b.ad());
        this.f30346e = new rr(this.f30344c, this.f30353l);
        this.f30348g = new qu(this.f30344c, bdVar, this.f30353l);
        if (this.f30345d == null) {
            this.f30345d = new bk(bdVar, this.f30343b.ac(), weakReference);
        }
    }

    private bk E() {
        return this.f30345d;
    }

    private rr F() {
        return this.f30346e;
    }

    private qu G() {
        return this.f30348g;
    }

    private qh H() {
        return this.f30347f;
    }

    private void I() {
        if (this.f30343b != null) {
            ((VectorMap) this.f30343b.e_).b(this.f30352k);
            this.f30343b.l();
            this.f30343b = null;
        }
        if (this.f30344c != null) {
            this.f30344c = null;
        }
        hl.a aVar = hl.f31209b;
        if (aVar != null) {
            aVar.c();
        }
    }

    private tr J() {
        return this.f30343b;
    }

    private Context K() {
        return this.f30344c;
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final int A() {
        return this.f30363v;
    }

    @Override // com.tencent.mapsdk.internal.aj
    public final VisibleRegion B() {
        Point point = new Point(0, this.f30343b.f33596aa);
        Point point2 = new Point(this.f30343b.Z, this.f30343b.f33596aa);
        Point point3 = new Point(0, 0);
        Point point4 = new Point(this.f30343b.Z, 0);
        LatLng latLngA = a(point);
        LatLng latLngA2 = a(point2);
        LatLng latLngA3 = a(point3);
        LatLng latLngA4 = a(point4);
        return new VisibleRegion(latLngA, latLngA2, latLngA3, latLngA4, LatLngBounds.builder().include(latLngA).include(latLngA2).include(latLngA3).include(latLngA4).build());
    }

    @Override // com.tencent.mapsdk.internal.al
    public final WeakReference<bu> C() {
        return this.f30342a;
    }

    public final float D() {
        return ((VectorMap) this.f30343b.e_).f33928o.f31961w.a();
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void e() {
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final int f() {
        int iM = ((ne) this.f30343b.d_).f31949k.m();
        rr rrVar = this.f30346e;
        if (rrVar != null) {
            return rrVar.b(iM);
        }
        return 0;
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final int g() {
        return -1;
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final boolean h() {
        return ((VectorMap) this.f30343b.e_).f33928o.f31958t;
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void i() {
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void j() {
        bu buVar = this.f30342a.get();
        if (buVar != null) {
            buVar.a();
        }
        bk bkVar = this.f30345d;
        if (bkVar != null) {
            bkVar.j();
        }
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void k() {
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void l() {
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void m() {
        bu buVar = this.f30342a.get();
        if (buVar != null) {
            buVar.c();
        }
        qa qaVar = this.f30354m;
        if (qaVar != null) {
            qaVar.a();
            this.f30354m = null;
        }
        bk bkVar = this.f30345d;
        if (bkVar != null) {
            tr trVar = bkVar.f30415b;
            if (trVar != null) {
                Handler handler = bkVar.f30422i;
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
                ((VectorMap) trVar.e_).f33928o.f31949k.b(bkVar);
                trVar.f33604ai.remove(bkVar);
                trVar.b((fh) bkVar);
                ViewGroup viewGroupAc = trVar.ac();
                if (viewGroupAc != null) {
                    viewGroupAc.removeAllViews();
                }
                Iterator<eu> it = bkVar.f30421h.iterator();
                while (it.hasNext()) {
                    it.next().c();
                }
                bkVar.f30421h.clear();
            }
            this.f30345d = null;
        }
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void n() {
        bu buVar = this.f30342a.get();
        if (buVar != null) {
            buVar.b();
        }
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final String o() {
        return hn.i();
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final Language p() {
        VectorMap vectorMap;
        if (this.f30343b != null && (vectorMap = (VectorMap) this.f30343b.e_) != null) {
            return vectorMap.getLanguage();
        }
        return Language.zh;
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void q() {
        VectorMap vectorMap;
        if (this.f30343b == null || (vectorMap = (VectorMap) this.f30343b.e_) == null) {
            return;
        }
        vectorMap.clearRouteNameSegments();
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final int r() {
        IndoorBuilding indoorBuilding;
        if (this.f30343b == null || this.f30343b.f33615n == null || (indoorBuilding = this.f30343b.f33615n.f30217g) == null) {
            return -1;
        }
        return indoorBuilding.getActiveLevelIndex();
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final String[] s() {
        ac acVar;
        IndoorBuilding indoorBuilding;
        String[] strArr = null;
        if (this.f30343b != null && this.f30343b.f33615n != null && (indoorBuilding = (acVar = this.f30343b.f33615n).f30217g) != null && indoorBuilding.getLevels() != null && !acVar.f30217g.getLevels().isEmpty()) {
            List<IndoorLevel> levels = acVar.f30217g.getLevels();
            strArr = new String[levels.size()];
            for (int i16 = 0; i16 < levels.size(); i16++) {
                strArr[i16] = levels.get(i16).getName();
            }
        }
        return strArr;
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final String t() {
        if (this.f30343b == null || this.f30343b.f33615n == null) {
            return null;
        }
        IndoorBuilding indoorBuilding = this.f30343b.f33615n.f30217g;
        return indoorBuilding == null ? "" : indoorBuilding.getBuildingName();
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final IndoorBuilding u() {
        if (this.f30343b == null || this.f30343b.f33615n == null) {
            return null;
        }
        return this.f30343b.f33615n.f30217g;
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final String v() {
        IndoorBuilding indoorBuilding;
        if (this.f30343b == null || this.f30343b.f33615n == null || (indoorBuilding = this.f30343b.f33615n.f30217g) == null) {
            return null;
        }
        return indoorBuilding.getBuidlingId();
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final boolean w() {
        if (this.f30343b == null) {
            return false;
        }
        return this.f30343b.C();
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final boolean x() {
        if (this.f30343b == null) {
            return false;
        }
        return this.f30343b.f33600ae;
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final ArrayList<MapPoi> y() {
        if (this.f30343b == null) {
            return null;
        }
        return this.f30343b.f33689as.Q();
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final String z() throws JSONException {
        tk tkVar;
        tk tkVar2;
        if (this.f30344c != null && this.f30343b != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                mv mvVarA = !hr.a(this.f30353l) ? mx.a(this.f30344c, this.f30353l) : my.a(this.f30344c);
                jSONObject.put("cfgVer", String.format("%s-%s-%s,%s-%s-%s,%s-%s-%s", ep.f30802i, Integer.valueOf(mvVarA.b(er.f30820a)), mvVarA.a(er.f30839t), ep.f30805l, Integer.valueOf(mvVarA.b("indoormap_style_version")), mvVarA.a("indoormap_style_md5"), ep.f30806m, Integer.valueOf(mvVarA.b("indoormap_style_night_version")), mvVarA.a("indoormap_style_night_md5")));
                jSONObject.put(TPReportKeys.Common.COMMON_DEVICE_RESOLUTION, "{" + hs.b(this.f30344c) + "," + hs.c(this.f30344c) + "}");
                jSONObject.put(Constants.PARAM_DENSITY, (double) this.f30364w);
                ne neVar = ((VectorMap) this.f30343b.e_).f33928o;
                jSONObject.put("renderStatus", (neVar == null || (tkVar = neVar.f31947i) == null) ? null : (String) tkVar.a(tkVar.new AnonymousClass51(), (tk.AnonymousClass51) null));
                ne neVar2 = ((VectorMap) this.f30343b.e_).f33928o;
                jSONObject.put("renderError", (neVar2 == null || (tkVar2 = neVar2.f31947i) == null) ? null : tkVar2.a());
                jSONObject.put("sdkver", "5.8.3.2023");
                return jSONObject.toString();
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    private float c(float f16) {
        if (this.f30343b == null || this.f30343b.f33689as == null || this.f30343b.e_ == 0 || this.f30343b.f33689as.f31961w == null) {
            return f16;
        }
        float fA = this.f30343b.f33689as.f31961w.a();
        int iP = ((VectorMap) this.f30343b.e_).p();
        int iQ = ((VectorMap) this.f30343b.e_).q();
        float f17 = iP;
        return (fA < f17 || fA > ((float) iQ)) ? Math.min(iQ, Math.max(f17, f16)) : f16;
    }

    @Override // com.tencent.mapsdk.internal.aj
    public final Point b(LatLng latLng) {
        tr trVar;
        M m16;
        fu fuVarA;
        if (latLng == null || (trVar = this.f30343b) == null || (m16 = trVar.e_) == 0 || ((VectorMap) m16).getProjection() == null || (fuVarA = ((VectorMap) trVar.e_).getProjection().a(GeoPoint.from(latLng))) == null) {
            return null;
        }
        Point point = new Point();
        point.x = (int) Math.round(fuVarA.f30905a);
        point.y = (int) Math.round(fuVarA.f30906b);
        return point;
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void d() {
        ((VectorMap) this.f30343b.e_).y();
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void e(int i16) {
        ne neVar;
        if (this.f30343b == null || (neVar = this.f30343b.f33689as) == null) {
            return;
        }
        neVar.e(i16);
        neVar.f31963y = true;
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void g(boolean z16) {
        if (this.f30343b != null) {
            this.f30343b.f33610i = z16;
        }
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void i(boolean z16) {
        if (this.f30343b == null || this.f30343b.e_ == 0) {
            return;
        }
        VectorMap vectorMap = (VectorMap) this.f30343b.e_;
        vectorMap.f33929p = z16;
        vectorMap.f33928o.j(z16);
    }

    private void a(bk.a aVar) {
        sl slVar = this.f30345d.f30416c;
        if (slVar != null) {
            slVar.f32876d = aVar;
        }
    }

    private void j(boolean z16) {
        bu buVar = this.f30342a.get();
        if (buVar != null) {
            buVar.setZOrderMediaOverlay(z16);
        }
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void d(boolean z16) {
        VectorMap vectorMap;
        tk tkVar;
        if (this.f30343b == null || this.f30343b.f33615n == null || (vectorMap = this.f30343b.f33615n.f30214d) == null || (tkVar = vectorMap.f33928o.f31947i) == null || tkVar.f33082e == 0) {
            return;
        }
        tkVar.a(tkVar.new AnonymousClass171(z16));
    }

    /* renamed from: com.tencent.mapsdk.internal.bg$2 */
    public class AnonymousClass2 implements th.a {
        public AnonymousClass2() {
        }

        @Override // com.tencent.mapsdk.internal.th.a
        public final float a() {
            if (bg.this.f30343b == null) {
                return 0.0f;
            }
            return ((VectorMap) bg.this.f30343b.e_).t();
        }

        @Override // com.tencent.mapsdk.internal.th.a
        public final int b() {
            if (bg.this.f30343b == null) {
                return 0;
            }
            return ((VectorMap) bg.this.f30343b.e_).q();
        }

        @Override // com.tencent.mapsdk.internal.th.a
        public final GeoPoint c() {
            if (bg.this.f30343b == null) {
                return null;
            }
            return ((VectorMap) bg.this.f30343b.e_).r();
        }

        @Override // com.tencent.mapsdk.internal.th.a
        public final float d() {
            if (bg.this.f30343b == null) {
                return 0.0f;
            }
            return ((VectorMap) bg.this.f30343b.e_).v();
        }

        @Override // com.tencent.mapsdk.internal.th.a
        public final float e() {
            if (bg.this.f30343b == null) {
                return 0.0f;
            }
            return ((VectorMap) bg.this.f30343b.e_).w();
        }

        @Override // com.tencent.mapsdk.internal.th.a
        public final float f() {
            if (bg.this.f30343b == null) {
                return 0.0f;
            }
            return bg.this.D();
        }

        @Override // com.tencent.mapsdk.internal.th.a
        public final GeoPoint g() {
            if (bg.this.f30343b == null) {
                return null;
            }
            return bg.this.f30343b.t();
        }

        @Override // com.tencent.mapsdk.internal.th.a
        public final boolean h() {
            if (bg.this.f30343b == null) {
                return false;
            }
            return bg.this.f30343b.f33615n.f30216f;
        }

        @Override // com.tencent.mapsdk.internal.th.a
        public final void a(Runnable runnable) {
            if (runnable == null || bg.this.f30343b == null) {
                return;
            }
            ko.a(runnable, 100L);
        }
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void h(boolean z16) {
        if (this.f30343b == null) {
            return;
        }
        this.f30343b.f33600ae = z16;
    }

    private void a(sj.c cVar, TencentMapOptions tencentMapOptions) {
        sj sjVar;
        bk bkVar = this.f30345d;
        if (tencentMapOptions == null || tencentMapOptions.getExtSurface() == null || (sjVar = bkVar.f30417d) == null) {
            return;
        }
        List<sj.c> list = sjVar.f32838r;
        if (list != null && cVar != null) {
            list.add(cVar);
        }
        int extSurfaceWidth = tencentMapOptions.getExtSurfaceWidth();
        int extSurfaceHeight = tencentMapOptions.getExtSurfaceHeight();
        ViewGroup viewGroupAc = bkVar.f30415b.ac();
        if (viewGroupAc != null) {
            viewGroupAc.measure(View.MeasureSpec.makeMeasureSpec(extSurfaceWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(extSurfaceHeight, 1073741824));
        }
        bkVar.b(extSurfaceWidth, extSurfaceHeight);
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void e(boolean z16) {
        if (this.f30343b == null) {
            return;
        }
        if (z16) {
            this.f30343b.A();
            return;
        }
        rn rnVar = this.f30343b.f33612k;
        if (rnVar != null) {
            rnVar.d();
        }
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void f(boolean z16) {
        if (this.f30343b != null) {
            this.f30343b.f33598ac = z16;
        }
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void f(int i16) {
        rq rqVarA;
        if (i16 == 1000 || i16 == 1011 || i16 == 1008) {
            if (i16 == 1008) {
                this.f30343b.f33689as.f30440e.e().f31127a++;
            }
            this.f30363v = i16;
            if (i16 == 1000) {
                i16 = this.f30362u;
            }
            rr rrVar = this.f30346e;
            if (rrVar != null && (rqVarA = rrVar.a(i16)) != null) {
                i16 = rqVarA.f32682a;
            }
            this.f30343b.f33689as.f(i16);
        }
    }

    private void b(boolean z16, long j16, TencentMap.CancelableCallback cancelableCallback) {
        if (!z16) {
            ((VectorMap) this.f30343b.e_).c(a(((VectorMap) this.f30343b.e_).t() / 2.0f));
            return;
        }
        th thVar = new th();
        thVar.b(b(-1.0f));
        thVar.f33024a = this.f30351j;
        thVar.f33053f = cancelableCallback;
        thVar.a(j16);
        ((VectorMap) this.f30343b.e_).a(thVar);
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void d(int i16) {
        ne neVar;
        if (this.f30343b == null || (neVar = this.f30343b.f33689as) == null) {
            return;
        }
        neVar.d(i16);
        neVar.f31963y = true;
    }

    @Override // com.tencent.mapsdk.internal.aj
    public final LatLng a(Point point) {
        M m16;
        tr trVar = this.f30343b;
        if (trVar == null || (m16 = trVar.e_) == 0 || ((VectorMap) m16).getProjection() == null) {
            return null;
        }
        return kr.a(((VectorMap) trVar.e_).getProjection().a(new fu(point.x, point.y)));
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final float c() {
        return ((VectorMap) this.f30343b.e_).p();
    }

    private void c(float f16, float f17) {
        ne neVar = ((VectorMap) this.f30343b.e_).f33928o;
        if (neVar != null) {
            ad adVar = neVar.f31949k;
            adVar.E = f16;
            adVar.F = f17;
        }
    }

    @Override // com.tencent.mapsdk.internal.aj
    public final double a(double d16) {
        return ((VectorMap) this.f30343b.e_).getProjection().metersPerPixel(d16);
    }

    private float b(float f16) {
        if (this.f30343b == null || this.f30343b.f33689as == null || this.f30343b.e_ == 0 || this.f30343b.f33689as.f31961w == null) {
            return f16;
        }
        float fA = this.f30343b.f33689as.f31961w.a();
        return c(f16 + fA) - fA;
    }

    private void a(boolean z16, long j16, TencentMap.CancelableCallback cancelableCallback) {
        if (!z16) {
            ((VectorMap) this.f30343b.e_).c(a(((VectorMap) this.f30343b.e_).t() * 2.0f));
            return;
        }
        th thVar = new th();
        thVar.b(b(1.0f));
        thVar.f33024a = this.f30351j;
        thVar.f33053f = cancelableCallback;
        thVar.a(j16);
        ((VectorMap) this.f30343b.e_).a(thVar);
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void c(boolean z16) {
        if (this.f30343b == null || this.f30343b.f33615n == null) {
            return;
        }
        ac acVar = this.f30343b.f33615n;
        int i16 = z16 ? ac.a.f30235b : ac.a.f30236c;
        acVar.f30213c = i16;
        acVar.a(i16);
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void c(int i16) {
        ac acVar;
        ne neVar;
        if (this.f30343b == null || this.f30343b.f33615n == null || (neVar = (acVar = this.f30343b.f33615n).f30215e) == null) {
            return;
        }
        hg hgVar = neVar.f30440e;
        IndoorBuilding indoorBuilding = acVar.f30217g;
        if (indoorBuilding != null) {
            String buidlingId = indoorBuilding.getBuidlingId();
            if (hgVar != null && !TextUtils.isEmpty(buidlingId)) {
                hgVar.d().a(buidlingId).b();
            }
        }
        tk tkVar = acVar.f30215e.f31947i;
        if (tkVar != null) {
            tkVar.a(tkVar.new AnonymousClass162(i16));
        }
        acVar.e();
    }

    private void b(float f16, boolean z16, long j16, TencentMap.CancelableCallback cancelableCallback) {
        double dPow;
        if (this.f30343b == null) {
            return;
        }
        float fB = b(f16);
        if (fB == 0.0f) {
            return;
        }
        if (!z16) {
            if (fB < 0.0f) {
                dPow = Math.pow(2.0d, Math.abs(fB));
            } else {
                dPow = Math.pow(0.5d, Math.abs(fB));
            }
            ((VectorMap) this.f30343b.e_).a(((VectorMap) this.f30343b.e_).t() * ((float) (1.0d / dPow)));
            return;
        }
        th thVar = new th();
        thVar.b(fB);
        thVar.f33024a = this.f30351j;
        thVar.f33053f = cancelableCallback;
        thVar.a(j16);
        ((VectorMap) this.f30343b.e_).a(thVar);
    }

    private void a(float f16, float f17, boolean z16, long j16, TencentMap.CancelableCallback cancelableCallback) {
        if (this.f30343b == null) {
            return;
        }
        if (f16 == 0.0f && f17 == 0.0f) {
            return;
        }
        if (!z16) {
            ((VectorMap) this.f30343b.e_).b((int) f16, (int) f17);
            return;
        }
        th thVar = new th();
        int i16 = (int) f16;
        int i17 = (int) f17;
        if (i16 == 0 && i17 == 0) {
            thVar.f33055h = false;
        }
        thVar.I = i16;
        thVar.f33023J = i17;
        thVar.f33055h = true;
        thVar.f33024a = this.f30351j;
        thVar.f33053f = cancelableCallback;
        thVar.a(j16);
        ((VectorMap) this.f30343b.e_).a(thVar);
    }

    private void a(float f16, boolean z16, long j16, TencentMap.CancelableCallback cancelableCallback) {
        if (this.f30343b == null) {
            return;
        }
        float fC = c(f16);
        if (!z16) {
            ((VectorMap) this.f30343b.e_).a((float) (1.0d / Math.pow(2.0d, 20.0f - Math.min(fC, Math.min(((VectorMap) this.f30343b.e_).q(), 22)))));
            return;
        }
        th thVar = new th();
        thVar.a(fC);
        thVar.f33024a = this.f30351j;
        thVar.f33053f = cancelableCallback;
        thVar.a(j16);
        ((VectorMap) this.f30343b.e_).a(thVar);
    }

    private void b(float f16, float f17, boolean z16, long j16, TencentMap.CancelableCallback cancelableCallback) {
        if (z16) {
            th thVar = new th();
            thVar.c(f16);
            if (f17 >= 0.0f) {
                thVar.d(f17);
            }
            thVar.f33024a = this.f30351j;
            thVar.f33053f = cancelableCallback;
            thVar.a(j16);
            ((VectorMap) this.f30343b.e_).a(thVar);
            return;
        }
        ((VectorMap) this.f30343b.e_).b(f16);
        if (f17 >= 0.0f) {
            ((VectorMap) this.f30343b.e_).a(f17);
        }
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final float b() {
        return ((VectorMap) this.f30343b.e_).q();
    }

    public final float a(float f16) {
        if (this.f30343b == null || this.f30343b.f33689as == null || this.f30343b.e_ == 0 || this.f30343b.f33689as.f31961w == null) {
            return f16;
        }
        float f17 = this.f30343b.f33689as.f31961w.f33825b.f33859l;
        float fA = v.b.a(((VectorMap) this.f30343b.e_).p());
        float fA2 = v.b.a(((VectorMap) this.f30343b.e_).q());
        return (f17 < fA || f17 > fA2) ? Math.min(fA2, Math.max(fA, f16)) : f16;
    }

    private static List<ez> b(List<IOverlay> list) {
        ArrayList arrayList = new ArrayList();
        for (IOverlay iOverlay : list) {
            if (iOverlay instanceof ez) {
                arrayList.add((ez) iOverlay);
            }
        }
        return arrayList;
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void b(TencentMap.OnCameraChangeListener onCameraChangeListener) {
        if (this.f30343b == null) {
            return;
        }
        this.f30343b.C = onCameraChangeListener;
    }

    @Override // com.tencent.mapsdk.internal.fn
    public final void b(int i16, int i17) {
        if (i16 == 0 || i17 == 0) {
            return;
        }
        CameraUpdate cameraUpdate = this.f30366y;
        if (cameraUpdate != null) {
            a(cameraUpdate);
        }
        CameraUpdate cameraUpdate2 = this.f30367z;
        if (cameraUpdate2 != null) {
            a(cameraUpdate2, this.A, this.B);
        }
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void b(TencentMapGestureListener tencentMapGestureListener) {
        TencentMapGestureListenerList tencentMapGestureListenerList;
        if (this.f30343b == null || (tencentMapGestureListenerList = this.f30343b.f33681ak) == null) {
            return;
        }
        tencentMapGestureListenerList.removeListener(tencentMapGestureListener);
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void b(boolean z16) {
        if (this.f30343b == null) {
            return;
        }
        this.f30343b.P = z16;
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void b(int i16) {
        if (this.f30343b == null) {
            return;
        }
        this.f30343b.a(i16);
    }

    private void a(float f16, float f17, float f18, boolean z16, long j16, TencentMap.CancelableCallback cancelableCallback) {
        double dPow;
        if (this.f30343b == null || f16 == 0.0f) {
            return;
        }
        float fB = b(f16);
        if (!z16) {
            if (fB < 0.0f) {
                dPow = Math.pow(2.0d, Math.abs(fB));
            } else {
                dPow = Math.pow(0.5d, Math.abs(fB));
            }
            double d16 = f17;
            double d17 = f18;
            ((VectorMap) this.f30343b.e_).f33928o.f31949k.a((float) (1.0d / dPow), d16, d17, d16, d17, false, null);
            return;
        }
        th thVar = new th();
        thVar.a((int) f17, (int) f18);
        thVar.b(fB);
        thVar.f33024a = this.f30351j;
        thVar.f33053f = cancelableCallback;
        thVar.a(j16);
        ((VectorMap) this.f30343b.e_).a(thVar);
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void b(float f16, float f17) {
        if (this.f30343b == null) {
            return;
        }
        if (f16 < 0.0f) {
            f16 = 0.0f;
        } else if (f16 > 1.0f) {
            f16 = 1.0f;
        }
        if (f17 < 0.0f) {
            f17 = 0.0f;
        } else if (f17 > 1.0f) {
            f17 = 1.0f;
        }
        this.f30343b.d((int) (this.f30343b.Z * f16), (int) (this.f30343b.f33596aa * f17));
        this.f30343b.M = f16;
        this.f30343b.N = f17;
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void b(TencentMap.OnMapLoadedCallback onMapLoadedCallback) {
        this.f30343b.f33680aj.remove(onMapLoadedCallback);
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void b(fi fiVar) {
        VectorMap vectorMap;
        if (this.f30343b == null || (vectorMap = (VectorMap) this.f30343b.e_) == null) {
            return;
        }
        vectorMap.f33928o.b(fiVar);
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void b(Language language) {
        if (this.f30343b == null || this.f30343b.f33611j == null) {
            return;
        }
        sp spVar = this.f30343b.f33611j;
        if (language != null) {
            so soVar = spVar.f32935b;
            if (soVar.f32924j != language) {
                soVar.f32924j = language;
                OverSeaTileProvider overSeaTileProvider = spVar.f32936c;
                if (overSeaTileProvider != null) {
                    overSeaTileProvider.onLanguageChange(language);
                }
                spVar.a();
            }
        }
    }

    private void a(CameraPosition cameraPosition, boolean z16, long j16, TencentMap.CancelableCallback cancelableCallback) {
        if (this.f30343b == null || cameraPosition == null) {
            return;
        }
        GeoPoint geoPointFrom = GeoPoint.from(cameraPosition.target);
        float f16 = cameraPosition.zoom;
        float fP = ((VectorMap) this.f30343b.e_).p();
        if (f16 < fP) {
            f16 = fP;
        }
        if (f16 > 20.0f) {
            f16 = 20.0f;
        }
        if (!z16) {
            double dPow = 1.0d / Math.pow(2.0d, 20.0f - f16);
            if (geoPointFrom != null) {
                ((VectorMap) this.f30343b.e_).a(geoPointFrom.getLatitudeE6(), geoPointFrom.getLongitudeE6());
            }
            ((VectorMap) this.f30343b.e_).a((float) dPow);
            ((VectorMap) this.f30343b.e_).b(cameraPosition.bearing);
            if (cameraPosition.tilt >= 0.0f) {
                ((VectorMap) this.f30343b.e_).a(cameraPosition.tilt);
                return;
            }
            return;
        }
        th thVar = new th();
        if (geoPointFrom != null) {
            thVar.b(geoPointFrom.getLatitudeE6(), geoPointFrom.getLongitudeE6());
        }
        thVar.a(f16);
        thVar.c(cameraPosition.bearing);
        float f17 = cameraPosition.tilt;
        if (f17 >= 0.0f) {
            thVar.d(f17);
        }
        thVar.f33024a = this.f30351j;
        thVar.a(j16);
        thVar.f33053f = cancelableCallback;
        ((VectorMap) this.f30343b.e_).a(thVar);
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final int b(String str) {
        VectorMap vectorMap;
        ne neVar;
        tk tkVar;
        if (this.f30343b == null || this.f30343b.f33615n == null || (vectorMap = this.f30343b.f33615n.f30214d) == null || (neVar = vectorMap.f33928o) == null || (tkVar = neVar.f31947i) == null) {
            return -1;
        }
        return ((Integer) tkVar.a((CallbackRunnable<tk.AnonymousClass50>) tkVar.new AnonymousClass50(str), (tk.AnonymousClass50) (-1))).intValue();
    }

    private void a(double d16, double d17, float f16, boolean z16, long j16, TencentMap.CancelableCallback cancelableCallback) {
        if (this.f30343b == null) {
            return;
        }
        int i16 = (int) (d16 * 1000000.0d);
        int i17 = (int) (d17 * 1000000.0d);
        float fP = ((VectorMap) this.f30343b.e_).p();
        if (f16 < fP) {
            f16 = fP;
        }
        if (f16 > 20.0f) {
            f16 = 20.0f;
        }
        float fC = c(f16);
        double dPow = 1.0d / Math.pow(2.0d, 20.0f - fC);
        if (!z16) {
            ((VectorMap) this.f30343b.e_).a(i16, i17);
            ((VectorMap) this.f30343b.e_).a((float) dPow);
            return;
        }
        th thVar = new th();
        thVar.b(i16, i17);
        thVar.a(fC);
        thVar.f33024a = this.f30351j;
        thVar.f33053f = cancelableCallback;
        thVar.a(j16);
        ((VectorMap) this.f30343b.e_).a(thVar);
    }

    private void a(double d16, double d17, boolean z16, long j16, TencentMap.CancelableCallback cancelableCallback) {
        if (this.f30343b == null) {
            return;
        }
        int i16 = (int) (d16 * 1000000.0d);
        int i17 = (int) (d17 * 1000000.0d);
        if (!z16) {
            ((VectorMap) this.f30343b.e_).a(i16, i17);
            return;
        }
        th thVar = new th();
        thVar.b(i16, i17);
        thVar.f33024a = this.f30351j;
        thVar.f33053f = cancelableCallback;
        thVar.a(j16);
        ((VectorMap) this.f30343b.e_).a(thVar);
    }

    private int a(LatLngBounds latLngBounds, int i16, boolean z16, long j16, TencentMap.CancelableCallback cancelableCallback) {
        LatLng latLng;
        float f16;
        if (latLngBounds != null && latLngBounds.northeast != null && latLngBounds.southwest != null) {
            int mapWidth = ((VectorMap) this.f30343b.e_).getMapWidth();
            int mapHeight = ((VectorMap) this.f30343b.e_).getMapHeight();
            LogUtil.b("newLatLngBounds : " + mapWidth + "x" + mapHeight);
            int i17 = i16 * 2;
            if (this.f30358q + i17 + this.f30360s < mapWidth && i17 + this.f30359r + this.f30361t < mapHeight) {
                CameraPosition cameraPosition = ((VectorMap) this.f30343b.e_).getCameraPosition();
                CameraPosition cameraPositionCalculateMapOverLook = ((VectorMap) this.f30343b.e_).calculateMapOverLook(latLngBounds, new RectF(0.0f, 0.0f, mapWidth, mapHeight), cameraPosition.tilt, cameraPosition.bearing, i16, i16, i16, i16);
                LatLng latLng2 = new LatLng(0.0d, 0.0d);
                if (cameraPositionCalculateMapOverLook != null) {
                    f16 = cameraPositionCalculateMapOverLook.zoom;
                    latLng = cameraPositionCalculateMapOverLook.target;
                } else {
                    latLng = latLng2;
                    f16 = 0.0f;
                }
                if (f16 < 0.0f) {
                    return (int) f16;
                }
                float fC = c(f16);
                if (!z16) {
                    ((VectorMap) this.f30343b.e_).a((int) (latLng.latitude * 1000000.0d), (int) (latLng.longitude * 1000000.0d));
                    a(fC, false, j16, (TencentMap.CancelableCallback) null);
                    return 0;
                }
                th thVar = new th();
                thVar.b((int) (latLng.latitude * 1000000.0d), (int) (latLng.longitude * 1000000.0d));
                thVar.a(fC);
                thVar.f33024a = this.f30351j;
                thVar.f33053f = cancelableCallback;
                thVar.a(j16);
                ((VectorMap) this.f30343b.e_).a(thVar);
                return 0;
            }
        }
        return -1;
    }

    private int a(LatLngBounds latLngBounds, int i16, int i17, int i18, int i19, boolean z16, long j16, TencentMap.CancelableCallback cancelableCallback) {
        LatLng latLng;
        float f16;
        if (latLngBounds == null || latLngBounds.northeast == null || latLngBounds.southwest == null) {
            return -1;
        }
        int iAj = this.f30343b.aj();
        int iAk = this.f30343b.ak();
        LogUtil.b("newLatLngBoundsRects : " + iAj + "x" + iAk);
        if (i16 + i17 + this.f30358q + this.f30360s >= iAj || i18 + i19 + this.f30359r + this.f30361t >= iAk) {
            return -1;
        }
        CameraPosition cameraPosition = ((VectorMap) this.f30343b.e_).getCameraPosition();
        CameraPosition cameraPositionCalculateMapOverLook = ((VectorMap) this.f30343b.e_).calculateMapOverLook(latLngBounds, new RectF(0.0f, 0.0f, iAj, iAk), cameraPosition.tilt, cameraPosition.bearing, i16, i18, i17, i19);
        LatLng latLng2 = new LatLng(0.0d, 0.0d);
        if (cameraPositionCalculateMapOverLook != null) {
            f16 = cameraPositionCalculateMapOverLook.zoom;
            latLng = cameraPositionCalculateMapOverLook.target;
        } else {
            latLng = latLng2;
            f16 = 0.0f;
        }
        if (f16 < 0.0f) {
            return (int) f16;
        }
        float fC = c(f16);
        if (!z16) {
            ((VectorMap) this.f30343b.e_).a((int) (latLng.latitude * 1000000.0d), (int) (latLng.longitude * 1000000.0d));
            a(fC, false, j16, (TencentMap.CancelableCallback) null);
        } else {
            th thVar = new th();
            thVar.b((int) (latLng.latitude * 1000000.0d), (int) (latLng.longitude * 1000000.0d));
            thVar.a(fC);
            thVar.f33024a = this.f30351j;
            thVar.f33053f = cancelableCallback;
            thVar.a(j16);
            ((VectorMap) this.f30343b.e_).a(thVar);
        }
        return 0;
    }

    private int a(List<ez> list, int i16, int i17, int i18, int i19, boolean z16, long j16, TencentMap.CancelableCallback cancelableCallback) {
        ey projection = ((VectorMap) this.f30343b.e_).getProjection();
        if (projection == null) {
            return Integer.MIN_VALUE;
        }
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (ez ezVar : list) {
                if (ezVar != null && ezVar.getGroupBounds() != null) {
                    arrayList.addAll(ezVar.getGroupBounds());
                }
            }
            if (i16 + i17 <= this.f30343b.Z && i18 + i19 <= this.f30343b.f33596aa) {
                projection.a(arrayList, null, new Rect(i16, i18, i17, i19), new ey.a() { // from class: com.tencent.mapsdk.internal.bg.3

                    /* renamed from: a */
                    final /* synthetic */ boolean f30370a;

                    /* renamed from: b */
                    final /* synthetic */ TencentMap.CancelableCallback f30371b;

                    /* renamed from: c */
                    final /* synthetic */ long f30372c;

                    /* renamed from: com.tencent.mapsdk.internal.bg$3$1 */
                    public class AnonymousClass1 implements Runnable {

                        /* renamed from: a */
                        final /* synthetic */ float f30374a;

                        /* renamed from: b */
                        final /* synthetic */ GeoPoint f30375b;

                        public AnonymousClass1(float f162, GeoPoint geoPoint2) {
                            f = f162;
                            geoPoint = geoPoint2;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (bg.this.f30343b == null) {
                                return;
                            }
                            AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                            if (!z) {
                                VectorMap vectorMap = (VectorMap) bg.this.f30343b.e_;
                                GeoPoint geoPoint2 = geoPoint;
                                vectorMap.f33928o.f31949k.a(geoPoint2.getLatitudeE6(), geoPoint2.getLongitudeE6(), 1);
                                ((VectorMap) bg.this.f30343b.e_).a(bg.this.a(f));
                                return;
                            }
                            double dB = (((int) bg.this.b()) - (Math.log(1.0f / bg.this.a(f)) / Math.log(2.0d))) - 2.0d;
                            if (dB < 0.0d) {
                                dB = 0.0d;
                            }
                            th thVar = new th();
                            thVar.b(geoPoint.getLatitudeE6(), geoPoint.getLongitudeE6());
                            thVar.a((float) dB);
                            AnonymousClass3 anonymousClass32 = AnonymousClass3.this;
                            thVar.f33024a = bg.this.f30351j;
                            thVar.f33053f = cancelableCallback;
                            thVar.a(j);
                            ((VectorMap) bg.this.f30343b.e_).a(thVar);
                        }
                    }

                    public AnonymousClass3(boolean z162, TencentMap.CancelableCallback cancelableCallback2, long j162) {
                        z = z162;
                        cancelableCallback = cancelableCallback2;
                        j = j162;
                    }

                    @Override // com.tencent.mapsdk.internal.ey.a
                    public final void a(float f162, GeoPoint geoPoint2) {
                        if (bg.this.f30343b == null) {
                            return;
                        }
                        ko.a(new Runnable() { // from class: com.tencent.mapsdk.internal.bg.3.1

                            /* renamed from: a */
                            final /* synthetic */ float f30374a;

                            /* renamed from: b */
                            final /* synthetic */ GeoPoint f30375b;

                            public AnonymousClass1(float f1622, GeoPoint geoPoint22) {
                                f = f1622;
                                geoPoint = geoPoint22;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                if (bg.this.f30343b == null) {
                                    return;
                                }
                                AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                                if (!z) {
                                    VectorMap vectorMap = (VectorMap) bg.this.f30343b.e_;
                                    GeoPoint geoPoint22 = geoPoint;
                                    vectorMap.f33928o.f31949k.a(geoPoint22.getLatitudeE6(), geoPoint22.getLongitudeE6(), 1);
                                    ((VectorMap) bg.this.f30343b.e_).a(bg.this.a(f));
                                    return;
                                }
                                double dB = (((int) bg.this.b()) - (Math.log(1.0f / bg.this.a(f)) / Math.log(2.0d))) - 2.0d;
                                if (dB < 0.0d) {
                                    dB = 0.0d;
                                }
                                th thVar = new th();
                                thVar.b(geoPoint.getLatitudeE6(), geoPoint.getLongitudeE6());
                                thVar.a((float) dB);
                                AnonymousClass3 anonymousClass32 = AnonymousClass3.this;
                                thVar.f33024a = bg.this.f30351j;
                                thVar.f33053f = cancelableCallback;
                                thVar.a(j);
                                ((VectorMap) bg.this.f30343b.e_).a(thVar);
                            }
                        });
                    }
                });
                return 0;
            }
        }
        return -1;
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final CameraPosition a() {
        LatLng latLngA = kr.a(((VectorMap) this.f30343b.e_).r());
        float fV = ((VectorMap) this.f30343b.e_).v();
        if (fV < 0.0f) {
            fV = (fV % 360.0f) + 360.0f;
        }
        return CameraPosition.builder().zoom(D()).target(latLngA).bearing(fV).tilt(((VectorMap) this.f30343b.e_).w()).build();
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final int a(CameraUpdate cameraUpdate) {
        CamerParameter params;
        if (cameraUpdate == null || (params = cameraUpdate.getParams()) == null) {
            return -1;
        }
        this.f30366y = cameraUpdate;
        int iA = 0;
        switch (params.iCamerType) {
            case 0:
                a(false, 0L, (TencentMap.CancelableCallback) null);
                break;
            case 1:
                b(false, 0L, null);
                break;
            case 2:
                a(params.scrollBy_xPixel, params.scrollBy_yPixel, false, 0L, (TencentMap.CancelableCallback) null);
                break;
            case 3:
                a(params.zoomTo_zoom, false, 0L, (TencentMap.CancelableCallback) null);
                break;
            case 4:
                b(params.zoomBy_amount, false, 0L, null);
                break;
            case 5:
                float f16 = params.zoomBy_Point_amount;
                Point point = params.zoomBy_Point_focus;
                a(f16, point.x, point.y, false, 0L, (TencentMap.CancelableCallback) null);
                break;
            case 6:
                a(params.newCameraPosition_cameraPosition, false, 0L, (TencentMap.CancelableCallback) null);
                break;
            case 7:
                LatLng latLng = params.newLatLng_latLng;
                if (latLng != null) {
                    a(latLng.latitude, latLng.longitude, false, 0L, (TencentMap.CancelableCallback) null);
                    break;
                }
                break;
            case 8:
                LatLng latLng2 = params.newLatLngZoom_latLng;
                if (latLng2 != null) {
                    a(latLng2.latitude, latLng2.longitude, params.newLatLngZoom_zoom, false, 0L, (TencentMap.CancelableCallback) null);
                    break;
                }
                break;
            case 9:
                iA = a(params.newLatLngBounds_bounds, params.newLatLngBounds_padding, false, 0L, (TencentMap.CancelableCallback) null);
                break;
            case 10:
                LatLngBounds latLngBounds = params.newLatLngBounds_dimension_bounds;
                int i16 = params.newLatLngBounds_dimension_padding;
                iA = a(latLngBounds, i16, i16, i16, i16, false, 0L, (TencentMap.CancelableCallback) null);
                break;
            case 11:
                iA = a(params.newLatLngBounds_dimension_bounds, params.newLatLngBoundsRects_padLeft, params.newLatLngBoundsRects_padRight, params.newLatLngBoundsRects_padTop, params.newLatLngBoundsRects_padBom, false, 0L, (TencentMap.CancelableCallback) null);
                break;
            case 12:
                b(params.rotateto_rotate, params.rotateto_skew, false, 0L, null);
                break;
            case 13:
                return a(b(params.elements), params.newLatLngBoundsRects_padLeft, params.newLatLngBoundsRects_padRight, params.newLatLngBoundsRects_padTop, params.newLatLngBoundsRects_padBom, false, 0L, (TencentMap.CancelableCallback) null);
        }
        if (iA == 0) {
            this.f30366y = null;
        }
        return iA;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00fa  */
    @Override // com.tencent.mapsdk.internal.ai
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int a(com.tencent.tencentmap.mapsdk.maps.CameraUpdate r16, long r17, com.tencent.tencentmap.mapsdk.maps.TencentMap.CancelableCallback r19) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.bg.a(com.tencent.tencentmap.mapsdk.maps.CameraUpdate, long, com.tencent.tencentmap.mapsdk.maps.TencentMap$CancelableCallback):int");
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void a(int i16) {
        int iF = f();
        this.f30362u = i16;
        if (i16 == iF || iF == 1011 || iF == 1008) {
            return;
        }
        rr rrVar = this.f30346e;
        if (rrVar != null) {
            rq rqVarA = rrVar.a(i16);
            if (rqVarA != null) {
                i16 = rqVarA.f32682a;
                hg hgVar = this.f30343b.f33689as.f30440e;
                if (hgVar != null) {
                    hgVar.q().a(rqVarA.f32683b);
                }
            } else if (i16 >= 1000) {
                i16 -= 1000;
            } else if (i16 > 8 && i16 < 989) {
                i16 += 11;
            }
        }
        this.f30343b.f33689as.f(i16);
        hn.q();
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void a(boolean z16) {
        VectorMap vectorMap = (VectorMap) this.f30343b.e_;
        if (z16) {
            vectorMap.b(true);
        } else {
            vectorMap.b(false);
        }
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void a(TencentMap.OnMapClickListener onMapClickListener) {
        this.f30343b.f33618q = onMapClickListener;
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void a(TencentMap.OnMapLongClickListener onMapLongClickListener) {
        this.f30343b.f33621t = onMapLongClickListener;
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void a(TencentMap.OnCameraChangeListener onCameraChangeListener) {
        if (this.f30343b == null) {
            return;
        }
        this.f30343b.B = onCameraChangeListener;
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void a(TencentMap.OnScaleViewChangedListener onScaleViewChangedListener) {
        if (this.f30343b == null) {
            return;
        }
        this.f30343b.A = onScaleViewChangedListener;
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void a(TencentMap.OnDismissCallback onDismissCallback) {
        this.f30343b.f33622u = onDismissCallback;
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void a(LatLng latLng, float f16, float f17) {
        a(latLng, f16, f17, 0.0f, true);
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void a(LatLng latLng, float f16, float f17, float f18, boolean z16) {
        th thVar = new th();
        thVar.b((int) (latLng.latitude * 1000000.0d), (int) (latLng.longitude * 1000000.0d));
        thVar.a(f18);
        thVar.c(f16);
        thVar.d(f17);
        thVar.f33024a = this.f30351j;
        thVar.f33054g = true;
        thVar.a(1000L);
        if (z16) {
            thVar.a(this.f30343b.G, this.f30343b.H);
        } else {
            thVar.a(this.f30343b.I, this.f30343b.f33595J);
        }
        ((VectorMap) this.f30343b.e_).y();
        ((VectorMap) this.f30343b.e_).a(thVar);
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final float a(LatLng latLng, LatLng latLng2) {
        return a(0, 0, 0, 0, latLng, latLng2, (LatLng) null);
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void a(Handler handler, Bitmap.Config config, int i16) {
        tr trVar = this.f30343b;
        trVar.D = handler;
        trVar.F = config;
        if (i16 >= 0) {
            trVar.E = SystemClock.elapsedRealtime() + i16;
        } else {
            trVar.E = Database.DictDefaultMatchValue;
        }
        trVar.J();
        trVar.H();
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final String a(LatLng latLng) {
        if (latLng == null) {
            return null;
        }
        return ((VectorMap) this.f30343b.e_).f33928o.a(GeoPoint.from(latLng));
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void a(TencentMapGestureListener tencentMapGestureListener) {
        if (this.f30343b == null) {
            return;
        }
        tr trVar = this.f30343b;
        if (trVar.f33681ak == null) {
            trVar.f33681ak = new TencentMapGestureListenerList();
        }
        trVar.f33681ak.addListener(tencentMapGestureListener);
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void a(float f16, float f17) {
        if (this.f30343b == null) {
            return;
        }
        if (f16 < 0.0f) {
            f16 = 0.0f;
        } else if (f16 > 1.0f) {
            f16 = 1.0f;
        }
        if (f17 < 0.0f) {
            f17 = 0.0f;
        } else if (f17 > 1.0f) {
            f17 = 1.0f;
        }
        this.f30343b.c((int) (this.f30343b.Z * f16), (int) (this.f30343b.f33596aa * f17));
        this.f30343b.K = f16;
        this.f30343b.L = f17;
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void a(int i16, int i17) {
        if (this.f30343b == null) {
            return;
        }
        this.f30343b.a(i16, i17);
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void a(TencentMap.OnCompassClickedListener onCompassClickedListener) {
        if (this.f30343b != null) {
            this.f30343b.f33627z = onCompassClickedListener;
        }
    }

    public final float a(float f16, int i16, int i17, int i18, int i19, LatLng latLng, LatLng latLng2) {
        int i26 = this.f30343b.Z;
        int i27 = this.f30343b.f33596aa;
        if (i26 == 0 || i27 == 0 || latLng == null || latLng2 == null) {
            return 0.0f;
        }
        fu fuVarA = this.f30365x.a(this.f30344c, latLng);
        fu fuVarA2 = this.f30365x.a(this.f30344c, latLng2);
        double dAbs = fuVarA2.f30905a - fuVarA.f30905a;
        if (dAbs < 0.0d) {
            dAbs = Math.abs(dAbs);
        }
        double dAbs2 = fuVarA2.f30906b - fuVarA.f30906b;
        if (dAbs2 < 0.0d) {
            dAbs2 = Math.abs(dAbs2);
        }
        double d16 = dAbs * 1.0d;
        double d17 = dAbs2 * 1.0d;
        int i28 = (i26 - i16) - i17;
        int i29 = (i27 - i18) - i19;
        if (f16 == 90.0f) {
            f16 = 89.0f;
        }
        int iCos = (int) (i29 / Math.cos((f16 * 3.141592653589793d) / 180.0d));
        if (i28 <= 0) {
            i28 = 1;
        }
        if (iCos <= 0) {
            iCos = 1;
        }
        double dLog = Math.log(d16 / i28) / Math.log(2.0d);
        double dLog2 = Math.log(d17 / iCos) / Math.log(2.0d);
        if (dLog < 0.0d) {
            dLog = 0.0d;
        }
        return (float) (20.0d - Math.max(dLog, dLog2 >= 0.0d ? dLog2 : 0.0d));
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int a(int r6, int r7, int r8, int r9, boolean r10) {
        /*
            r5 = this;
            com.tencent.mapsdk.internal.tr r0 = r5.f30343b
            M extends com.tencent.mapsdk.internal.bl r0 = r0.e_
            com.tencent.mapsdk.vector.VectorMap r0 = (com.tencent.mapsdk.vector.VectorMap) r0
            com.tencent.mapsdk.internal.ne r0 = r0.f33928o
            com.tencent.mapsdk.internal.ad r0 = r0.f31949k
            r0.H = r6
            r0.I = r7
            r0.f30252J = r8
            r0.K = r9
            android.graphics.Rect r1 = r0.C
            r2 = 0
            r3 = -1
            if (r1 == 0) goto L47
            int r1 = r1.width()
            if (r1 <= 0) goto L47
            android.graphics.Rect r1 = r0.C
            int r1 = r1.height()
            if (r1 <= 0) goto L47
            int r1 = r6 + r8
            android.graphics.Rect r4 = r0.C
            int r4 = r4.width()
            if (r1 > r4) goto L6b
            int r1 = r7 + r9
            android.graphics.Rect r4 = r0.C
            int r4 = r4.height()
            if (r1 <= r4) goto L3b
            goto L6b
        L3b:
            android.graphics.PointF r1 = r0.a()
            float r3 = r1.x
            float r1 = r1.y
            r0.a(r3, r1, r10)
            goto L6e
        L47:
            com.tencent.mapsdk.internal.ad$1 r1 = new com.tencent.mapsdk.internal.ad$1
            r1.<init>(r10)
            r0.a(r1)
            com.tencent.mapsdk.internal.bd r10 = r0.f30267z
            boolean r0 = r10 instanceof com.tencent.mapsdk.internal.ne
            if (r0 == 0) goto L6d
            com.tencent.mapsdk.internal.ne r10 = (com.tencent.mapsdk.internal.ne) r10
            android.content.Context r10 = r10.getContext()
            int r0 = r6 + r8
            int r1 = com.tencent.mapsdk.internal.hs.b(r10)
            if (r0 > r1) goto L6b
            int r0 = r7 + r9
            int r10 = com.tencent.mapsdk.internal.hs.c(r10)
            if (r0 <= r10) goto L6e
        L6b:
            r2 = r3
            goto L6e
        L6d:
            r2 = -2
        L6e:
            if (r2 != 0) goto L78
            r5.f30358q = r6
            r5.f30359r = r7
            r5.f30360s = r8
            r5.f30361t = r9
        L78:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.bg.a(int, int, int, int, boolean):int");
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final float a(LatLngBounds latLngBounds, float f16, int i16, boolean z16) {
        int i17;
        if (latLngBounds == null) {
            return 0.0f;
        }
        if (z16) {
            i17 = this.f30343b.H;
        } else {
            i17 = this.f30343b.f33595J;
        }
        float f17 = !z16 ? 0.0f : f16;
        if (i17 < 0) {
            i17 = this.f30343b.Z / 2;
        }
        return a(f17, 0, 0, i16, this.f30343b.f33596aa - i17, latLngBounds.southwest, latLngBounds.northeast);
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final float a(LatLng latLng, LatLng latLng2, float f16, int i16, boolean z16) {
        if (latLng == null || latLng2 == null) {
            return 0.0f;
        }
        LatLngBounds.Builder builder = new LatLngBounds.Builder();
        builder.include(latLng);
        builder.include(latLng2);
        return a(!z16 ? 0.0f : f16, 0, 0, i16, 0, builder.build().southwest, builder.build().northeast);
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final float a(LatLng latLng, LatLng latLng2, float f16, int i16, int i17, int i18, int i19, boolean z16) {
        if (latLng == null || latLng2 == null) {
            return 0.0f;
        }
        LatLngBounds.Builder builder = new LatLngBounds.Builder();
        builder.include(latLng);
        builder.include(latLng2);
        return a(!z16 ? 0.0f : f16, i16, i17, i18, i19, builder.build().southwest, builder.build().northeast);
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final float a(int i16, int i17, int i18, int i19, LatLng latLng, LatLng latLng2, LatLng latLng3) {
        return this.f30365x.a(latLng, latLng2, i16, i17, i18, i19, latLng3);
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final CameraPosition a(List<ez> list, List<LatLng> list2, int i16, int i17, int i18, int i19) {
        if (this.f30343b.Z != 0 && this.f30343b.f33596aa != 0) {
            if (i16 + i17 > this.f30343b.Z || i18 + i19 > this.f30343b.f33596aa) {
                return null;
            }
        } else {
            int iB = hs.b(this.f30344c);
            int iC = hs.c(this.f30344c);
            if (i16 + i17 > iB || i18 + i19 > iC) {
                return null;
            }
        }
        ey projection = ((VectorMap) this.f30343b.e_).getProjection();
        if (projection == null) {
            return null;
        }
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (ez ezVar : list) {
                if (ezVar != null && ezVar.getGroupBounds() != null) {
                    arrayList.addAll(ezVar.getGroupBounds());
                }
            }
            Rect rect = new Rect(i16, i18, i17, i19);
            this.f30349h = null;
            projection.a(arrayList, GeoPoint.from(list2), rect, new ey.a() { // from class: com.tencent.mapsdk.internal.bg.4
                public AnonymousClass4() {
                }

                @Override // com.tencent.mapsdk.internal.ey.a
                public final void a(float f16, GeoPoint geoPoint) {
                    LatLng latLngA = kr.a(geoPoint);
                    double dLog = 20.0d - (Math.log(1.0f / f16) / Math.log(2.0d));
                    if (dLog < 0.0d) {
                        dLog = 0.0d;
                    }
                    bg bgVar = bg.this;
                    bgVar.f30349h = new CameraPosition(latLngA, (float) dLog, ((VectorMap) bgVar.f30343b.e_).w(), ((VectorMap) bg.this.f30343b.e_).v());
                    synchronized (bg.this.f30350i) {
                        bg.this.f30350i.notifyAll();
                    }
                }
            });
            synchronized (this.f30350i) {
                try {
                    this.f30350i.wait(1000L);
                } catch (InterruptedException e16) {
                    LogUtil.d(Log.getStackTraceString(e16));
                    Thread.currentThread().interrupt();
                }
            }
            return this.f30349h;
        }
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        if (list2.size() == 1) {
            return new CameraPosition(list2.get(0), ((VectorMap) this.f30343b.e_).f33928o.f31961w.a(), ((VectorMap) this.f30343b.e_).w(), ((VectorMap) this.f30343b.e_).v());
        }
        double d16 = 0.0d;
        double d17 = 0.0d;
        double d18 = 0.0d;
        double d19 = 0.0d;
        double d26 = 0.0d;
        for (LatLng latLng : list2) {
            if (latLng != null) {
                if (d17 == d16) {
                    d17 = latLng.latitude;
                }
                if (d18 == d16) {
                    d18 = latLng.longitude;
                }
                double d27 = d17;
                double d28 = d19;
                if (d28 == d16) {
                    d28 = latLng.latitude;
                }
                double d29 = d26;
                if (d29 == d16) {
                    d29 = latLng.longitude;
                }
                d26 = d29;
                double d36 = latLng.latitude;
                double d37 = d27;
                if (d36 < d37) {
                    d37 = d36;
                }
                if (d36 > d28) {
                    d28 = d36;
                }
                double d38 = latLng.longitude;
                if (d38 < d18) {
                    d18 = d38;
                }
                if (d38 > d26) {
                    d26 = d38;
                }
                d19 = d28;
                d17 = d37;
            } else {
                d17 = d17;
                d16 = 0.0d;
            }
        }
        LatLng latLng2 = new LatLng(d17, d18);
        LatLng latLng3 = new LatLng(d19, d26);
        LatLng latLng4 = new LatLng(0.0d, 0.0d);
        float fA = a(i16, i17, i18, i19, latLng2, latLng3, latLng4);
        if (fA < 0.0f) {
            return null;
        }
        return new CameraPosition(latLng4, fA, ((VectorMap) this.f30343b.e_).w(), ((VectorMap) this.f30343b.e_).v());
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final CameraPosition a(List<ez> list, List<LatLng> list2, int i16, int i17, int i18, int i19, TencentMap.AsyncOperateCallback<CameraPosition> asyncOperateCallback) {
        if (this.f30343b.Z != 0 && this.f30343b.f33596aa != 0) {
            if (i16 + i17 > this.f30343b.Z || i18 + i19 > this.f30343b.f33596aa) {
                if (asyncOperateCallback != null) {
                    asyncOperateCallback.onOperateFinished(null);
                }
                return null;
            }
        } else {
            hs.b(this.f30344c);
            hs.c(this.f30344c);
        }
        ey projection = ((VectorMap) this.f30343b.e_).getProjection();
        if (projection == null) {
            return null;
        }
        if (list.isEmpty()) {
            if (list2 == null || list2.isEmpty()) {
                if (asyncOperateCallback != null) {
                    asyncOperateCallback.onOperateFinished(null);
                }
                return null;
            }
            if (list2.size() == 1) {
                CameraPosition cameraPosition = new CameraPosition(list2.get(0), ((VectorMap) this.f30343b.e_).t(), ((VectorMap) this.f30343b.e_).w(), ((VectorMap) this.f30343b.e_).v());
                if (asyncOperateCallback != null) {
                    asyncOperateCallback.onOperateFinished(cameraPosition);
                }
                return cameraPosition;
            }
            Iterator<LatLng> it = list2.iterator();
            double d16 = 0.0d;
            double d17 = 0.0d;
            double d18 = 0.0d;
            double d19 = 0.0d;
            double d26 = 0.0d;
            while (it.hasNext()) {
                LatLng next = it.next();
                if (next != null) {
                    if (d17 == d16) {
                        d17 = next.latitude;
                    }
                    if (d18 == d16) {
                        d18 = next.longitude;
                    }
                    double d27 = d17;
                    double d28 = d19;
                    if (d28 == d16) {
                        d28 = next.latitude;
                    }
                    Iterator<LatLng> it5 = it;
                    double d29 = d26;
                    if (d29 == d16) {
                        d29 = next.longitude;
                    }
                    d26 = d29;
                    double d36 = next.latitude;
                    double d37 = d27;
                    if (d36 < d37) {
                        d37 = d36;
                    }
                    if (d36 > d28) {
                        d28 = d36;
                    }
                    double d38 = next.longitude;
                    if (d38 < d18) {
                        d18 = d38;
                    }
                    if (d38 > d26) {
                        d26 = d38;
                    }
                    d19 = d28;
                    it = it5;
                    d17 = d37;
                } else {
                    it = it;
                    d17 = d17;
                    d16 = 0.0d;
                }
            }
            LatLng latLng = new LatLng(d17, d18);
            LatLng latLng2 = new LatLng(d19, d26);
            LatLng latLng3 = new LatLng(0.0d, 0.0d);
            float fA = a(i16, i17, i18, i19, latLng, latLng2, latLng3);
            if (fA < 0.0f) {
                if (asyncOperateCallback != null) {
                    asyncOperateCallback.onOperateFinished(null);
                }
                return null;
            }
            CameraPosition cameraPosition2 = new CameraPosition(latLng3, fA, ((VectorMap) this.f30343b.e_).w(), ((VectorMap) this.f30343b.e_).v());
            if (asyncOperateCallback != null) {
                asyncOperateCallback.onOperateFinished(cameraPosition2);
            }
            return cameraPosition2;
        }
        ArrayList arrayList = new ArrayList();
        for (ez ezVar : list) {
            if (ezVar != null && ezVar.getGroupBounds() != null) {
                arrayList.addAll(ezVar.getGroupBounds());
            }
        }
        Rect rect = new Rect(i16, i18, i17, i19);
        this.f30349h = null;
        projection.a(arrayList, GeoPoint.from(list2), rect, new ey.a() { // from class: com.tencent.mapsdk.internal.bg.5

            /* renamed from: a */
            final /* synthetic */ TencentMap.AsyncOperateCallback f30378a;

            public AnonymousClass5(TencentMap.AsyncOperateCallback asyncOperateCallback2) {
                asyncOperateCallback = asyncOperateCallback2;
            }

            @Override // com.tencent.mapsdk.internal.ey.a
            public final void a(float f16, GeoPoint geoPoint) {
                LatLng latLngA = kr.a(geoPoint);
                double dLog = 20.0d - (Math.log(1.0f / f16) / Math.log(2.0d));
                if (dLog < 0.0d) {
                    dLog = 0.0d;
                }
                bg bgVar = bg.this;
                bgVar.f30349h = new CameraPosition(latLngA, (float) dLog, ((VectorMap) bgVar.f30343b.e_).w(), ((VectorMap) bg.this.f30343b.e_).v());
                TencentMap.AsyncOperateCallback asyncOperateCallback2 = asyncOperateCallback;
                if (asyncOperateCallback2 != null) {
                    asyncOperateCallback2.onOperateFinished(bg.this.f30349h);
                }
            }
        });
        return null;
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void a(float f16, float f17, boolean z16) {
        if (this.f30343b == null) {
            return;
        }
        ad adVar = ((VectorMap) this.f30343b.e_).f33928o.f31949k;
        adVar.N = true;
        adVar.a(f16, f17, z16);
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void a(LatLng latLng, float f16, float f17, float f18) {
        th thVar = new th();
        thVar.b((int) (latLng.latitude * 1000000.0d), (int) (latLng.longitude * 1000000.0d));
        thVar.a(f18);
        thVar.c(f16);
        thVar.d(f17);
        thVar.f33024a = this.f30351j;
        thVar.f33054g = true;
        thVar.a(1000L);
        ((VectorMap) this.f30343b.e_).y();
        ((VectorMap) this.f30343b.e_).a(thVar);
    }

    private void a(int i16, int i17, int i18, int i19) {
        tk tkVar;
        ne neVar = ((VectorMap) this.f30343b.e_).f33928o;
        if (neVar == null || (tkVar = neVar.f31947i) == null) {
            return;
        }
        tkVar.a(tkVar.new AnonymousClass27(i17, i16, i18, i19));
    }

    private void a(float f16, float f17, float f18) {
        tr trVar = this.f30343b;
        ne neVar = trVar.f33689as;
        if (neVar != null) {
            float f19 = neVar.f31949k.A.f33825b.f33859l;
            float fC = tz.c(f18);
            boolean z16 = ((double) Math.abs(f19 - fC)) > 1.0E-4d;
            trVar.f33691au = 0;
            ko.a(new tz.AnonymousClass1((f17 - trVar.f33690at) / 10.0f, f16, f17, f18, z16, fC));
        }
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void a(TencentMap.OnMapLoadedCallback onMapLoadedCallback) {
        this.f30343b.f33680aj.add(onMapLoadedCallback);
    }

    private float a(double d16, LatLng latLng) {
        ey eyVar;
        if (latLng == null) {
            return 0.0f;
        }
        GeoPoint geoPoint = new GeoPoint((int) (latLng.latitude * 1000000.0d), (int) (latLng.longitude * 1000000.0d));
        ne neVar = ((VectorMap) this.f30343b.e_).f33928o;
        if (neVar.f31961w != null && (eyVar = neVar.f31954p) != null) {
            double dMetersPerPixel = eyVar.metersPerPixel(geoPoint.getLatitudeE6() / 1000000.0d);
            if (dMetersPerPixel != 0.0d) {
                return (float) (d16 / dMetersPerPixel);
            }
        }
        return 0.0f;
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final List<Rect> a(List<String> list) {
        qv qvVar;
        ArrayList arrayList = null;
        if (list != null && !list.isEmpty()) {
            if (this.f30343b == null) {
                return null;
            }
            arrayList = new ArrayList(list.size());
            ey projection = ((VectorMap) this.f30343b.e_).getProjection();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                po poVarC = this.f30343b.c(it.next());
                if (poVarC != null) {
                    if (poVarC instanceof pp) {
                        arrayList.add(((pp) poVarC).getScreenBound(projection));
                    } else if ((poVarC instanceof pr) && (qvVar = ((pr) poVarC).f32171b) != null) {
                        arrayList.add(qvVar.getScreenBound(projection));
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void a(Language language) {
        VectorMap vectorMap;
        if (this.f30343b == null || (vectorMap = (VectorMap) this.f30343b.e_) == null) {
            return;
        }
        vectorMap.setLanguage(language);
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void a(fi fiVar) {
        VectorMap vectorMap;
        if (this.f30343b == null || (vectorMap = (VectorMap) this.f30343b.e_) == null) {
            return;
        }
        vectorMap.f33928o.a(fiVar);
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void a(List<MapRouteSection> list, List<LatLng> list2) {
        VectorMap vectorMap;
        if (this.f30343b == null || (vectorMap = (VectorMap) this.f30343b.e_) == null) {
            return;
        }
        List<GeoPoint> listFrom = GeoPoint.from(list2);
        ne neVar = vectorMap.f33928o;
        if (neVar.C == null) {
            neVar.C = neVar.new d();
        }
        ne.d dVar = neVar.C;
        dVar.f31976a = list;
        dVar.f31977b = listFrom;
        ne.this.f31947i.a(list, listFrom);
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void a(TencentMap.OnIndoorStateChangeListener onIndoorStateChangeListener) {
        this.f30343b.a(onIndoorStateChangeListener);
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void a(String str) {
        ne neVar;
        if (this.f30343b == null || (neVar = this.f30343b.f33689as) == null) {
            return;
        }
        tk tkVar = neVar.f31947i;
        if (tkVar != null) {
            tkVar.a(tkVar.new AnonymousClass36(str));
        }
        neVar.f31963y = true;
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final TileOverlay a(TileOverlayOptions tileOverlayOptions) {
        re reVar = this.f30355n;
        if (reVar == null) {
            return null;
        }
        return reVar.b(tileOverlayOptions);
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final CustomLayer a(CustomLayerOptions customLayerOptions) {
        int i16;
        qh qhVar = this.f30347f;
        if (qhVar != null && this.f30355n != null && qhVar.f32368a != null) {
            customLayerOptions.getLayerId();
            lb.b(kx.f31638a, qhVar.f32370c);
            re reVar = qhVar.f32368a;
            TileOverlayOptions tileOverlayOptions = new TileOverlayOptions();
            String str = "custom_layer_" + li.a(customLayerOptions.getLayerId());
            tileOverlayOptions.diskCacheDir(str);
            tileOverlayOptions.reuseTile(true);
            tileOverlayOptions.levelOffset(0);
            qi qiVarA = qhVar.a(customLayerOptions.getLayerId());
            lb.a(kx.f31638a, "cache_dir", (Object) str, qhVar.f32370c);
            if (qiVarA != null) {
                lb.a(kx.f31638a, ProviderConstants.API_COLNAME_FEATURE_VERSION, (Object) qiVarA.f32382b, qhVar.f32370c);
                lb.a(kx.f31638a, "minZoom", Integer.valueOf(qiVarA.f32384d), qhVar.f32370c);
                lb.a(kx.f31638a, "maxZoom", Integer.valueOf(qiVarA.f32383c), qhVar.f32370c);
                lb.a(kx.f31638a, "layerId", (Object) qiVarA.f32381a, qhVar.f32370c);
                tileOverlayOptions.tileProvider(qhVar.new AnonymousClass1(qiVarA));
                tileOverlayOptions.versionInfo(qiVarA.f32382b);
            }
            qz qzVarA = reVar.a(tileOverlayOptions);
            qi qiVarA2 = qhVar.a(customLayerOptions.getLayerId());
            if (qzVarA != null && qiVarA2 != null) {
                if (qiVarA2.f32385e) {
                    qzVarA.a(true);
                    qiVarA2.f32385e = false;
                }
                int i17 = qiVarA2.f32384d;
                int i18 = qiVarA2.f32383c;
                re reVar2 = qzVarA.f32566q;
                if (reVar2 != null && (i16 = qzVarA.f32565p) >= 0) {
                    reVar2.a(i16, i17, i18);
                }
                qzVarA.a(qiVarA2.f32384d, qiVarA2.f32383c);
                qhVar.f32368a.f32588h.f30440e.c().f31206a++;
                lb.d(kx.f31638a, qhVar.f32370c);
                return new at(qzVarA);
            }
        }
        return null;
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void a(String str, String str2) {
        ne neVar;
        if (this.f30343b == null || this.f30343b.e_ == 0 || (neVar = this.f30343b.f33689as) == null) {
            return;
        }
        hg hgVar = neVar.f30440e;
        if (hgVar != null && !TextUtils.isEmpty(str)) {
            hgVar.d().a(str).b();
        }
        neVar.a(str, str2);
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void a(LatLngBounds latLngBounds, int i16) {
        if (this.f30343b == null || this.f30343b.e_ == 0) {
            return;
        }
        this.f30343b.f33689as.a(latLngBounds, i16);
    }

    @Override // com.tencent.mapsdk.internal.ai
    public final void a(TencentMap.OnTrafficEventClickListener onTrafficEventClickListener) {
        if (this.f30343b == null || this.f30343b.e_ == 0) {
            return;
        }
        this.f30343b.f33602ag = onTrafficEventClickListener;
    }
}
