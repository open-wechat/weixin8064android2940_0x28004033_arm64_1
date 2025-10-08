package com.tencent.mapsdk.internal;

import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import com.tencent.map.lib.models.GeoPoint;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.internal.aa;
import com.tencent.mapsdk.internal.la;
import com.tencent.mapsdk.internal.ne;
import com.tencent.mapsdk.internal.tk.AnonymousClass38;
import com.tencent.mapsdk.vector.VectorMap;
import com.tencent.tencentmap.mapsdk.maps.CustomRender;
import com.tencent.tencentmap.mapsdk.maps.TencentMap;
import com.tencent.tencentmap.mapsdk.maps.TencentMapOptions;
import com.tencent.tencentmap.mapsdk.maps.model.GeometryConstants;
import com.tencent.tencentmap.mapsdk.maps.model.MapViewType;
import com.tencent.tencentmap.mapsdk.maps.model.TencentMapGestureListenerList;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes11.dex */
public abstract class tz extends bo<ne, VectorMap> implements az, pb {

    /* renamed from: j */
    private static final int f33678j = 10;

    /* renamed from: k */
    private static final int f33679k = 16;
    protected TencentMap.OnMarkerCollisionStatusListener aA;
    protected TencentMap.OnMarkerDragListener aB;
    protected TencentMap.OnMarkerClickListener aC;
    protected TencentMap.OnInfoWindowClickListener aD;
    protected TencentMap.OnMapFrameFinishCallback aE;

    /* renamed from: aj */
    public List<TencentMap.OnMapLoadedCallback> f33680aj;

    /* renamed from: ak */
    public TencentMapGestureListenerList f33681ak;

    /* renamed from: al */
    public boolean f33682al;

    /* renamed from: am */
    protected volatile boolean f33683am;

    /* renamed from: an */
    protected volatile boolean f33684an;

    /* renamed from: ao */
    protected volatile boolean f33685ao;

    /* renamed from: ap */
    public volatile boolean f33686ap;

    /* renamed from: aq */
    public volatile boolean f33687aq;

    /* renamed from: ar */
    public int f33688ar;

    /* renamed from: as */
    public ne f33689as;

    /* renamed from: at */
    public float f33690at;

    /* renamed from: au */
    public int f33691au;

    /* renamed from: av */
    protected WeakReference<bu> f33692av;

    /* renamed from: aw */
    public volatile boolean f33693aw;

    /* renamed from: ax */
    protected TencentMap.OnPolylineClickListener f33694ax;

    /* renamed from: ay */
    protected TencentMap.OnPolygonClickListener f33695ay;

    /* renamed from: az */
    public WeakReference<TencentMap.InfoWindowAdapter> f33696az;

    /* renamed from: g */
    private qk f33697g;

    /* renamed from: h */
    private nf f33698h;

    /* renamed from: i */
    private volatile boolean f33699i;

    /* renamed from: com.tencent.mapsdk.internal.tz$1 */
    public class AnonymousClass1 implements Runnable {

        /* renamed from: a */
        final /* synthetic */ float f33700a;

        /* renamed from: b */
        final /* synthetic */ float f33701b;

        /* renamed from: c */
        final /* synthetic */ float f33702c;

        /* renamed from: d */
        final /* synthetic */ float f33703d;

        /* renamed from: e */
        final /* synthetic */ boolean f33704e;

        /* renamed from: f */
        final /* synthetic */ float f33705f;

        /* renamed from: com.tencent.mapsdk.internal.tz$1$1 */
        public class RunnableC00421 implements Runnable {
            public RunnableC00421() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                tz.this.f33689as.f31949k.a(AnonymousClass1.this.f33705f);
            }
        }

        public AnonymousClass1(float f16, float f17, float f18, float f19, boolean z16, float f26) {
            this.f33700a = f16;
            this.f33701b = f17;
            this.f33702c = f18;
            this.f33703d = f19;
            this.f33704e = z16;
            this.f33705f = f26;
        }

