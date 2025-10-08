package com.tencent.mapsdk.internal;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;
import com.tencent.map.lib.models.GeoPoint;
import com.tencent.map.tools.Callback;
import com.tencent.map.tools.ReturnCallback;
import com.tencent.map.tools.Util;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.engine.jni.models.TappedElement;
import com.tencent.mapsdk.internal.bh;
import com.tencent.mapsdk.internal.bn;
import com.tencent.mapsdk.internal.ko;
import com.tencent.mapsdk.internal.la;
import com.tencent.mapsdk.internal.qa;
import com.tencent.mapsdk.internal.so.AnonymousClass2;
import com.tencent.mapsdk.vector.VectorMap;
import com.tencent.tencentmap.mapsdk.maps.TencentMap;
import com.tencent.tencentmap.mapsdk.maps.TencentMapInitializer;
import com.tencent.tencentmap.mapsdk.maps.TencentMapOptions;
import com.tencent.tencentmap.mapsdk.maps.interfaces.Visible;
import com.tencent.tencentmap.mapsdk.maps.model.AnimationListener;
import com.tencent.tencentmap.mapsdk.maps.model.CameraPosition;
import com.tencent.tencentmap.mapsdk.maps.model.IndoorBuilding;
import com.tencent.tencentmap.mapsdk.maps.model.IndoorLevel;
import com.tencent.tencentmap.mapsdk.maps.model.IndoorMapPoi;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;
import com.tencent.tencentmap.mapsdk.maps.model.MapPoi;
import com.tencent.tencentmap.mapsdk.maps.model.MapViewType;
import com.tencent.tencentmap.mapsdk.maps.model.OverSeaSource;
import com.tencent.tencentmap.mapsdk.maps.model.OverSeaTileProvider;
import com.tencent.tencentmap.mapsdk.maps.model.Polygon;
import com.tencent.tencentmap.mapsdk.maps.model.TencentMapGestureListener;
import com.tencent.tencentmap.mapsdk.maps.model.TencentMapGestureListenerList;
import com.tencent.tencentmap.mapsdk.maps.model.TrafficEvent;
import com.tencent.wcdb.core.Database;
import java.lang.ref.WeakReference;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes11.dex */
public class tr extends tz implements TencentMap.OnCameraChangeListener {
    private static final String aW = "copy_config";
    private static final String aX = "async";
    private static final String aY = "half_sync";
    public TencentMap.OnScaleViewChangedListener A;
    public TencentMap.OnCameraChangeListener B;
    public TencentMap.OnCameraChangeListener C;
    public Handler D;
    public long E;
    public Bitmap.Config F;
    public int G;
    public int H;
    public int I;

    /* renamed from: J */
    public int f33595J;
    public float K;
    public float L;
    public float M;
    public float N;
    public boolean O;
    public boolean P;
    protected boolean Q;
    protected boolean R;
    protected boolean S;
    protected boolean T;
    protected boolean U;
    public int V;
    public int W;
    public boolean X;
    public boolean Y;
    public int Z;
    private List<fn> aF;
    private final ba aG;
    private qm aH;
    private final fm aI;
    private final fq aJ;
    private GeoPoint aK;
    private boolean aL;
    private volatile boolean aM;
    private boolean aN;
    private int aO;
    private int aP;
    private float aQ;
    private gb aR;
    private int aS;
    private qj aT;
    private int aU;
    private boolean aV;
    private boolean aZ;

    /* renamed from: aa */
    public int f33596aa;

    /* renamed from: ab */
    final fb f33597ab;

    /* renamed from: ac */
    public boolean f33598ac;

    /* renamed from: ad */
    public an f33599ad;

    /* renamed from: ae */
    public boolean f33600ae;

    /* renamed from: af */
    public pt f33601af;

    /* renamed from: ag */
    public TencentMap.OnTrafficEventClickListener f33602ag;

    /* renamed from: ah */
    public List<MapPoi> f33603ah;

    /* renamed from: ai */
    public List<bc> f33604ai;

    /* renamed from: ba */
    private boolean f33605ba;

    /* renamed from: bb */
    private final Map<qa.b, Boolean> f33606bb;

    /* renamed from: bc */
    private List<an> f33607bc;

    /* renamed from: g */
    public final byte[] f33608g;

    /* renamed from: h */
    public String f33609h;

    /* renamed from: i */
    public boolean f33610i;

    /* renamed from: j */
    public sp f33611j;

    /* renamed from: k */
    public rn f33612k;

    /* renamed from: l */
    public sj f33613l;

    /* renamed from: m */
    public qs f33614m;

    /* renamed from: n */
    public ac f33615n;

    /* renamed from: o */
    public AnimationListener f33616o;

    /* renamed from: p */
    public final List<fh> f33617p;

    /* renamed from: q */
    public TencentMap.OnMapClickListener f33618q;

    /* renamed from: r */
    public bb f33619r;

    /* renamed from: s */
    public List<TencentMap.OnCameraChangeListener> f33620s;

    /* renamed from: t */
    public TencentMap.OnMapLongClickListener f33621t;

    /* renamed from: u */
    public TencentMap.OnDismissCallback f33622u;

    /* renamed from: v */
    protected TencentMap.OnIndoorStateChangeListener f33623v;

    /* renamed from: w */
    public TencentMap.OnMapPoiClickListener f33624w;

    /* renamed from: x */
    Handler f33625x;

    /* renamed from: y */
    CameraPosition f33626y;

    /* renamed from: z */
    public TencentMap.OnCompassClickedListener f33627z;

    /* renamed from: com.tencent.mapsdk.internal.tr$1 */
    public class AnonymousClass1 implements Callback<ez> {

        /* renamed from: a */
        final /* synthetic */ ez[] f33628a;

        /* renamed from: b */
        final /* synthetic */ GL10 f33629b;

        public AnonymousClass1(ez[] ezVarArr, GL10 gl10) {
            this.f33628a = ezVarArr;
            this.f33629b = gl10;
        }

        private void a(ez ezVar) {
            if (ezVar instanceof au) {
                if (!TextUtils.equals(ezVar.getId(), tr.this.f33609h)) {
                    ezVar.a(this.f33629b);
                } else if (ezVar.isVisible() || tr.this.P) {
                    this.f33628a[0] = ezVar;
                } else {
                    ezVar.releaseData();
                }
            }
        }