        @Override // java.lang.Runnable
        public final void run() {
            tz.this.f33690at += this.f33700a;
            tz tzVar = tz.this;
            tz.a(tzVar, this.f33701b, tzVar.f33690at);
            if (tz.b(tz.this) < 10) {
                ko.a(this, 16L);
                return;
            }
            tz.a(tz.this, this.f33701b, this.f33702c);
            int iMax = tz.this.d().getMinScaleLevel() != -1 ? Math.max(3, tz.this.d().getMinScaleLevel()) : 3;
            int iMin = tz.this.d().getMaxScaleLevel() == -1 ? 20 : Math.min(22, tz.this.d().getMaxScaleLevel());
            float f16 = this.f33703d;
            if (f16 < iMax || f16 > iMin) {
                return;
            }
            if (this.f33704e) {
                tz.this.f33689as.f31949k.a((int) this.f33703d, (Runnable) new Runnable() { // from class: com.tencent.mapsdk.internal.tz.1.1
                    public RunnableC00421() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        tz.this.f33689as.f31949k.a(AnonymousClass1.this.f33705f);
                    }
                });
            } else {
                tz.this.f33689as.f31949k.a(this.f33705f);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tz$2 */
    public class AnonymousClass2 implements Runnable {
        public AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            for (TencentMap.OnMapLoadedCallback onMapLoadedCallback : tz.this.f33680aj) {
                if (onMapLoadedCallback != null) {
                    onMapLoadedCallback.onMapLoaded();
                }
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tz$3 */
    public static /* synthetic */ class AnonymousClass3 {

        /* renamed from: a */
        static final /* synthetic */ int[] f33709a;

        static {
            int[] iArr = new int[MapViewType.values().length];
            f33709a = iArr;
            try {
                iArr[MapViewType.TextureView.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f33709a[MapViewType.RenderLayer.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f33709a[MapViewType.SurfaceView.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static class a implements oo {

        /* renamed from: a */
        private final WeakReference<ne> f33710a;

        public a(ne neVar) {
            this.f33710a = new WeakReference<>(neVar);
        }

        @Override // com.tencent.mapsdk.internal.oo
        public final boolean a(int i16) {
            CustomRender customRender;
            ne neVar = this.f33710a.get();
            if (neVar == null || i16 != ne.b.AboveToplayer.f31973g || (customRender = neVar.I) == null) {
                return false;
            }
            customRender.onDrawFrame();
            return true;
        }
    }

    public tz(Context context, TencentMapOptions tencentMapOptions, ViewGroup viewGroup) {
        super(context, tencentMapOptions, viewGroup);
        this.f33680aj = new CopyOnWriteArrayList();
        this.f33681ak = null;
        this.f33682al = true;
        this.f33683am = false;
        this.f33684an = false;
        this.f33685ao = false;
        this.f33686ap = false;
        this.f33687aq = false;
        this.f33688ar = 0;
        this.f33690at = 0.5f;
        this.f33691au = 0;
        this.f33692av = null;
    }

    private void ad() {
        bu buVar;
        WeakReference<bu> weakReference = this.f33692av;
        if (weakReference == null || (buVar = weakReference.get()) == null) {
            return;
        }
        buVar.d();
    }

    private void af() throws InterruptedException {
        if (this.f33698h != null) {
            while (!this.f33698h.f31999b) {
                try {
                    this.f33698h.c();
                    this.f33698h.b();
                } catch (InterruptedException e16) {
                    LogUtil.b(Log.getStackTraceString(e16));
                }
                if (!this.f33698h.isAlive()) {
                    break;
                } else {
                    this.f33698h.join();
                }
            }
        }
        this.f33698h = null;
        this.f33699i = false;
    }

    private void ag() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        hg hgVar = ((ne) this.d_).f30440e;
        if (hgVar != null) {
            hgVar.a().a(true, jCurrentTimeMillis);
        }
        this.f33693aw = false;
    }

    private void ah() {
        this.f33693aw = true;
    }

    private void ai() {
        this.f33686ap = true;
        TencentMapGestureListenerList tencentMapGestureListenerList = this.f33681ak;
        if (tencentMapGestureListenerList == null || !this.f33682al) {
            return;
        }
        tencentMapGestureListenerList.onMapStable();
    }

    public static /* synthetic */ int b(tz tzVar) {
        int i16 = tzVar.f33691au;
        tzVar.f33691au = i16 + 1;
        return i16;
    }

    private void n(boolean z16) {
        bu buVar;
        WeakReference<bu> weakReference = this.f33692av;
        if (weakReference == null || (buVar = weakReference.get()) == null) {
            return;
        }
        buVar.setZOrderMediaOverlay(z16);
    }

    @Override // com.tencent.mapsdk.internal.az
    public final ol E() {
        ne neVar = this.f33689as;
        if (neVar == null) {
            return null;
        }
        return neVar.f31962x;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void F() {
        if (this.f33698h == null && this.f33689as != null) {
            this.f33698h = new nf(this.f33689as);
        }
        if (this.f33699i) {
            return;
        }
        try {
            this.f33698h.start();
            this.f33699i = true;
        } catch (Exception e16) {
            LogUtil.b("startTextureCreatorIfNeed failed", e16);
        }
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void G() throws InterruptedException {
        af();
        if (this.f33689as != null) {
            getEGLContextHash();
            this.f33689as.L();
        }
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void H() {
        bu buVar;
        WeakReference<bu> weakReference = this.f33692av;
        if (weakReference != null && (buVar = weakReference.get()) != null) {
            buVar.d();
        }
        ne neVar = this.f33689as;
        if (neVar != null) {
            neVar.f31963y = true;
        }
    }

    @Override // com.tencent.mapsdk.internal.az
    public final Context I() {
        return this.f30454d;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void J() {
        ne neVar = this.f33689as;
        if (neVar != null) {
            neVar.f31963y = true;
        }
    }

    @Override // com.tencent.mapsdk.internal.az
    public final boolean K() {
        ne neVar = this.f33689as;
        return neVar != null && neVar.P();
    }

    @Override // com.tencent.mapsdk.internal.az
    public final boolean L() {
        ne neVar = this.f33689as;
        if (neVar == null) {
            return false;
        }
        return neVar.R();
    }

    @Override // com.tencent.mapsdk.internal.az
    public final TencentMapOptions M() {
        return this.f30455e;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final boolean O() {
        return this.f33683am;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final TencentMap.OnPolylineClickListener P() {
        return this.f33694ax;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final TencentMap.OnPolygonClickListener Q() {
        return this.f33695ay;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final TencentMap.InfoWindowAdapter R() {
        WeakReference<TencentMap.InfoWindowAdapter> weakReference = this.f33696az;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    @Override // com.tencent.mapsdk.internal.az
    public final TencentMap.OnMarkerCollisionStatusListener S() {
        return this.aA;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final TencentMap.OnMarkerDragListener T() {
        return this.aB;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final TencentMap.OnMarkerClickListener U() {
        return this.aC;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final TencentMap.OnInfoWindowClickListener V() {
        return this.aD;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final TencentMap.OnMapFrameFinishCallback X() {
        return this.aE;
    }

    @Override // com.tencent.mapsdk.internal.bo
    public void Z() {
        super.Z();
        a(this.f30455e);
    }

    public void ae() {
    }

    public final int aj() {
        bu buVar;
        WeakReference<bu> weakReference = this.f33692av;
        if (weakReference == null || (buVar = weakReference.get()) == null) {
            return Integer.MAX_VALUE;
        }
        return buVar.getMapWidth();
    }

    public final int ak() {
        bu buVar;
        WeakReference<bu> weakReference = this.f33692av;
        if (weakReference == null || (buVar = weakReference.get()) == null) {
            return Integer.MAX_VALUE;
        }
        return buVar.getMapHeight();
    }

    public final boolean al() {
        Context context = this.f30454d;
        if (context == null) {
            return false;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
        return accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled();
    }

    public final void am() {
        if (!this.f33683am) {
            ko.a(new Runnable() { // from class: com.tencent.mapsdk.internal.tz.2
                public AnonymousClass2() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    for (TencentMap.OnMapLoadedCallback onMapLoadedCallback : tz.this.f33680aj) {
                        if (onMapLoadedCallback != null) {
                            onMapLoadedCallback.onMapLoaded();
                        }
                    }
                }
            });
        }
        this.f33683am = true;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final TencentMapOptions.MapUserSetting d() {
        return this.f30455e.getMapUserSetting();
    }

    @Override // com.tencent.mapsdk.internal.az, com.tencent.mapsdk.internal.oy
    public int getEGLContextHash() {
        EGLContext eGLContextEglGetCurrentContext;
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        if (egl10 == null || (eGLContextEglGetCurrentContext = egl10.eglGetCurrentContext()) == null) {
            return 0;
        }
        return eGLContextEglGetCurrentContext.hashCode();
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void l(boolean z16) {
        this.f33689as.f31947i.i(z16);
    }

    @Override // com.tencent.mapsdk.internal.bo, com.tencent.tencentmap.mapsdk.maps.BaseMapView.MapViewProxy
    public void onCreated() {
        super.onCreated();
        this.f33692av = getMapRenderView();
        this.f33697g = new qk(this);
        this.f33693aw = true;
        ((VectorMap) this.e_).a((pb) this);
    }

    @Override // com.tencent.mapsdk.internal.bo, com.tencent.tencentmap.mapsdk.maps.BaseMapView.MapViewProxy
    public void onDestroy() {
        super.onDestroy();
        this.f33680aj.clear();
        this.f33681ak = null;
        this.f33694ax = null;
        this.f33695ay = null;
        this.aA = null;
        this.aB = null;
        this.aC = null;
        this.aD = null;
        this.aE = null;
        ((VectorMap) this.e_).a((pb) null);
    }

    @Override // com.tencent.mapsdk.internal.bo, com.tencent.tencentmap.mapsdk.maps.BaseMapView.MapViewProxy
    public void onPause() {
        rw rwVar;
        super.onPause();
        nf nfVar = this.f33698h;
        if (nfVar != null) {
            nfVar.c();
        }
        ne neVar = this.f33689as;
        if (neVar.f31947i != null) {
            neVar.f31963y = false;
            neVar.E = false;
            neVar.h(false);
            sa saVar = neVar.D;
            if (saVar != null) {
                saVar.f32741g = true;
            }
            aa aaVar = neVar.f31949k.f30256o;
            if (aaVar != null) {
                aaVar.a();
            }
            neVar.f31947i.m();
            if (!neVar.f31958t || (rwVar = neVar.f31950l) == null) {
                return;
            }
            rwVar.f32719b.a();
        }
    }

    @Override // com.tencent.mapsdk.internal.bo, com.tencent.tencentmap.mapsdk.maps.BaseMapView.MapViewProxy
    public void onResume() {
        rw rwVar;
        bu buVar;
        super.onResume();
        nf nfVar = this.f33698h;
        if (nfVar != null) {
            LogUtil.a(nfVar.a()).c(la.a.f31704g, "tms-texture thread resume");
            nfVar.f31998a = false;
            synchronized (nfVar) {
                nfVar.notifyAll();
            }
        }
        ne neVar = this.f33689as;
        if (neVar.f31947i != null) {
            neVar.f31963y = true;
            neVar.E = true;
            tk tkVar = neVar.f31947i;
            if (tkVar != null && tkVar.f33082e != 0) {
                tkVar.b(tkVar.new AnonymousClass38());
            }
            neVar.h(neVar.E);
            if (neVar.f31964z) {
                aa aaVar = neVar.f31949k.f30256o;
                aa.a aVar = aaVar.f30194d;
                if (aVar != null) {
                    aVar.destroy();
                }
                aa.a aVar2 = new aa.a(aaVar);
                aaVar.f30194d = aVar2;
                aVar2.start();
                neVar.f31964z = false;
            } else {
                aa aaVar2 = neVar.f31949k.f30256o;
                if (aaVar2 != null) {
                    aaVar2.b();
                }
            }
            az azVar = neVar.f31953o;
            if (azVar != null && azVar.getMapRenderView() != null && (buVar = neVar.f31953o.getMapRenderView().get()) != null) {
                buVar.d();
            }
            if (neVar.f31957s) {
                neVar.f31947i.l();
            }
            if (neVar.f31958t && (rwVar = neVar.f31950l) != null) {
                rwVar.a();
            }
            sa saVar = neVar.D;
            if (saVar != null) {
                saVar.f32741g = false;
                saVar.f32743i.sendEmptyMessage(130818);
            }
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        qk qkVar = this.f33697g;
        if (qkVar != null) {
            return qkVar.onTouch(null, motionEvent);
        }
        return false;
    }

    @Override // com.tencent.mapsdk.internal.pb
    public final void p_() {
        if (this.f33693aw) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            hg hgVar = ((ne) this.d_).f30440e;
            if (hgVar != null) {
                hgVar.a().a(true, jCurrentTimeMillis);
            }
            this.f33693aw = false;
        }
    }

    @Override // com.tencent.mapsdk.internal.az
    public final nd c() {
        return this.f33689as.f31952n;
    }

    @Override // com.tencent.mapsdk.internal.bo
    /* renamed from: a */
    public VectorMap createMap(ne neVar) {
        return new VectorMap(neVar);
    }

    @Override // com.tencent.mapsdk.internal.bo
    /* renamed from: b */
    public final /* synthetic */ bu createMapView(bn bnVar, ViewGroup viewGroup) {
        bu ucVar;
        ne neVar = (ne) bnVar;
        int i16 = AnonymousClass3.f33709a[ab().ordinal()];
        if (i16 == 1) {
            ucVar = new uc(neVar);
        } else if (i16 != 2) {
            ucVar = new ud(neVar);
        } else {
            ucVar = new ub(neVar);
        }
        if (viewGroup != null) {
            viewGroup.addView(ucVar.getView());
        }
        return ucVar;
    }

    private bu a(ne neVar, ViewGroup viewGroup) {
        bu ucVar;
        int i16 = AnonymousClass3.f33709a[ab().ordinal()];
        if (i16 == 1) {
            ucVar = new uc(neVar);
        } else if (i16 != 2) {
            ucVar = new ud(neVar);
        } else {
            ucVar = new ub(neVar);
        }
        if (viewGroup != null) {
            viewGroup.addView(ucVar.getView());
        }
        return ucVar;
    }

    public static float c(float f16) {
        int i16 = (int) f16;
        return (1 << (i16 - 3)) * 3.0517578E-5f * ((float) Math.pow(2.0d, f16 - i16));
    }

    private ne b(Context context, TencentMapOptions tencentMapOptions) {
        ne neVar = new ne(context, tencentMapOptions, this);
        this.f33689as = neVar;
        return neVar;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void a(fb fbVar) {
        this.f33697g.a(fbVar);
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void a(oq oqVar) {
        this.f33689as.a(oqVar);
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void b(fb fbVar) {
        qk qkVar = this.f33697g;
        synchronized (qkVar.f32431a) {
            qkVar.f32431a.b(fbVar);
        }
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void a(ol olVar, lu luVar) {
        if (this.f33689as.a(this.f30454d.getApplicationContext(), olVar, luVar, new a(this.f33689as))) {
            ad adVar = this.f33689as.f31949k;
            GeoPoint geoPoint = new GeoPoint(ad.f30251n, ad.f30250m);
            v vVar = adVar.A;
            Rect rectJ = adVar.f30267z.j();
            int latitudeE6 = geoPoint.getLatitudeE6();
            int longitudeE6 = geoPoint.getLongitudeE6();
            vVar.f33837n = rectJ;
            vVar.f33826c = GeometryConstants.BOUNDARY_WORLD;
            vVar.c(13);
            vVar.a(0);
            vVar.a(latitudeE6, longitudeE6, false);
            adVar.f30267z.i().b(adVar.G);
        }
    }

    @Override // com.tencent.mapsdk.internal.az
    public final ne b() {
        return this.f33689as;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void a(float f16, float f17, float f18) {
        ne neVar = this.f33689as;
        if (neVar != null) {
            float f19 = neVar.f31949k.A.f33825b.f33859l;
            float fC = c(f18);
            boolean z16 = ((double) Math.abs(f19 - fC)) > 1.0E-4d;
            this.f33691au = 0;
            ko.a(new AnonymousClass1((f17 - this.f33690at) / 10.0f, f16, f17, f18, z16, fC));
        }
    }

    public void a(GL10 gl10, EGLConfig eGLConfig) {
        mp mpVar;
        ne neVar = this.f33689as;
        if (neVar.f31947i == null || (mpVar = neVar.f31948j) == null) {
            return;
        }
        mpVar.a();
    }

    public void a(GL10 gl10, int i16, int i17) {
        ne neVar = this.f33689as;
        if (neVar.f31947i != null) {
            neVar.f31963y = true;
            neVar.f31956r.set(0, 0, i16, i17);
            neVar.a(0, 0, i16, i17, false);
            neVar.f31949k.n();
        }
    }

    public boolean a(GL10 gl10) {
        return this.f33689as.a(gl10);
    }

    private void a(float f16, float f17, boolean z16) {
        this.f33689as.f31949k.b(f16, f17, z16);
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void a(TencentMap.OnPolylineClickListener onPolylineClickListener) {
        this.f33694ax = onPolylineClickListener;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void a(TencentMap.OnPolygonClickListener onPolygonClickListener) {
        this.f33695ay = onPolygonClickListener;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void a(TencentMap.InfoWindowAdapter infoWindowAdapter) {
        this.f33696az = new WeakReference<>(infoWindowAdapter);
    }

    private void a(TencentMap.OnVectorOverlayClickListener onVectorOverlayClickListener) {
        this.f33689as.O = onVectorOverlayClickListener;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void a(TencentMap.OnMarkerCollisionStatusListener onMarkerCollisionStatusListener) {
        this.aA = onMarkerCollisionStatusListener;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void a(TencentMap.OnMarkerDragListener onMarkerDragListener) {
        this.aB = onMarkerDragListener;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void a(TencentMap.OnMarkerClickListener onMarkerClickListener) {
        this.aC = onMarkerClickListener;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void a(TencentMap.OnInfoWindowClickListener onInfoWindowClickListener) {
        this.aD = onInfoWindowClickListener;
    }

    public final void a(TencentMap.OnMapFrameFinishCallback onMapFrameFinishCallback) {
        this.aE = onMapFrameFinishCallback;
    }

    @Override // com.tencent.mapsdk.internal.bo
    public final /* synthetic */ bn a(Context context, TencentMapOptions tencentMapOptions) {
        ne neVar = new ne(context, tencentMapOptions, this);
        this.f33689as = neVar;
        return neVar;
    }

    public static /* synthetic */ void a(tz tzVar, float f16, float f17) {
        tzVar.f33689as.f31949k.b(f16, f17, true);
    }
}