        @Override // com.tencent.map.tools.Callback
        public final /* synthetic */ void callback(ez ezVar) {
            ez ezVar2 = ezVar;
            if (ezVar2 instanceof au) {
                if (!TextUtils.equals(ezVar2.getId(), tr.this.f33609h)) {
                    ezVar2.a(this.f33629b);
                } else if (ezVar2.isVisible() || tr.this.P) {
                    this.f33628a[0] = ezVar2;
                } else {
                    ezVar2.releaseData();
                }
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tr$2 */
    public class AnonymousClass2 implements ReturnCallback<Boolean, ez> {

        /* renamed from: a */
        final /* synthetic */ float f33631a;

        /* renamed from: b */
        final /* synthetic */ float f33632b;

        /* renamed from: c */
        final /* synthetic */ Object[] f33633c;

        public AnonymousClass2(float f16, float f17, Object[] objArr) {
            f = f16;
            f = f17;
            objArr = objArr;
        }

        private Boolean a(ez ezVar) {
            if (ezVar instanceof av) {
                av avVar = (av) ezVar;
                ew ewVarH = avVar.f30302b.h();
                if (!avVar.getId().equals(tr.this.f33609h) && ewVarH != null && ewVarH.c()) {
                    boolean zOnTap = ewVarH.onTap(f, f);
                    objArr[0] = Boolean.valueOf(zOnTap);
                    if (zOnTap) {
                        Object[] objArr = objArr;
                        objArr[1] = avVar;
                        objArr[2] = ewVarH;
                        return Boolean.TRUE;
                    }
                }
            }
            return Boolean.FALSE;
        }

        @Override // com.tencent.map.tools.ReturnCallback
        public final /* synthetic */ Boolean callback(ez ezVar) {
            ez ezVar2 = ezVar;
            if (ezVar2 instanceof av) {
                av avVar = (av) ezVar2;
                ew ewVarH = avVar.f30302b.h();
                if (!avVar.getId().equals(tr.this.f33609h) && ewVarH != null && ewVarH.c()) {
                    boolean zOnTap = ewVarH.onTap(f, f);
                    objArr[0] = Boolean.valueOf(zOnTap);
                    if (zOnTap) {
                        Object[] objArr = objArr;
                        objArr[1] = avVar;
                        objArr[2] = ewVarH;
                        return Boolean.TRUE;
                    }
                }
            }
            return Boolean.FALSE;
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tr$3 */
    public class AnonymousClass3 implements Callback<ez> {
        public AnonymousClass3() {
        }

        private static void a(ez ezVar) {
            if (ezVar instanceof av) {
                an anVar = ((av) ezVar).f30302b;
                if (anVar.h() != null) {
                    anVar.hideInfoWindow();
                }
            }
        }

        @Override // com.tencent.map.tools.Callback
        public final /* synthetic */ void callback(ez ezVar) {
            ez ezVar2 = ezVar;
            if (ezVar2 instanceof av) {
                an anVar = ((av) ezVar2).f30302b;
                if (anVar.h() != null) {
                    anVar.hideInfoWindow();
                }
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tr$4 */
    public class AnonymousClass4 implements ReturnCallback<Boolean, ez> {

        /* renamed from: a */
        final /* synthetic */ float f33636a;

        /* renamed from: b */
        final /* synthetic */ float f33637b;

        /* renamed from: c */
        final /* synthetic */ av[] f33638c;

        public AnonymousClass4(float f16, float f17, av[] avVarArr) {
            f = f16;
            f = f17;
            avVarArr = avVarArr;
        }

        private Boolean a(ez ezVar) {
            if (ezVar == null || !ezVar.isVisible()) {
                return Boolean.FALSE;
            }
            if ((ezVar instanceof av) && ezVar.onTap(f, f)) {
                avVarArr[0] = (av) ezVar;
                return Boolean.TRUE;
            }
            return Boolean.FALSE;
        }

        @Override // com.tencent.map.tools.ReturnCallback
        public final /* synthetic */ Boolean callback(ez ezVar) {
            ez ezVar2 = ezVar;
            if (ezVar2 == null || !ezVar2.isVisible()) {
                return Boolean.FALSE;
            }
            if ((ezVar2 instanceof av) && ezVar2.onTap(f, f)) {
                avVarArr[0] = (av) ezVar2;
                return Boolean.TRUE;
            }
            return Boolean.FALSE;
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tr$5 */
    public class AnonymousClass5 implements Runnable {

        /* renamed from: a */
        final /* synthetic */ TencentMap.OnMapFrameFinishCallback f33640a;

        public AnonymousClass5(TencentMap.OnMapFrameFinishCallback onMapFrameFinishCallback) {
            onMapFrameFinishCallback = onMapFrameFinishCallback;
        }

        @Override // java.lang.Runnable
        public final void run() {
            onMapFrameFinishCallback.onMapFrameStart();
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tr$6 */
    public class AnonymousClass6 implements Runnable {

        /* renamed from: a */
        final /* synthetic */ TencentMap.OnMapFrameFinishCallback f33642a;

        public AnonymousClass6(TencentMap.OnMapFrameFinishCallback onMapFrameFinishCallback) {
            onMapFrameFinishCallback = onMapFrameFinishCallback;
        }

        @Override // java.lang.Runnable
        public final void run() {
            onMapFrameFinishCallback.onMapFrameFinished();
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tr$7 */
    public class AnonymousClass7 implements Runnable {

        /* renamed from: a */
        final /* synthetic */ CameraPosition f33644a;

        public AnonymousClass7(CameraPosition cameraPosition) {
            cameraPosition = cameraPosition;
        }

        @Override // java.lang.Runnable
        public final void run() {
            List<TencentMap.OnCameraChangeListener> list = tr.this.f33620s;
            if (list != null) {
                for (TencentMap.OnCameraChangeListener onCameraChangeListener : list) {
                    if (onCameraChangeListener != null) {
                        onCameraChangeListener.onCameraChange(cameraPosition);
                    }
                }
            }
            if (tr.this.B != null) {
                tr.this.B.onCameraChange(cameraPosition);
            }
            if (tr.this.C != null) {
                tr.this.C.onCameraChange(cameraPosition);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tr$8 */
    public class AnonymousClass8 implements Runnable {

        /* renamed from: a */
        final /* synthetic */ CameraPosition f33646a;

        public AnonymousClass8(CameraPosition cameraPosition) {
            cameraPosition = cameraPosition;
        }

        @Override // java.lang.Runnable
        public final void run() {
            List<TencentMap.OnCameraChangeListener> list = tr.this.f33620s;
            if (list != null) {
                for (TencentMap.OnCameraChangeListener onCameraChangeListener : list) {
                    if (onCameraChangeListener != null) {
                        onCameraChangeListener.onCameraChangeFinished(cameraPosition);
                    }
                }
            }
            if (tr.this.B != null) {
                tr.this.B.onCameraChangeFinished(cameraPosition);
            }
            if (tr.this.C != null) {
                tr.this.C.onCameraChangeFinished(cameraPosition);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tr$9 */
    public class AnonymousClass9 implements Runnable {

        /* renamed from: a */
        final /* synthetic */ boolean f33648a;

        /* renamed from: b */
        final /* synthetic */ List f33649b;

        public AnonymousClass9(boolean z16, List list) {
            z = z16;
            list = list;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Iterator it = tr.this.f33604ai.iterator();
            while (it.hasNext()) {
                ((bc) it.next()).a(z, list);
            }
        }
    }

    public tr(Context context, TencentMapOptions tencentMapOptions, ViewGroup viewGroup) {
        super(context, tencentMapOptions, viewGroup);
        this.f33608g = new byte[0];
        this.f33609h = "";
        this.f33610i = false;
        this.f33611j = null;
        this.f33612k = null;
        this.f33615n = null;
        this.f33616o = null;
        this.f33617p = new CopyOnWriteArrayList();
        this.aF = null;
        this.f33618q = null;
        this.f33619r = null;
        this.f33620s = new CopyOnWriteArrayList();
        this.f33621t = null;
        this.f33622u = null;
        this.f33624w = null;
        this.aH = new tl(this);
        this.f33627z = null;
        this.A = null;
        this.B = null;
        this.C = null;
        this.F = Bitmap.Config.RGB_565;
        this.G = Integer.MIN_VALUE;
        this.H = Integer.MIN_VALUE;
        this.I = Integer.MIN_VALUE;
        this.f33595J = Integer.MIN_VALUE;
        this.K = 0.5f;
        this.L = 0.5f;
        this.M = 0.5f;
        this.N = 0.5f;
        this.aK = null;
        this.aL = false;
        this.O = true;
        this.aM = false;
        this.aN = false;
        this.aO = 0;
        this.aP = 0;
        this.P = false;
        this.Q = true;
        this.R = true;
        this.S = true;
        this.T = true;
        this.U = true;
        this.V = 19;
        this.W = 3;
        this.aQ = 0.0f;
        this.X = true;
        this.Y = true;
        this.Z = 0;
        this.f33596aa = 0;
        this.aS = 0;
        this.f33598ac = false;
        this.f33599ad = null;
        this.f33600ae = false;
        this.aU = 0;
        this.aV = false;
        this.aZ = false;
        this.f33605ba = false;
        this.f33606bb = new ConcurrentHashMap();
        this.f33607bc = new ArrayList();
        this.f33603ah = new ArrayList();
        this.f33604ai = new ArrayList();
        this.aI = new tw(this);
        this.f33597ab = new tp(this);
        this.aH = new tl(this);
        this.aJ = new tn(this);
        this.aG = new tm(this);
        int[] iArrD = hs.d(I());
        this.Z = iArrD[0];
        this.f33596aa = iArrD[1];
    }

    private sp an() {
        return this.f33611j;
    }

    private boolean ao() {
        return this.f33611j.f32935b.f32919e;
    }

    private sj ap() {
        return this.f33613l;
    }

    private void aq() throws Throwable {
        LogUtil.a(this.f30456f).b(la.a.f31702e, "asyncCopyConfig: " + this.aZ + ", halfSyncCopyConfig: " + this.f33605ba);
        if (this.aZ) {
            qe.a(I(), ad().f30449c);
            return;
        }
        if (this.f33605ba) {
            Context contextI = I();
            String str = ad().f30449c;
            if (contextI != null) {
                String strA = mz.a(contextI, (TencentMapOptions) null).a(str);
                mv mvVarA = mx.a(contextI, str);
                mw.c(mvVarA, strA);
                mw.d(mvVarA, strA);
                mw.a(contextI, mvVarA, strA, ep.f30797d);
                mw.a(contextI, mvVarA, strA, ep.f30795b);
                mw.a(contextI, mvVarA, strA, ep.f30796c);
                mw.a(contextI, mvVarA, strA, ep.f30798e);
                mw.a(contextI, mvVarA, strA, ep.f30799f);
                mw.a(contextI, mvVarA, strA, ep.f30800g);
                mw.a(contextI, mvVarA, strA, ep.f30801h);
            }
            VectorMap vectorMap = (VectorMap) this.e_;
            if (vectorMap != null) {
                vectorMap.u();
            }
        }
    }

    private boolean ar() {
        return !this.f33683am && at();
    }

    private boolean as() {
        return !this.f33685ao && K();
    }

    private boolean at() {
        VectorMap vectorMap = (VectorMap) this.e_;
        sp spVar = this.f33611j;
        return vectorMap != null && vectorMap.f33927n && spVar != null && spVar.f32937d && K();
    }

    private gc[] au() {
        GeoPoint[] geoPointArrI = this.f33689as.f31947i.i();
        gc[] gcVarArr = new gc[4];
        for (int i16 = 0; i16 < 4; i16++) {
            gcVarArr[i16] = y.b(geoPointArrI[i16]);
        }
        return gcVarArr;
    }

    private List<MapPoi> av() {
        this.f33603ah.clear();
        ne neVar = ((VectorMap) this.e_).f33928o;
        ArrayList<MapPoi> arrayListQ = neVar == null ? null : neVar.Q();
        this.f33603ah = arrayListQ;
        return arrayListQ;
    }

    private gc[] aw() {
        return new gc[]{y.b(((VectorMap) this.e_).getProjection().a(new fu(0.0d, 0.0d))), y.b(((VectorMap) this.e_).getProjection().a(new fu(aj(), ak())))};
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void ax() {
        bu buVar;
        WeakReference<bu> weakReference = this.f33692av;
        if (weakReference == null || (buVar = weakReference.get()) == 0) {
            return;
        }
        if (al()) {
            if (buVar instanceof View) {
                if (this.f33601af == null) {
                    this.f33601af = new pt((View) buVar, this);
                }
                this.f33601af.onTalkBackActivate(buVar.getView());
                return;
            }
            return;
        }
        pt ptVar = this.f33601af;
        if (ptVar != null) {
            ptVar.onTalkBackDeActivate(buVar.getView());
            this.f33601af = null;
        }
    }

    private boolean ay() {
        Handler handler = this.f33625x;
        if (handler == null || !handler.getLooper().getThread().isAlive()) {
            return false;
        }
        CameraPosition cameraPositionA = a();
        CameraPosition cameraPosition = this.f33626y;
        if (cameraPosition != null && cameraPosition.equals(cameraPositionA)) {
            return true;
        }
        this.f33625x.sendEmptyMessage(0);
        this.f33626y = cameraPositionA;
        return true;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void A() {
        if (this.f33612k == null) {
            this.f33612k = new rn(this);
        }
        this.f33612k.c();
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void B() {
        rn rnVar = this.f33612k;
        if (rnVar == null) {
            return;
        }
        rnVar.d();
    }

    @Override // com.tencent.mapsdk.internal.az
    public final boolean C() {
        rn rnVar = this.f33612k;
        if (rnVar == null) {
            return false;
        }
        return rnVar.e();
    }

    @Override // com.tencent.mapsdk.internal.az
    public final boolean D() {
        return this.f33600ae;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final qj N() {
        return this.aT;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final TencentMap.OnMapClickListener W() {
        return this.f33618q;
    }

    @Override // com.tencent.mapsdk.internal.bo
    public final void Y() {
        super.Y();
        TencentMapOptions tencentMapOptions = this.f30455e;
        if (tencentMapOptions != null) {
            this.aL = tencentMapOptions.isHandDrawMapEnable();
            this.f33598ac = this.f30455e.isMultipleInfoWindowEnable();
        }
        if ("qq".equals(tf.f33002c) && TextUtils.isEmpty(TencentMapInitializer.getExtra(aW))) {
            TencentMapInitializer.addExtra(aW, aX);
            LogUtil.a(this.f30456f).b(la.a.f31702e, "qq channel async default.");
        }
        String extra = TencentMapInitializer.getExtra(aW);
        if (aX.equals(extra)) {
            this.aZ = true;
        } else if (aY.equals(extra)) {
            this.f33605ba = true;
        }
        LogUtil.a(this.f30456f).c(la.a.f31702e, "valueOfCopyConfig: ".concat(String.valueOf(extra)));
    }

    @Override // com.tencent.mapsdk.internal.tz, com.tencent.mapsdk.internal.bo
    public final void Z() {
        super.Z();
        sp spVar = new sp(this);
        this.f33611j = spVar;
        Context context = this.f30454d;
        OverSeaSource overSeaSource = OverSeaSource.DEFAULT;
        so soVar = new so();
        spVar.f32935b = soVar;
        if (context != null) {
            soVar.f32923i = overSeaSource;
            ko.a((ko.g) soVar.new AnonymousClass2(context, overSeaSource)).a((ko.b.a) Boolean.FALSE, (ko.a<ko.b.a>) null);
        }
        this.V = ((VectorMap) this.e_).q();
        this.W = ((VectorMap) this.e_).p();
        Iterator<qa.b> it = this.f33606bb.keySet().iterator();
        while (it.hasNext()) {
            ((VectorMap) this.e_).a(it.next());
        }
        this.f33606bb.clear();
    }

    @Override // com.tencent.mapsdk.internal.bo
    public final void aa() {
        super.aa();
        if (this.aL) {
            A();
        }
    }

    public final bn.b ad() {
        return ((ne) this.d_).F();
    }

    @Override // com.tencent.mapsdk.internal.tz, com.tencent.mapsdk.internal.ua.m
    public final void ae() {
        super.ae();
        lb.c(la.f31697ab, this.f30456f);
    }

    public final gb af() {
        gc[] gcVarArrAh = ah();
        gc gcVarB = y.b(((VectorMap) this.e_).r());
        float fS = ((VectorMap) this.e_).s();
        gb gbVar = this.aR;
        if (gbVar == null) {
            this.aR = new gb(gcVarB, gcVarArrAh, fS);
        } else {
            gbVar.a(gcVarB, gcVarArrAh, fS);
        }
        return this.aR;
    }

    public final void ag() {
        C c16 = this.d_;
        if (c16 != 0) {
            sm.a();
            c16.f30442g = !a(sm.c(sm.f32894a));
            sp spVar = this.f33611j;
            if (spVar != null) {
                spVar.b();
            }
            boolean zO = c16.o();
            if (this.f33613l != null) {
                gb gbVarAf = af();
                if (c16.f30442g && !c16.f30443h) {
                    sm.a();
                    gbVarAf = new gb(y.b(new GeoPoint(new LatLng(39.908823d, 116.39747d))), sm.c(sm.f32894a), 18.0f);
                }
                this.f33613l.a(gbVarAf, zO);
                this.f33613l.a(zO);
            }
        }
    }

    public final gc[] ah() {
        GeoPoint[] geoPointArrI = this.f33689as.f31947i.i();
        gc[] gcVarArr = new gc[4];
        for (int i16 = 0; i16 < 4; i16++) {
            gcVarArr[i16] = y.b(geoPointArrI[i16]);
        }
        return gcVarArr;
    }

    public final List<an> ai() {
        this.f33607bc.clear();
        Rect rectQ = this.f33689as.f31949k.q();
        for (ez ezVar : this.f33689as.M.a(bh.a.DESC)) {
            if (ezVar instanceof av) {
                an anVar = ((av) ezVar).f30302b;
                if (a(anVar.getPosition(), rectQ)) {
                    this.f33607bc.add(anVar);
                }
            }
        }
        return this.f33607bc;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final String f() {
        return this.f33609h;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void g(boolean z16) {
        this.f33682al = z16;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void h(boolean z16) {
        if (this.O != z16) {
            ga gaVar = new ga();
            gaVar.f30991f = 2;
            Iterator<fh> it = this.f33617p.iterator();
            while (it.hasNext()) {
                it.next().a(gaVar);
            }
        }
        this.O = z16;
        ad adVar = ((VectorMap) this.e_).f33928o.f31949k;
        adVar.G = z16;
        adVar.f30267z.i().b(adVar.G);
        ((VectorMap) this.e_).o();
    }

    @Override // com.tencent.mapsdk.internal.az
    public final boolean i() {
        return this.S;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final boolean j() {
        return this.T;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final boolean k() {
        return this.U;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void l() {
        Handler handler = this.f33625x;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        Handler handler2 = this.D;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
        }
        List<fn> list = this.aF;
        if (list != null) {
            list.clear();
            this.aF = null;
        }
        m();
        this.f33618q = null;
        this.aD = null;
        this.aC = null;
        this.f33621t = null;
        this.f33627z = null;
        this.f33616o = null;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void m() {
        synchronized (this.f33608g) {
            this.f33689as.M.a();
        }
    }

    public final boolean n(boolean z16) {
        Handler handler = this.f33625x;
        if (handler == null || !handler.getLooper().getThread().isAlive()) {
            return false;
        }
        LogUtil.b(kx.f31644g, "send onStable Event");
        this.f33625x.sendEmptyMessage(z16 ? 2 : 1);
        return true;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void o() {
        if (this.f33617p.isEmpty()) {
            return;
        }
        ga gaVar = new ga();
        gaVar.f30991f = 0;
        gaVar.f30992g = this.X;
        gaVar.f30993h = this.Y;
        Iterator<fh> it = this.f33617p.iterator();
        while (it.hasNext()) {
            it.next().a(gaVar);
        }
    }

    @Override // com.tencent.mapsdk.internal.fa
    public final void o_() {
        ad adVar = ((VectorMap) this.e_).f33928o.f31949k;
        adVar.o();
        adVar.j();
        TencentMap.OnCompassClickedListener onCompassClickedListener = this.f33627z;
        if (onCompassClickedListener != null) {
            onCompassClickedListener.onCompassClicked();
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap.OnCameraChangeListener
    public void onCameraChange(CameraPosition cameraPosition) {
        this.f33686ap = false;
        this.f33687aq = true;
        ko.a(new Runnable() { // from class: com.tencent.mapsdk.internal.tr.7

            /* renamed from: a */
            final /* synthetic */ CameraPosition f33644a;

            public AnonymousClass7(CameraPosition cameraPosition2) {
                cameraPosition = cameraPosition2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                List<TencentMap.OnCameraChangeListener> list = tr.this.f33620s;
                if (list != null) {
                    for (TencentMap.OnCameraChangeListener onCameraChangeListener : list) {
                        if (onCameraChangeListener != null) {
                            onCameraChangeListener.onCameraChange(cameraPosition);
                        }
                    }
                }
                if (tr.this.B != null) {
                    tr.this.B.onCameraChange(cameraPosition);
                }
                if (tr.this.C != null) {
                    tr.this.C.onCameraChange(cameraPosition);
                }
            }
        });
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap.OnCameraChangeListener
    public void onCameraChangeFinished(CameraPosition cameraPosition) {
        if (this.f33688ar == 0 && this.f33686ap) {
            this.f33687aq = false;
            ko.a(new Runnable() { // from class: com.tencent.mapsdk.internal.tr.8

                /* renamed from: a */
                final /* synthetic */ CameraPosition f33646a;

                public AnonymousClass8(CameraPosition cameraPosition2) {
                    cameraPosition = cameraPosition2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    List<TencentMap.OnCameraChangeListener> list = tr.this.f33620s;
                    if (list != null) {
                        for (TencentMap.OnCameraChangeListener onCameraChangeListener : list) {
                            if (onCameraChangeListener != null) {
                                onCameraChangeListener.onCameraChangeFinished(cameraPosition);
                            }
                        }
                    }
                    if (tr.this.B != null) {
                        tr.this.B.onCameraChangeFinished(cameraPosition);
                    }
                    if (tr.this.C != null) {
                        tr.this.C.onCameraChangeFinished(cameraPosition);
                    }
                }
            });
        }
    }

    @Override // com.tencent.mapsdk.internal.tz, com.tencent.mapsdk.internal.bo, com.tencent.tencentmap.mapsdk.maps.BaseMapView.MapViewProxy
    public void onCreated() {
        super.onCreated();
        this.f33625x = new tj(this, ko.a("gesture"));
        this.aT = new qj((bd) this.d_);
        ((VectorMap) this.e_).a(this.aH);
        a(this.f33597ab);
        ((VectorMap) this.e_).a(this.aG);
        ((VectorMap) this.e_).a(this.aJ);
        ((VectorMap) this.e_).a(this.aH);
        ((VectorMap) this.e_).a(this.aI);
        ((VectorMap) this.e_).a((fa) this);
        this.f33615n = new ac(this, ad().f30449c);
    }

    @Override // com.tencent.mapsdk.internal.tz, com.tencent.mapsdk.internal.bo, com.tencent.tencentmap.mapsdk.maps.BaseMapView.MapViewProxy
    public void onDestroy() {
        v vVar;
        ((VectorMap) this.e_).a((fa) null);
        ne neVar = this.f33689as;
        if (neVar != null && (vVar = neVar.f31961w) != null) {
            vVar.f33843t.clear();
        }
        List<TencentMap.OnCameraChangeListener> list = this.f33620s;
        if (list != null) {
            list.clear();
        }
        pt ptVar = this.f33601af;
        if (ptVar != null) {
            ((VectorMap) ptVar.f32217c.e_).b(ptVar);
            ptVar.accessibleTouchItems.clear();
            ptVar.f32215a.clear();
            ptVar.f32216b.clear();
        }
        this.f33624w = null;
        this.f33623v = null;
        this.f33602ag = null;
        this.A = null;
        this.B = null;
        this.C = null;
        this.f33622u = null;
        this.f33606bb.clear();
        super.onDestroy();
        this.aN = true;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap.OnIndoorStateChangeListener
    public boolean onIndoorBuildingDeactivated() {
        return ((ne) this.d_).M.a((IndoorBuilding) null);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap.OnIndoorStateChangeListener
    public boolean onIndoorBuildingFocused() {
        return false;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap.OnIndoorStateChangeListener
    public boolean onIndoorLevelActivated(IndoorBuilding indoorBuilding) {
        return ((ne) this.d_).M.a(indoorBuilding);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mapsdk.internal.tz, com.tencent.mapsdk.internal.bo, com.tencent.tencentmap.mapsdk.maps.BaseMapView.MapViewProxy
    public void onResume() {
        IndoorBuilding indoorBuilding;
        bu buVar;
        super.onResume();
        this.f33688ar = 0;
        this.f33687aq = false;
        WeakReference<bu> weakReference = this.f33692av;
        if (weakReference != null && (buVar = weakReference.get()) != 0) {
            if (!al()) {
                pt ptVar = this.f33601af;
                if (ptVar != null) {
                    ptVar.onTalkBackDeActivate(buVar.getView());
                    this.f33601af = null;
                }
            } else if (buVar instanceof View) {
                if (this.f33601af == null) {
                    this.f33601af = new pt((View) buVar, this);
                }
                this.f33601af.onTalkBackActivate(buVar.getView());
            }
        }
        ac acVar = this.f33615n;
        if (acVar == null || (indoorBuilding = acVar.f30217g) == null) {
            return;
        }
        String buidlingId = indoorBuilding.getBuidlingId();
        int activeLevelIndex = acVar.f30217g.getActiveLevelIndex();
        List<IndoorLevel> levels = acVar.f30217g.getLevels();
        if (levels == null || activeLevelIndex >= levels.size()) {
            return;
        }
        String name = levels.get(activeLevelIndex).getName();
        if (hr.a(buidlingId) || hr.a(name)) {
            return;
        }
        acVar.f30215e.a(buidlingId, name);
    }

    @Override // com.tencent.mapsdk.internal.tz, com.tencent.tencentmap.mapsdk.maps.BaseMapView.MapViewProxy
    public boolean onTouchEvent(MotionEvent motionEvent) {
        bb bbVar = this.f33619r;
        if (bbVar != null) {
            bbVar.a(motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.tencent.mapsdk.internal.az
    public final boolean p() {
        return this.X;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final boolean q() {
        return this.Y;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final qs r() {
        return this.f33614m;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final ac s() {
        return this.f33615n;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final GeoPoint t() {
        if (this.aK == null) {
            if (this.G == Integer.MIN_VALUE) {
                this.G = this.Z / 2;
            }
            if (this.H == Integer.MIN_VALUE) {
                this.H = this.f33596aa / 2;
            }
            this.aK = ((VectorMap) this.e_).getProjection().a(new fu(this.G, this.H));
        }
        return this.aK;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final int u() {
        return this.I;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final int v() {
        return this.f33595J;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final int w() {
        return this.G;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final int x() {
        return this.H;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final TencentMap.OnMapPoiClickListener y() {
        return this.f33624w;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final boolean z() {
        return this.aM;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void a(Handler handler, Bitmap.Config config, int i16) {
        this.D = handler;
        this.F = config;
        if (i16 >= 0) {
            this.E = SystemClock.elapsedRealtime() + i16;
        } else {
            this.E = Database.DictDefaultMatchValue;
        }
        J();
        H();
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void b(String str) {
        synchronized (this.f33608g) {
            this.f33609h = str;
        }
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void c(boolean z16) {
        this.Q = z16;
    }

    public final void e(int i16, int i17) {
        List<fn> list = this.aF;
        if (list != null) {
            int size = list.size();
            for (int i18 = 0; i18 < size; i18++) {
                fn fnVar = this.aF.get(i18);
                if (fnVar != null) {
                    fnVar.b(i16, i17);
                }
            }
        }
        C c16 = this.d_;
        if (c16 != 0) {
            Iterator<ez> it = ((ne) c16).M.f30384a.values().iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void f(boolean z16) {
        this.U = z16;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final boolean g() {
        return this.O;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void i(boolean z16) {
        if (!z16 || this.f33611j.f32935b.f32919e) {
            ((VectorMap) this.e_).a(this.aG);
        } else {
            ((VectorMap) this.e_).a((ba) null);
        }
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void j(boolean z16) {
        this.P = z16;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void k(boolean z16) {
        this.f33600ae = z16;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void c(int i16, int i17) {
        this.G = i16;
        this.H = i17;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void d(boolean z16) {
        this.S = z16;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final boolean f(float f16, float f17) {
        MapPoi mapPoi;
        sa saVar;
        TappedElement tappedElementA = ((VectorMap) this.e_).a(f16, f17);
        if (tappedElementA == null) {
            return false;
        }
        int i16 = tappedElementA.type;
        if (i16 != 1) {
            if (i16 == 4) {
                ne neVar = this.f33689as;
                if (neVar == null || (saVar = neVar.D) == null) {
                    return false;
                }
                TrafficEvent trafficEventA = saVar.a((int) tappedElementA.itemId);
                TencentMap.OnTrafficEventClickListener onTrafficEventClickListener = this.f33602ag;
                if (onTrafficEventClickListener == null || trafficEventA == null) {
                    return false;
                }
                onTrafficEventClickListener.onTrafficEventClicked(trafficEventA);
                return true;
            }
            if (i16 != 8) {
                return false;
            }
        } else if (this.f33624w != null) {
            if (tappedElementA.itemType == 1) {
                IndoorMapPoi indoorMapPoi = new IndoorMapPoi();
                indoorMapPoi.buildingName = tappedElementA.buildingName;
                indoorMapPoi.buildingId = tappedElementA.buildingId;
                indoorMapPoi.floorName = tappedElementA.floorName;
                mapPoi = indoorMapPoi;
            } else {
                mapPoi = new MapPoi();
            }
            mapPoi.name = tappedElementA.name;
            mapPoi.position = new GeoPoint((int) (Math.toDegrees((Math.atan(Math.exp(3.141592653589793d - (tappedElementA.pixelY / 4.272282972352698E7d))) - 0.7853981633974483d) * 2.0d) * 1000000.0d), (int) (Math.toDegrees((tappedElementA.pixelX / 4.272282972352698E7d) - 3.141592653589793d) * 1000000.0d)).toLatLng();
            mapPoi.poiId = tappedElementA.poiId;
            this.f33624w.onClicked(mapPoi);
        }
        return true;
    }

    @Override // com.tencent.mapsdk.internal.az
    /* renamed from: g */
    public final av d(float f16, float f17) {
        av[] avVarArr = {null};
        synchronized (this.f33608g) {
            Util.where(((ne) this.d_).M.f30384a.values(), new ReturnCallback<Boolean, ez>() { // from class: com.tencent.mapsdk.internal.tr.4

                /* renamed from: a */
                final /* synthetic */ float f33636a;

                /* renamed from: b */
                final /* synthetic */ float f33637b;

                /* renamed from: c */
                final /* synthetic */ av[] f33638c;

                public AnonymousClass4(float f162, float f172, av[] avVarArr2) {
                    f = f162;
                    f = f172;
                    avVarArr = avVarArr2;
                }

                private Boolean a(ez ezVar) {
                    if (ezVar == null || !ezVar.isVisible()) {
                        return Boolean.FALSE;
                    }
                    if ((ezVar instanceof av) && ezVar.onTap(f, f)) {
                        avVarArr[0] = (av) ezVar;
                        return Boolean.TRUE;
                    }
                    return Boolean.FALSE;
                }

                @Override // com.tencent.map.tools.ReturnCallback
                public final /* synthetic */ Boolean callback(ez ezVar) {
                    ez ezVar2 = ezVar;
                    if (ezVar2 == null || !ezVar2.isVisible()) {
                        return Boolean.FALSE;
                    }
                    if ((ezVar2 instanceof av) && ezVar2.onTap(f, f)) {
                        avVarArr[0] = (av) ezVar2;
                        return Boolean.TRUE;
                    }
                    return Boolean.FALSE;
                }
            });
        }
        return avVarArr2[0];
    }

    @Override // com.tencent.mapsdk.internal.az
    public final boolean d(String str) {
        boolean z16;
        ao aoVarF_;
        if (str == null) {
            return false;
        }
        synchronized (this.f33608g) {
            bh bhVar = this.f33689as.M;
            ez ezVarRemove = bhVar.f30384a.remove(str);
            if (ezVarRemove != null) {
                if (ezVarRemove instanceof av) {
                    bhVar.f30385b.remove(ezVarRemove);
                } else if (ezVarRemove instanceof ar) {
                    bhVar.f30387d.remove(ezVarRemove);
                } else if (ezVarRemove instanceof ax) {
                    bhVar.f30388e.remove(ezVarRemove);
                } else if (ezVarRemove instanceof as) {
                    bhVar.f30390g.remove(ezVarRemove);
                } else if (ezVarRemove instanceof am) {
                    bhVar.f30386c.remove(ezVarRemove);
                } else if (ezVarRemove instanceof aw) {
                    bhVar.f30389f.remove(ezVarRemove);
                }
                if ((ezVarRemove instanceof au) && (aoVarF_ = ((au) ezVarRemove).f_()) != null) {
                    bhVar.f30391h.remove(aoVarF_);
                }
            }
            z16 = ezVarRemove != null;
            if (z16) {
                ((VectorMap) this.e_).o();
            }
        }
        return z16;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void n() {
        int iS = ((VectorMap) this.e_).s();
        this.X = true;
        this.Y = true;
        if (iS <= this.W) {
            this.Y = false;
        } else if (iS >= this.V) {
            this.X = false;
        }
        if (this.f33617p.isEmpty()) {
            return;
        }
        ga gaVar = new ga();
        gaVar.f30991f = 0;
        gaVar.f30992g = this.X;
        gaVar.f30993h = this.Y;
        Iterator<fh> it = this.f33617p.iterator();
        while (it.hasNext()) {
            it.next().a(gaVar);
        }
    }

    private void c(TencentMap.OnCameraChangeListener onCameraChangeListener) {
        this.C = onCameraChangeListener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:252:0x023a  */
    /* JADX WARN: Type inference failed for: r3v29, types: [com.tencent.tencentmap.mapsdk.maps.model.Marker] */
    @Override // com.tencent.mapsdk.internal.az
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean b(float r13, float r14) {
        /*
            Method dump skipped, instructions count: 617
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.tr.b(float, float):boolean");
    }

    @Override // com.tencent.mapsdk.internal.az
    public final boolean c(float f16, float f17) {
        tk tkVar;
        ne neVar = this.f33689as;
        fb fbVar = this.f33597ab;
        if (neVar.P == null) {
            nh<?> nhVar = neVar.f31951m.f30403e.get(nr.class);
            if ((nhVar != null ? nhVar.f() : false) && (tkVar = neVar.f31947i) != null) {
                tkVar.f33081d.scheduleClickOnNextRender(tkVar.f33082e, f16, f17);
                neVar.P = fbVar;
                return true;
            }
        }
        neVar.P = null;
        return false;
    }

    @Override // com.tencent.mapsdk.internal.bo
    public final void m(boolean z16) {
        super.m(z16);
        ag();
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void a(String str) {
        b(str);
    }

    @Override // com.tencent.mapsdk.internal.az
    public final boolean a(float f16, float f17) {
        av avVarD;
        if (this.f33619r != null && (avVarD = d(f16, f17)) != null) {
            this.f33619r.a(avVarD.getId());
            a(avVarD, true);
            return true;
        }
        if (this.f33621t == null || !this.f33682al) {
            return false;
        }
        this.f33621t.onMapLongClick(kr.a(((VectorMap) this.e_).getProjection().a(new fu(f16, f17))));
        return false;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final so e() {
        return this.f33611j.f32935b;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void e(boolean z16) {
        this.T = z16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:144:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x00f7 A[RETURN] */
    @Override // com.tencent.mapsdk.internal.az
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean e(float r12, float r13) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.tr.e(float, float):boolean");
    }

    @Override // com.tencent.mapsdk.internal.az
    public final po c(String str) {
        C c16 = this.d_;
        if (c16 == 0) {
            return null;
        }
        ez ezVarA = ((ne) c16).M.a(str);
        if (!(ezVarA instanceof au)) {
            return null;
        }
        Visible visibleF_ = ((au) ezVarA).f_();
        if (visibleF_ instanceof po) {
            return (po) visibleF_;
        }
        return null;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final boolean h() {
        return this.R;
    }

    private boolean h(float f16, float f17) {
        TencentMap.OnPolygonClickListener onPolygonClickListener;
        TencentMap.OnPolylineClickListener onPolylineClickListener;
        bh bhVar = this.f33689as.M;
        List<ez> listA = bhVar.a(bh.a.DESC);
        int size = listA.size();
        ez ezVar = null;
        boolean zA = false;
        for (int i16 = 0; i16 < size; i16++) {
            ezVar = listA.get(i16);
            zA = a(ezVar, f16, f17);
            if (zA) {
                break;
            }
        }
        if (!zA) {
            bh.a aVar = bh.a.DESC;
            ArrayList arrayList = new ArrayList(bhVar.f30388e);
            arrayList.addAll(bhVar.f30387d);
            Collections.sort(arrayList, aVar.f30398c);
            int size2 = arrayList.size();
            for (int i17 = 0; i17 < size2; i17++) {
                ezVar = (ez) arrayList.get(i17);
                zA = a(ezVar, f16, f17);
                if (zA) {
                    break;
                }
            }
        }
        if (!zA) {
            List<Polygon> listC = bhVar.c();
            for (int size3 = listC.size() - 1; size3 >= 0; size3--) {
                ezVar = (ez) listC.get(size3);
                zA = a(ezVar, f16, f17);
                if (zA) {
                    break;
                }
            }
        }
        if (zA) {
            if (ezVar instanceof av) {
                return a((av) ezVar, false);
            }
            if (ezVar instanceof ax) {
                ax axVar = (ax) ezVar;
                if (!axVar.isClickable() || (onPolylineClickListener = this.f33694ax) == null) {
                    return false;
                }
                onPolylineClickListener.onPolylineClick(axVar, ((ne) this.d_).f31954p.fromScreenLocation(new Point((int) f16, (int) f17)));
            } else {
                if (!(ezVar instanceof aw)) {
                    return false;
                }
                aw awVar = (aw) ezVar;
                if (!awVar.isClickable() || (onPolygonClickListener = this.f33695ay) == null) {
                    return false;
                }
                onPolygonClickListener.onPolygonClick(awVar, ((ne) this.d_).f31954p.fromScreenLocation(new Point((int) f16, (int) f17)));
            }
            return true;
        }
        return bhVar.f30393j.a(f16, f17);
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void a(fn fnVar) {
        if (this.aF == null) {
            this.aF = new ArrayList();
        }
        if (this.aF.contains(fnVar)) {
            return;
        }
        this.aF.add(fnVar);
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void a(boolean z16) {
        this.f33610i = z16;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void a(bb bbVar) {
        this.f33619r = bbVar;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void a(TencentMapGestureListener tencentMapGestureListener) {
        if (this.f33681ak == null) {
            this.f33681ak = new TencentMapGestureListenerList();
        }
        this.f33681ak.addListener(tencentMapGestureListener);
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void d(int i16, int i17) {
        this.I = i16;
        this.f33595J = i17;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void a(int i16) {
        this.aP = i16;
        a(this.aO, i16);
        H();
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void a(int i16, int i17) {
        this.aO = i16;
        this.aP = i17;
        ((VectorMap) this.e_).c(i16, i17);
        H();
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void a(float f16) {
        if (this.aQ == f16) {
            return;
        }
        this.aQ = f16;
        if (this.f33617p.isEmpty()) {
            return;
        }
        ga gaVar = new ga();
        gaVar.f30991f = 1;
        gaVar.f30994i = ((VectorMap) this.e_).s();
        gaVar.f30995j = ((VectorMap) this.e_).getProjection().a(new Point(0, this.f33596aa / 2), new Point(this.Z, this.f33596aa / 2));
        Iterator<fh> it = this.f33617p.iterator();
        while (it.hasNext()) {
            it.next().a(gaVar);
        }
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void a(fh fhVar) {
        this.f33617p.remove(fhVar);
        this.f33617p.add(fhVar);
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void a(TencentMap.OnDismissCallback onDismissCallback) {
        this.f33622u = onDismissCallback;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void a(TencentMap.OnIndoorStateChangeListener onIndoorStateChangeListener) {
        this.f33623v = onIndoorStateChangeListener;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void a(TencentMap.OnMapPoiClickListener onMapPoiClickListener) {
        this.f33624w = onMapPoiClickListener;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void a(sj sjVar) {
        this.f33613l = sjVar;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void a(qs qsVar) {
        this.f33614m = qsVar;
    }

    private void a(TencentMap.OnScaleViewChangedListener onScaleViewChangedListener) {
        this.A = onScaleViewChangedListener;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void a(TencentMap.OnCameraChangeListener onCameraChangeListener) {
        List<TencentMap.OnCameraChangeListener> list = this.f33620s;
        if (list != null && onCameraChangeListener != null) {
            list.add(onCameraChangeListener);
        }
        if ((onCameraChangeListener == null) && !this.f33611j.f32935b.f32919e) {
            ((VectorMap) this.e_).a((ba) null);
        } else {
            ((VectorMap) this.e_).a(this.aG);
        }
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void a(OverSeaTileProvider overSeaTileProvider) {
        sp spVar = this.f33611j;
        if (spVar == null || spVar.f32936c == overSeaTileProvider) {
            return;
        }
        LogUtil.c(kx.f31646i, "\u8bbe\u7f6e\u81ea\u5b9a\u4e49\u6d77\u5916\u56fe\u6e90\uff0cold[" + spVar.f32936c + "] to new[" + overSeaTileProvider + "]");
        spVar.f32936c = overSeaTileProvider;
        spVar.f32938e = true;
        so soVar = spVar.f32935b;
        soVar.f32925k = overSeaTileProvider;
        List<ss> listC = soVar.c();
        tr trVar = spVar.f32934a;
        if (trVar != null) {
            trVar.a(false, listC);
        }
        spVar.a();
    }

    @Override // com.tencent.mapsdk.internal.tz, com.tencent.mapsdk.internal.ua.m
    public final void a(GL10 gl10, int i16, int i17) {
        super.a(gl10, i16, i17);
        this.Z = i16;
        this.f33596aa = i17;
        c((int) (i16 * this.K), (int) (i17 * this.L));
        d((int) (this.Z * this.M), (int) (this.f33596aa * this.N));
    }

    @Override // com.tencent.mapsdk.internal.tz, com.tencent.mapsdk.internal.ua.m
    public final boolean a(GL10 gl10) throws Throwable {
        int i16;
        bh bhVar;
        TencentMap.OnMapFrameFinishCallback onMapFrameFinishCallbackX = X();
        if (!this.f33684an) {
            if (onMapFrameFinishCallbackX != null) {
                ko.a(new Runnable() { // from class: com.tencent.mapsdk.internal.tr.5

                    /* renamed from: a */
                    final /* synthetic */ TencentMap.OnMapFrameFinishCallback f33640a;

                    public AnonymousClass5(TencentMap.OnMapFrameFinishCallback onMapFrameFinishCallbackX2) {
                        onMapFrameFinishCallback = onMapFrameFinishCallbackX2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        onMapFrameFinishCallback.onMapFrameStart();
                    }
                });
            }
            this.f33684an = true;
        }
        C c16 = this.d_;
        boolean z16 = false;
        if (c16 != 0 && (bhVar = ((ne) c16).M) != null) {
            synchronized (this.f33608g) {
                ez[] ezVarArr = {null};
                ArrayList arrayList = new ArrayList(bhVar.f30384a.values());
                Collections.sort(arrayList, bh.a.ASC.f30398c);
                Util.foreach(arrayList, new AnonymousClass1(ezVarArr, gl10));
                ez ezVar = ezVarArr[0];
                if (ezVar != null) {
                    ezVar.a(gl10);
                }
            }
        }
        boolean zA = super.a(gl10);
        if (!this.aV) {
            if (ab() != MapViewType.SurfaceView || (i16 = this.aU) == 1) {
                LogUtil.a(this.f30456f).b(la.a.f31702e, "asyncCopyConfig: " + this.aZ + ", halfSyncCopyConfig: " + this.f33605ba);
                if (this.aZ) {
                    qe.a(I(), ad().f30449c);
                } else if (this.f33605ba) {
                    Context contextI = I();
                    String str = ad().f30449c;
                    if (contextI != null) {
                        String strA = mz.a(contextI, (TencentMapOptions) null).a(str);
                        mv mvVarA = mx.a(contextI, str);
                        mw.c(mvVarA, strA);
                        mw.d(mvVarA, strA);
                        mw.a(contextI, mvVarA, strA, ep.f30797d);
                        mw.a(contextI, mvVarA, strA, ep.f30795b);
                        mw.a(contextI, mvVarA, strA, ep.f30796c);
                        mw.a(contextI, mvVarA, strA, ep.f30798e);
                        mw.a(contextI, mvVarA, strA, ep.f30799f);
                        mw.a(contextI, mvVarA, strA, ep.f30800g);
                        mw.a(contextI, mvVarA, strA, ep.f30801h);
                    }
                    VectorMap vectorMap = (VectorMap) this.e_;
                    if (vectorMap != null) {
                        vectorMap.u();
                    }
                }
                this.aV = true;
            } else if (zA) {
                this.aU = i16 + 1;
            }
        }
        if (!this.f33685ao && K()) {
            if (onMapFrameFinishCallbackX2 != null) {
                ko.a(new Runnable() { // from class: com.tencent.mapsdk.internal.tr.6

                    /* renamed from: a */
                    final /* synthetic */ TencentMap.OnMapFrameFinishCallback f33642a;

                    public AnonymousClass6(TencentMap.OnMapFrameFinishCallback onMapFrameFinishCallbackX2) {
                        onMapFrameFinishCallback = onMapFrameFinishCallbackX2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        onMapFrameFinishCallback.onMapFrameFinished();
                    }
                });
            }
            this.f33685ao = true;
        }
        if (!this.f33683am && at()) {
            z16 = true;
        }
        if (z16) {
            n(true);
            this.f33689as.f31949k.c();
        }
        if (this.D != null && (at() || SystemClock.elapsedRealtime() > this.E)) {
            Handler handler = this.D;
            sj sjVar = this.f33613l;
            if (sjVar != null) {
                sjVar.l();
            }
            b(handler, gl10);
            sj sjVar2 = this.f33613l;
            if (sjVar2 != null) {
                sjVar2.m();
            }
            this.D = null;
        }
        return zA;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void b(boolean z16) {
        this.R = z16;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void b(TencentMapGestureListener tencentMapGestureListener) {
        TencentMapGestureListenerList tencentMapGestureListenerList = this.f33681ak;
        if (tencentMapGestureListenerList == null) {
            return;
        }
        tencentMapGestureListenerList.removeListener(tencentMapGestureListener);
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void b(float f16) {
        TencentMap.OnScaleViewChangedListener onScaleViewChangedListener = this.A;
        if (onScaleViewChangedListener != null) {
            onScaleViewChangedListener.onScaleViewChanged(f16);
        }
        this.f33615n.f30220j.onScaleViewChanged(f16);
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void b(int i16, int i17) {
        if (i16 == 0 || i17 == 0) {
            return;
        }
        if (this.aK == null) {
            GeoPoint geoPointR = ((VectorMap) this.e_).r();
            this.aK = new GeoPoint(geoPointR.getLatitudeE6(), geoPointR.getLongitudeE6());
        }
        this.aK.setLatitudeE6(i16);
        this.aK.setLongitudeE6(i17);
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void b(fh fhVar) {
        this.f33617p.remove(fhVar);
    }

    private void b(TencentMap.OnCameraChangeListener onCameraChangeListener) {
        this.B = onCameraChangeListener;
    }

    private void b(TencentMapOptions tencentMapOptions) throws Throwable {
        String string;
        I().getApplicationContext();
        tu tuVar = new tu(this, ad().f30449c);
        tuVar.b();
        if (!this.aZ && !this.f33605ba) {
            qe.a(I(), ad().f30449c);
            LogUtil.a(this.f30456f).b(la.a.f31702e, "syncCopyConfig");
        } else if (this.f33605ba) {
            Context contextI = I();
            String str = ad().f30449c;
            if (contextI != null) {
                String strA = mz.a(contextI, (TencentMapOptions) null).a(str);
                my myVarA = my.a(contextI);
                qe.a(myVarA);
                int iB = hn.b(hn.n(), myVarA.a(er.f30824e));
                mv mvVarA = mx.a(contextI, str);
                mw.b(mvVarA, strA);
                mw.a(contextI, mvVarA, strA, ep.f30794a);
                if (iB > 0) {
                    myVarA.a(er.f30824e, hn.n());
                }
            }
            LogUtil.a(this.f30456f).b(la.a.f31702e, "halfSyncCopyConfig");
        }
        a(tuVar, rs.c());
        dp dpVar = (dp) cp.a(dp.class);
        VectorMap vectorMap = (VectorMap) this.e_;
        StringBuilder sb6 = new StringBuilder();
        String strJ = dpVar.j();
        if (TextUtils.isEmpty(strJ)) {
            string = null;
        } else {
            String strK = dpVar.k();
            if (!TextUtils.isEmpty(strK)) {
                sb6.append(strK);
                sb6.append("://");
            }
            sb6.append(strJ);
            string = sb6.toString();
        }
        vectorMap.f33928o.a(string);
        dv dvVar = (dv) cp.a(dv.class);
        String satelliteVersion = tencentMapOptions != null ? tencentMapOptions.getSatelliteVersion() : null;
        if (TextUtils.isEmpty(satelliteVersion)) {
            satelliteVersion = "0";
        }
        String strSatelliteUrl = ((dg) dvVar.i()).satelliteUrl("%d", "%d", "%d", satelliteVersion);
        if (!dvVar.f30641c || TextUtils.isEmpty(strSatelliteUrl)) {
            return;
        }
        LogUtil.c(kx.f31644g, "satelliteUrl = ".concat(String.valueOf(strSatelliteUrl)));
        ((VectorMap) this.e_).f33928o.b(strSatelliteUrl);
    }

    private void a(Handler handler, GL10 gl10) {
        sj sjVar = this.f33613l;
        if (sjVar != null) {
            sjVar.l();
        }
        b(handler, gl10);
        sj sjVar2 = this.f33613l;
        if (sjVar2 != null) {
            sjVar2.m();
        }
    }

    private Bitmap a(Bitmap bitmap, Bitmap bitmap2) {
        if (bitmap == null || bitmap.isRecycled() || bitmap2 == null || bitmap2.isRecycled()) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawBitmap(bitmap, new Matrix(), null);
        canvas.drawBitmap(bitmap2, this.f33613l.a().left, this.f33613l.a().top, (Paint) null);
        return bitmapCreateBitmap;
    }

    private boolean a(gc[] gcVarArr) {
        gc[] gcVarArrAh;
        if (this.aS < 25) {
            gcVarArrAh = au();
            this.aS++;
        } else {
            gcVarArrAh = ah();
        }
        if (gcVarArr == null) {
            return true;
        }
        return sm.a(gcVarArrAh, gcVarArr);
    }

    private static boolean a(LatLng latLng, Rect rect) {
        if (latLng != null && rect != null) {
            GeoPoint geoPointFrom = GeoPoint.from(latLng);
            if (geoPointFrom.getLongitudeE6() >= rect.left && geoPointFrom.getLongitudeE6() <= rect.right && geoPointFrom.getLatitudeE6() >= rect.top && geoPointFrom.getLatitudeE6() <= rect.bottom) {
                return true;
            }
        }
        return false;
    }

    private void a(pp ppVar) {
        pt ptVar = this.f33601af;
        if (ptVar != null) {
            ptVar.a(ppVar);
        }
    }

    public final boolean a(MotionEvent motionEvent) {
        pt ptVar = this.f33601af;
        if (ptVar != null) {
            return ptVar.dispatchHoverEvent(motionEvent);
        }
        return false;
    }

    private void a(TencentMap.OnTrafficEventClickListener onTrafficEventClickListener) {
        this.f33602ag = onTrafficEventClickListener;
    }

    private void a(bc bcVar) {
        this.f33604ai.remove(bcVar);
        this.f33604ai.add(bcVar);
    }

    public final void a(boolean z16, List<ss> list) {
        ko.b(new Runnable() { // from class: com.tencent.mapsdk.internal.tr.9

            /* renamed from: a */
            final /* synthetic */ boolean f33648a;

            /* renamed from: b */
            final /* synthetic */ List f33649b;

            public AnonymousClass9(boolean z162, List list2) {
                z = z162;
                list = list2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Iterator it = tr.this.f33604ai.iterator();
                while (it.hasNext()) {
                    ((bc) it.next()).a(z, list);
                }
            }
        });
    }

    private boolean a(ax axVar, float f16, float f17) {
        TencentMap.OnPolylineClickListener onPolylineClickListener;
        if (!axVar.isClickable() || (onPolylineClickListener = this.f33694ax) == null) {
            return false;
        }
        onPolylineClickListener.onPolylineClick(axVar, ((ne) this.d_).f31954p.fromScreenLocation(new Point((int) f16, (int) f17)));
        return true;
    }

    private void b(Handler handler, GL10 gl10) {
        Bitmap bitmapA;
        if (gl10 == null || handler == null) {
            return;
        }
        int i16 = this.Z;
        int i17 = this.f33596aa;
        int i18 = i16 * i17;
        int[] iArr = new int[i18];
        int[] iArr2 = new int[i18];
        IntBuffer intBufferWrap = IntBuffer.wrap(iArr);
        intBufferWrap.position(0);
        gl10.glReadPixels(0, 0, i16, i17, NativeBitmapStruct.GLFormat.GL_RGBA, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, intBufferWrap);
        for (int i19 = 0; i19 < i17; i19++) {
            for (int i26 = 0; i26 < i16; i26++) {
                int i27 = iArr[(i19 * i16) + i26];
                iArr2[(((i17 - i19) - 1) * i16) + i26] = (i27 & (-16711936)) | ((i27 << 16) & 16711680) | ((i27 >> 16) & 255);
            }
        }
        try {
            bitmapA = Bitmap.createBitmap(iArr2, i16, i17, this.F);
        } catch (OutOfMemoryError unused) {
            bitmapA = null;
        }
        WeakReference<bu> weakReference = this.f33692av;
        if (weakReference != null && !(weakReference.get() instanceof ub) && this.f33613l.k()) {
            bitmapA = a(bitmapA, this.f33613l.j());
        }
        handler.sendMessage(handler.obtainMessage(0, bitmapA));
    }

    private boolean a(aw awVar, float f16, float f17) {
        TencentMap.OnPolygonClickListener onPolygonClickListener;
        if (!awVar.isClickable() || (onPolygonClickListener = this.f33695ay) == null) {
            return false;
        }
        onPolygonClickListener.onPolygonClick(awVar, ((ne) this.d_).f31954p.fromScreenLocation(new Point((int) f16, (int) f17)));
        return true;
    }

    private static boolean a(ez ezVar, float f16, float f17) {
        if (ezVar != null && ezVar.isVisible() && ezVar.handleOnTap()) {
            return ezVar.onTap(f16, f17);
        }
        return false;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final CameraPosition a() {
        VectorMap vectorMap = (VectorMap) this.e_;
        GeoPoint geoPointR = vectorMap.r();
        if (geoPointR == null) {
            return null;
        }
        List<TencentMap.OnCameraChangeListener> list = this.f33620s;
        if ((list == null || list.size() <= 0) && this.f33597ab == null) {
            return null;
        }
        LatLng latLngA = kr.a(geoPointR);
        float fV = vectorMap.v();
        if (fV < 0.0f) {
            fV = (fV % 360.0f) + 360.0f;
        }
        return CameraPosition.builder().zoom(vectorMap.f33928o.f31961w.a()).target(latLngA).bearing(fV).tilt(vectorMap.w()).build();
    }

    private void b(bc bcVar) {
        this.f33604ai.remove(bcVar);
    }

    private void b(GL10 gl10) {
        bh bhVar;
        C c16 = this.d_;
        if (c16 == 0 || (bhVar = ((ne) c16).M) == null) {
            return;
        }
        synchronized (this.f33608g) {
            ez[] ezVarArr = {null};
            ArrayList arrayList = new ArrayList(bhVar.f30384a.values());
            Collections.sort(arrayList, bh.a.ASC.f30398c);
            Util.foreach(arrayList, new AnonymousClass1(ezVarArr, gl10));
            ez ezVar = ezVarArr[0];
            if (ezVar != null) {
                ezVar.a(gl10);
            }
        }
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void a(TencentMapOptions tencentMapOptions) throws Throwable {
        String string;
        I().getApplicationContext();
        tu tuVar = new tu(this, ad().f30449c);
        tuVar.b();
        if (!this.aZ && !this.f33605ba) {
            qe.a(I(), ad().f30449c);
            LogUtil.a(this.f30456f).b(la.a.f31702e, "syncCopyConfig");
        } else if (this.f33605ba) {
            Context contextI = I();
            String str = ad().f30449c;
            if (contextI != null) {
                String strA = mz.a(contextI, (TencentMapOptions) null).a(str);
                my myVarA = my.a(contextI);
                qe.a(myVarA);
                int iB = hn.b(hn.n(), myVarA.a(er.f30824e));
                mv mvVarA = mx.a(contextI, str);
                mw.b(mvVarA, strA);
                mw.a(contextI, mvVarA, strA, ep.f30794a);
                if (iB > 0) {
                    myVarA.a(er.f30824e, hn.n());
                }
            }
            LogUtil.a(this.f30456f).b(la.a.f31702e, "halfSyncCopyConfig");
        }
        a(tuVar, rs.c());
        dp dpVar = (dp) cp.a(dp.class);
        VectorMap vectorMap = (VectorMap) this.e_;
        StringBuilder sb6 = new StringBuilder();
        String strJ = dpVar.j();
        if (TextUtils.isEmpty(strJ)) {
            string = null;
        } else {
            String strK = dpVar.k();
            if (!TextUtils.isEmpty(strK)) {
                sb6.append(strK);
                sb6.append("://");
            }
            sb6.append(strJ);
            string = sb6.toString();
        }
        vectorMap.f33928o.a(string);
        dv dvVar = (dv) cp.a(dv.class);
        String satelliteVersion = tencentMapOptions != null ? tencentMapOptions.getSatelliteVersion() : null;
        if (TextUtils.isEmpty(satelliteVersion)) {
            satelliteVersion = "0";
        }
        String strSatelliteUrl = ((dg) dvVar.i()).satelliteUrl("%d", "%d", "%d", satelliteVersion);
        if (dvVar.f30641c && !TextUtils.isEmpty(strSatelliteUrl)) {
            LogUtil.c(kx.f31644g, "satelliteUrl = ".concat(String.valueOf(strSatelliteUrl)));
            ((VectorMap) this.e_).f33928o.b(strSatelliteUrl);
        }
        M m16 = this.e_;
        if (!((VectorMap) m16).f33928o.f31958t) {
            ((VectorMap) m16).setMapStyle(0);
        } else {
            ((VectorMap) m16).setMapStyle(5);
        }
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void b(qa.b bVar) {
        M m16 = this.e_;
        if (m16 == 0) {
            this.f33606bb.remove(bVar);
            return;
        }
        VectorMap vectorMap = (VectorMap) m16;
        qa qaVar = vectorMap.f33931r;
        if (qaVar != null) {
            qaVar.b(bVar);
        } else {
            vectorMap.f33934u.remove(bVar);
        }
    }

    private boolean a(TappedElement tappedElement) {
        sa saVar;
        ne neVar = this.f33689as;
        if (neVar == null || (saVar = neVar.D) == null) {
            return false;
        }
        TrafficEvent trafficEventA = saVar.a((int) tappedElement.itemId);
        TencentMap.OnTrafficEventClickListener onTrafficEventClickListener = this.f33602ag;
        if (onTrafficEventClickListener == null || trafficEventA == null) {
            return false;
        }
        onTrafficEventClickListener.onTrafficEventClicked(trafficEventA);
        return true;
    }

    @Override // com.tencent.mapsdk.internal.tz, com.tencent.mapsdk.internal.ua.m
    public final void a(GL10 gl10, EGLConfig eGLConfig) {
        lb.a(la.f31697ab, this.f30456f);
        super.a(gl10, eGLConfig);
    }

    public final boolean a(av avVar, boolean z16) {
        boolean z17 = false;
        if (((VectorMap) this.e_) == null) {
            return false;
        }
        if (avVar == null) {
            b("");
            return true;
        }
        an anVar = avVar.f30302b;
        String id6 = anVar.getId();
        TencentMap.OnMarkerClickListener onMarkerClickListener = this.aC;
        if (onMarkerClickListener != null && !z16 && onMarkerClickListener.onMarkerClick(avVar)) {
            return true;
        }
        if (!avVar.isInfoWindowEnable()) {
            return false;
        }
        if (!this.f33598ac) {
            an anVar2 = this.f33599ad;
            if (anVar2 == null) {
                anVar.showInfoWindow();
                this.f33599ad = anVar;
                return true;
            }
            if (anVar2 == anVar) {
                if (anVar.h() != null && anVar.h().c()) {
                    z17 = true;
                }
                if (z17) {
                    anVar.hideInfoWindow();
                    this.f33599ad = null;
                } else {
                    anVar.showInfoWindow();
                    this.f33599ad = anVar;
                }
                return true;
            }
            anVar2.hideInfoWindow();
            anVar.showInfoWindow();
            this.f33599ad = anVar;
            return true;
        }
        if (anVar.i()) {
            if (anVar.h() == null) {
                anVar.showInfoWindow();
            } else if (anVar.isInfoWindowShown()) {
                anVar.hideInfoWindow();
            } else {
                anVar.showInfoWindow();
                this.f33599ad = anVar;
            }
        }
        b(id6);
        return true;
    }

    @Override // com.tencent.mapsdk.internal.az
    public final void a(qa.b bVar) {
        M m16 = this.e_;
        if (m16 == 0) {
            this.f33606bb.put(bVar, Boolean.TRUE);
        } else {
            ((VectorMap) m16).a(bVar);
        }
    }
}
