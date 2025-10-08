package com.tencent.mapsdk.internal;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import android.view.WindowManager;
import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;
import com.tencent.map.lib.models.AnnocationText;
import com.tencent.map.lib.models.AnnocationTextResult;
import com.tencent.map.lib.models.GeoPoint;
import com.tencent.map.lib.models.IndoorCellInfo;
import com.tencent.map.lib.models.MaskLayer;
import com.tencent.map.lib.models.PolygonInfo;
import com.tencent.map.lib.models.SubMarkerInfo;
import com.tencent.map.sdk.utilities.visualization.aggregation.AggregationOverlayProvider;
import com.tencent.map.sdk.utilities.visualization.glmodel.GLModelOverlayProvider;
import com.tencent.map.sdk.utilities.visualization.heatmap.GradientVectorOverlayProvider;
import com.tencent.map.sdk.utilities.visualization.od.ArcLineOverlayProvider;
import com.tencent.map.sdk.utilities.visualization.scatterplot.BitmapScatterPlotOverlayProvider;
import com.tencent.map.sdk.utilities.visualization.scatterplot.DotScatterPlotOverlayProvider;
import com.tencent.map.sdk.utilities.visualization.trails.TrailOverlayProvider;
import com.tencent.map.tools.CallbackRunnable;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.engine.jni.models.TappedElement;
import com.tencent.mapsdk.internal.aa;
import com.tencent.mapsdk.internal.la;
import com.tencent.mapsdk.internal.tk;
import com.tencent.mapsdk.internal.tk.AnonymousClass10;
import com.tencent.mapsdk.internal.tk.AnonymousClass100;
import com.tencent.mapsdk.internal.tk.AnonymousClass101;
import com.tencent.mapsdk.internal.tk.AnonymousClass102;
import com.tencent.mapsdk.internal.tk.AnonymousClass106;
import com.tencent.mapsdk.internal.tk.AnonymousClass107;
import com.tencent.mapsdk.internal.tk.AnonymousClass108;
import com.tencent.mapsdk.internal.tk.AnonymousClass109;
import com.tencent.mapsdk.internal.tk.AnonymousClass110;
import com.tencent.mapsdk.internal.tk.AnonymousClass111;
import com.tencent.mapsdk.internal.tk.AnonymousClass115;
import com.tencent.mapsdk.internal.tk.AnonymousClass120;
import com.tencent.mapsdk.internal.tk.AnonymousClass121;
import com.tencent.mapsdk.internal.tk.AnonymousClass141;
import com.tencent.mapsdk.internal.tk.AnonymousClass144;
import com.tencent.mapsdk.internal.tk.AnonymousClass146;
import com.tencent.mapsdk.internal.tk.AnonymousClass151;
import com.tencent.mapsdk.internal.tk.AnonymousClass154;
import com.tencent.mapsdk.internal.tk.AnonymousClass160;
import com.tencent.mapsdk.internal.tk.AnonymousClass161;
import com.tencent.mapsdk.internal.tk.AnonymousClass162;
import com.tencent.mapsdk.internal.tk.AnonymousClass164;
import com.tencent.mapsdk.internal.tk.AnonymousClass166;
import com.tencent.mapsdk.internal.tk.AnonymousClass167;
import com.tencent.mapsdk.internal.tk.AnonymousClass168;
import com.tencent.mapsdk.internal.tk.AnonymousClass171;
import com.tencent.mapsdk.internal.tk.AnonymousClass172;
import com.tencent.mapsdk.internal.tk.AnonymousClass173;
import com.tencent.mapsdk.internal.tk.AnonymousClass177;
import com.tencent.mapsdk.internal.tk.AnonymousClass178;
import com.tencent.mapsdk.internal.tk.AnonymousClass192;
import com.tencent.mapsdk.internal.tk.AnonymousClass27;
import com.tencent.mapsdk.internal.tk.AnonymousClass28;
import com.tencent.mapsdk.internal.tk.AnonymousClass29;
import com.tencent.mapsdk.internal.tk.AnonymousClass33;
import com.tencent.mapsdk.internal.tk.AnonymousClass34;
import com.tencent.mapsdk.internal.tk.AnonymousClass36;
import com.tencent.mapsdk.internal.tk.AnonymousClass37;
import com.tencent.mapsdk.internal.tk.AnonymousClass38;
import com.tencent.mapsdk.internal.tk.AnonymousClass41;
import com.tencent.mapsdk.internal.tk.AnonymousClass42;
import com.tencent.mapsdk.internal.tk.AnonymousClass44;
import com.tencent.mapsdk.internal.tk.AnonymousClass45;
import com.tencent.mapsdk.internal.tk.AnonymousClass47;
import com.tencent.mapsdk.internal.tk.AnonymousClass48;
import com.tencent.mapsdk.internal.tk.AnonymousClass50;
import com.tencent.mapsdk.internal.tk.AnonymousClass51;
import com.tencent.mapsdk.internal.tk.AnonymousClass53;
import com.tencent.mapsdk.internal.tk.AnonymousClass57;
import com.tencent.mapsdk.internal.tk.AnonymousClass6;
import com.tencent.mapsdk.internal.tk.AnonymousClass63;
import com.tencent.mapsdk.internal.tk.AnonymousClass9;
import com.tencent.mapsdk.internal.v;
import com.tencent.tencentmap.mapsdk.maps.CustomRender;
import com.tencent.tencentmap.mapsdk.maps.TencentMap;
import com.tencent.tencentmap.mapsdk.maps.TencentMapComponent;
import com.tencent.tencentmap.mapsdk.maps.TencentMapOptions;
import com.tencent.tencentmap.mapsdk.maps.VisualSettings;
import com.tencent.tencentmap.mapsdk.maps.model.Circle;
import com.tencent.tencentmap.mapsdk.maps.model.CircleOptions;
import com.tencent.tencentmap.mapsdk.maps.model.GroundOverlay;
import com.tencent.tencentmap.mapsdk.maps.model.GroundOverlayOptions;
import com.tencent.tencentmap.mapsdk.maps.model.IntersectionOverlay;
import com.tencent.tencentmap.mapsdk.maps.model.IntersectionOverlayOptions;
import com.tencent.tencentmap.mapsdk.maps.model.Language;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;
import com.tencent.tencentmap.mapsdk.maps.model.LatLngBounds;
import com.tencent.tencentmap.mapsdk.maps.model.MapPoi;
import com.tencent.tencentmap.mapsdk.maps.model.MapRouteSection;
import com.tencent.tencentmap.mapsdk.maps.model.Marker;
import com.tencent.tencentmap.mapsdk.maps.model.MarkerOptions;
import com.tencent.tencentmap.mapsdk.maps.model.OverSeaTileProvider;
import com.tencent.tencentmap.mapsdk.maps.model.Polyline;
import com.tencent.tencentmap.mapsdk.maps.model.PolylineOptions;
import com.tencent.tencentmap.mapsdk.maps.model.TrafficStyle;
import com.tencent.tencentmap.mapsdk.maps.model.VectorHeatOverlay;
import com.tencent.tencentmap.mapsdk.maps.model.VectorHeatOverlayOptions;
import com.tencent.tencentmap.mapsdk.maps.model.VectorOverlay;
import com.tencent.tencentmap.mapsdk.maps.model.VectorOverlayProvider;
import java.io.File;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes11.dex */
public final class ne extends br implements bd, fo, v.a {
    private static final int Q = 50;
    private static final int R = 6;
    private static final int T = 100;
    private static final int U = 100;
    private static final float V = 2.0f;
    public om A;
    public c B;
    public d C;
    public sa D;
    public boolean E;
    public Rect F;
    public int G;
    public int H;
    public CustomRender I;

    /* renamed from: J */
    public pb f31935J;
    public final re K;
    public final List<oz> L;
    public final bh M;
    public int N;
    public TencentMap.OnVectorOverlayClickListener O;
    public fb P;
    private final int S;
    private final LinkedBlockingQueue<a> W;
    private oq X;
    private ll<Integer, Integer> Y;
    private ll<Integer, List<Integer>> Z;

    /* renamed from: aa */
    private boolean f31936aa;

    /* renamed from: ab */
    private boolean f31937ab;

    /* renamed from: ac */
    private int f31938ac;

    /* renamed from: ad */
    private int f31939ad;

    /* renamed from: ae */
    private float f31940ae;

    /* renamed from: af */
    private float f31941af;

    /* renamed from: ag */
    private boolean f31942ag;

    /* renamed from: ah */
    private Rect f31943ah;

    /* renamed from: ai */
    private boolean f31944ai;

    /* renamed from: aj */
    private int f31945aj;

    /* renamed from: ak */
    private String f31946ak;

    /* renamed from: i */
    public final tk f31947i;

    /* renamed from: j */
    public final mp f31948j;

    /* renamed from: k */
    public final ad f31949k;

    /* renamed from: l */
    public rw f31950l;

    /* renamed from: m */
    public final bi f31951m;

    /* renamed from: n */
    public final nd f31952n;

    /* renamed from: o */
    public final az f31953o;

    /* renamed from: p */
    public final ey f31954p;

    /* renamed from: q */
    public final VisualSettings f31955q;

    /* renamed from: r */
    public final Rect f31956r;

    /* renamed from: s */
    public boolean f31957s;

    /* renamed from: t */
    public boolean f31958t;

    /* renamed from: u */
    public w f31959u;

    /* renamed from: v */
    public final f f31960v;

    /* renamed from: w */
    public final v f31961w;

    /* renamed from: x */
    public ol f31962x;

    /* renamed from: y */
    public volatile boolean f31963y;

    /* renamed from: z */
    public boolean f31964z;

    /* renamed from: com.tencent.mapsdk.internal.ne$1 */
    public class AnonymousClass1 implements a {
        public AnonymousClass1() {
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (ne.this.f31947i != null) {
                ne.this.f31948j.a(gl10);
            }
        }
    }

    public interface a {
        void a(GL10 gl10);
    }

    public enum b {
        UnderMainMap(2),
        Under3DBuiding(4),
        UnderHandDraw(6),
        UnderPoi(8),
        UnderToplayer(10),
        AboveToplayer(12);


        /* renamed from: g */
        public int f31973g;

        b(int i16) {
            this.f31973g = i16;
        }
    }

    public class d implements fi {

        /* renamed from: a */
        public List<MapRouteSection> f31976a;

        /* renamed from: b */
        public List<GeoPoint> f31977b;

        public d() {
            ne.this.a(this);
        }

        private void a() {
            ne.this.b(this);
        }

        private void b() {
            ne.this.f31947i.w();
            this.f31976a = null;
            this.f31977b = null;
        }

        private void a(List<MapRouteSection> list, List<GeoPoint> list2) {
            this.f31976a = list;
            this.f31977b = list2;
            ne.this.f31947i.a(list, list2);
        }

        @Override // com.tencent.mapsdk.internal.fi
        public final void a(Language language) {
            if (language != Language.zh) {
                ne.this.f31947i.w();
            } else {
                if (this.f31976a == null || this.f31977b == null) {
                    return;
                }
                ne.this.f31947i.a(this.f31976a, this.f31977b);
            }
        }
    }

    public enum e {
        DAY,
        NIGHT
    }

    public class f {

        /* renamed from: b */
        private final ArrayList<g> f31983b;

        /* renamed from: c */
        private g f31984c;

        public /* synthetic */ f(ne neVar, byte b16) {
            this();
        }

        private g d() {
            g gVar;
            synchronized (this.f31983b) {
                gVar = this.f31983b.size() > 0 ? this.f31983b.get(0) : null;
            }
            return gVar;
        }

        public final boolean b() {
            boolean z16;
            synchronized (this.f31983b) {
                ArrayList<g> arrayList = this.f31983b;
                z16 = arrayList == null || arrayList.isEmpty();
            }
            return z16;
        }

        public final synchronized g c() {
            g gVarD = d();
            this.f31984c = gVarD;
            if (gVarD == null) {
                return null;
            }
            if (gVarD.c()) {
                a(this.f31984c);
                return null;
            }
            ne.this.f31949k.e();
            g gVar = this.f31984c;
            Rect rect = gVar.f31993i;
            int i16 = gVar.f31991g;
            int i17 = gVar.f31992h;
            Rect rect2 = new Rect();
            int iA = (int) (hs.a(ne.this.getContext()) * 20.0f);
            int iWidth = ((ne.this.f31956r.width() - i16) / 2) + iA;
            rect2.right = iWidth;
            rect2.left = iWidth;
            int iHeight = ((ne.this.f31956r.height() - i17) / 2) + iA;
            rect2.bottom = iHeight;
            rect2.top = iHeight;
            ne.this.f31949k.c(rect, rect2);
            return this.f31984c;
        }

        private f() {
            this.f31983b = new ArrayList<>();
        }

        public void a(ez ezVar, Rect rect, fp fpVar, int i16, int i17) {
            g gVar = new g(ne.this, ezVar, rect, fpVar, i16, i17, (byte) 0);
            synchronized (this.f31983b) {
                this.f31983b.add(gVar);
            }
            LogUtil.b("snapshot addSnapshotRequest");
            ne.this.f31963y = true;
        }

        public final synchronized void a() {
            LogUtil.b("snapshot cancel");
            synchronized (this.f31983b) {
                this.f31983b.clear();
            }
            g gVar = this.f31984c;
            if (gVar != null) {
                gVar.f31994j = 1;
                gVar.f31989e = 0;
            }
        }

        public final synchronized void a(GL10 gl10, nd ndVar) {
            if (ne.this.f31947i == null) {
                return;
            }
            ez ezVar = this.f31984c.f31990f;
            if (ezVar != null) {
                ezVar.a(gl10);
            }
            ndVar.a();
        }

        public final synchronized void a(GL10 gl10) {
            g gVar = this.f31984c;
            if (gVar != null && !gVar.c()) {
                g gVar2 = this.f31984c;
                a(gl10, gVar2.f31991g, gVar2.f31992h);
                a(this.f31984c);
            }
        }

        private void a(g gVar) {
            if (gVar == null || gVar.a()) {
                return;
            }
            gVar.b();
            synchronized (this.f31983b) {
                this.f31983b.remove(gVar);
            }
            ne.this.f31949k.f();
        }

        private Bitmap a(GL10 gl10, int i16, int i17) {
            int i18 = i16 * i17;
            int[] iArr = new int[i18];
            int[] iArr2 = new int[i18];
            IntBuffer intBufferWrap = IntBuffer.wrap(iArr);
            intBufferWrap.position(0);
            gl10.glReadPixels((ne.this.f31956r.width() - i16) / 2, (ne.this.f31956r.height() - i17) / 2, i16, i17, NativeBitmapStruct.GLFormat.GL_RGBA, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, intBufferWrap);
            for (int i19 = 0; i19 < i17; i19++) {
                for (int i26 = 0; i26 < i16; i26++) {
                    int i27 = iArr[(i19 * i16) + i26];
                    iArr2[(((i17 - i19) - 1) * i16) + i26] = (i27 & (-16711936)) | ((i27 << 16) & 16711680) | ((i27 >> 16) & 255);
                }
            }
            try {
                return Bitmap.createBitmap(iArr2, i16, i17, Bitmap.Config.RGB_565);
            } catch (OutOfMemoryError unused) {
                return Bitmap.createBitmap(iArr2, i16, i17, Bitmap.Config.RGB_565);
            }
        }
    }

    public class g {

        /* renamed from: a */
        public static final int f31985a = 0;

        /* renamed from: b */
        public static final int f31986b = 1;

        /* renamed from: c */
        public static final int f31987c = 2;

        /* renamed from: d */
        public static final int f31988d = 3;

        /* renamed from: e */
        int f31989e;

        /* renamed from: f */
        ez f31990f;

        /* renamed from: g */
        int f31991g;

        /* renamed from: h */
        int f31992h;

        /* renamed from: i */
        Rect f31993i;

        /* renamed from: j */
        int f31994j;

        /* renamed from: l */
        private fp f31996l;

        public /* synthetic */ g(ne neVar, ez ezVar, Rect rect, fp fpVar, int i16, int i17, byte b16) {
            this(ezVar, rect, fpVar, i16, i17);
        }

        private static /* synthetic */ int b(g gVar) {
            gVar.f31989e = 0;
            return 0;
        }

        private static /* synthetic */ int c(g gVar) {
            int i16 = gVar.f31989e;
            gVar.f31989e = i16 + 1;
            return i16;
        }

        private g(ez ezVar, Rect rect, fp fpVar, int i16, int i17) {
            this.f31989e = 0;
            this.f31990f = ezVar;
            this.f31993i = rect;
            this.f31996l = fpVar;
            this.f31991g = i16;
            this.f31992h = i17;
            this.f31994j = 0;
        }

        private void d() {
            this.f31994j = 1;
            this.f31989e = 0;
        }

        private boolean e() {
            StringBuilder sb6 = new StringBuilder("is processing:");
            sb6.append(this.f31994j == 3);
            LogUtil.b(sb6.toString());
            return this.f31994j == 3;
        }

        public final synchronized boolean a() {
            return this.f31994j == 2;
        }

        public final synchronized void b() {
            this.f31994j = 2;
            this.f31989e = 0;
        }

        public final boolean c() {
            return this.f31994j == 1;
        }

        private void a(int i16) {
            this.f31994j = i16;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ne(Context context, TencentMapOptions tencentMapOptions, bo boVar) {
        super(context, tencentMapOptions, boVar);
        this.f31963y = false;
        this.f31964z = true;
        this.f31936aa = true;
        this.E = true;
        this.f31937ab = false;
        this.f31938ac = 0;
        this.f31939ad = 0;
        this.f31940ae = 0.5f;
        this.f31941af = 0.5f;
        this.f31942ag = true;
        this.G = 18;
        this.H = 14;
        this.P = null;
        this.N = boVar.f30456f;
        az azVar = (az) boVar;
        this.f31953o = azVar;
        bh bhVar = new bh(azVar, this);
        this.M = bhVar;
        tk tkVar = new tk(context, this);
        this.f31947i = tkVar;
        v vVar = new v(this);
        this.f31961w = vVar;
        vVar.a(this);
        Rect rect = new Rect();
        this.f31956r = rect;
        bi biVar = new bi(bhVar, this);
        this.f31951m = biVar;
        azVar.a(biVar);
        this.K = new re(getContext(), this);
        this.f31954p = new y(this);
        this.f31955q = new z(this);
        ad adVar = new ad(this);
        this.f31949k = adVar;
        tkVar.f33083f = adVar;
        this.f31948j = new mp();
        this.f31952n = new nd(this, tkVar);
        this.f31960v = new f(this, (byte) 0);
        this.W = new LinkedBlockingQueue<>();
        this.L = new CopyOnWriteArrayList();
        if (getContext() != null) {
            this.S = (int) ((getContext().getResources().getDisplayMetrics().density * 6.0f) + 0.5d);
        } else {
            this.S = 6;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        rect.set(0, 0, windowManager.getDefaultDisplay().getWidth(), windowManager.getDefaultDisplay().getHeight());
    }

    private tk S() {
        return this.f31947i;
    }

    private int T() {
        return this.N;
    }

    private boolean U() {
        tk tkVar = this.f31947i;
        if (tkVar == null || tkVar.f33082e == 0) {
            return false;
        }
        if (SystemClock.elapsedRealtime() - tkVar.f33089l > 560) {
            tkVar.f33081d.nativeClearDownloadURLCache(tkVar.f33082e);
            tkVar.f33089l = SystemClock.elapsedRealtime();
        }
        return tkVar.f33081d.nativeGenerateTextures(tkVar.f33082e);
    }

    private lu V() {
        return this.f31962x.d();
    }

    private mp W() {
        return this.f31948j;
    }

    private void X() {
        rw rwVar;
        bu buVar;
        if (this.f31947i == null) {
            return;
        }
        this.f31963y = true;
        this.E = true;
        tk tkVar = this.f31947i;
        if (tkVar != null && tkVar.f33082e != 0) {
            tkVar.b(tkVar.new AnonymousClass38());
        }
        h(this.E);
        if (this.f31964z) {
            aa aaVar = this.f31949k.f30256o;
            aa.a aVar = aaVar.f30194d;
            if (aVar != null) {
                aVar.destroy();
            }
            aa.a aVar2 = new aa.a(aaVar);
            aaVar.f30194d = aVar2;
            aVar2.start();
            this.f31964z = false;
        } else {
            aa aaVar2 = this.f31949k.f30256o;
            if (aaVar2 != null) {
                aaVar2.b();
            }
        }
        az azVar = this.f31953o;
        if (azVar != null && azVar.getMapRenderView() != null && (buVar = this.f31953o.getMapRenderView().get()) != null) {
            buVar.d();
        }
        if (this.f31957s) {
            this.f31947i.l();
        }
        if (this.f31958t && (rwVar = this.f31950l) != null) {
            rwVar.a();
        }
        sa saVar = this.D;
        if (saVar != null) {
            saVar.f32741g = false;
            saVar.f32743i.sendEmptyMessage(130818);
        }
    }

    private void Y() {
        rw rwVar;
        if (this.f31947i == null) {
            return;
        }
        this.f31963y = false;
        this.E = false;
        h(false);
        sa saVar = this.D;
        if (saVar != null) {
            saVar.f32741g = true;
        }
        aa aaVar = this.f31949k.f30256o;
        if (aaVar != null) {
            aaVar.a();
        }
        this.f31947i.m();
        if (!this.f31958t || (rwVar = this.f31950l) == null) {
            return;
        }
        rwVar.f32719b.a();
    }

    private void Z() {
        rw rwVar;
        if (!this.f31958t || (rwVar = this.f31950l) == null) {
            return;
        }
        rwVar.f32719b.a();
    }

    private void aA() {
        tk tkVar = this.f31947i;
        if (tkVar == null || tkVar.f33082e == 0) {
            return;
        }
        tkVar.b(tkVar.new AnonymousClass38());
    }

    private Language aB() {
        if (this.B == null) {
            this.B = new c();
        }
        tk tkVar = ne.this.f31947i;
        return tkVar == null ? Language.zh : Language.wrap(tkVar.f33081d.nativeGetLanguage(tkVar.f33082e));
    }

    private nd aC() {
        return this.f31952n;
    }

    private sa aD() {
        return this.D;
    }

    private ol aE() {
        return this.f31962x;
    }

    private String aF() {
        return this.f31946ak;
    }

    private bh aG() {
        return this.M;
    }

    private String aH() {
        tk tkVar = this.f31947i;
        if (tkVar == null) {
            return null;
        }
        return (String) tkVar.a(tkVar.new AnonymousClass51(), (tk.AnonymousClass51) null);
    }

    private String aI() {
        tk tkVar = this.f31947i;
        if (tkVar == null) {
            return null;
        }
        return tkVar.a();
    }

    private void aJ() {
        pb pbVar = this.f31935J;
        if (pbVar != null) {
            pbVar.p_();
        }
    }

    private void aK() {
        List<oz> list = this.L;
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<oz> it = this.L.iterator();
        while (it.hasNext()) {
            it.next().j();
        }
    }

    private void aL() {
        List<oz> list = this.L;
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<oz> it = this.L.iterator();
        while (it.hasNext()) {
            it.next().k();
        }
    }

    private re aM() {
        return this.K;
    }

    private void aa() {
        if (this.f31947i == null) {
            return;
        }
        a(new a() { // from class: com.tencent.mapsdk.internal.ne.1
            public AnonymousClass1() {
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (ne.this.f31947i != null) {
                    ne.this.f31948j.a(gl10);
                }
            }
        });
    }

    private w ab() {
        return this.f31959u;
    }

    private void ac() {
        mp mpVar;
        if (this.f31947i == null || (mpVar = this.f31948j) == null) {
            return;
        }
        mpVar.a();
    }

    private Rect ad() {
        return this.F;
    }

    private void ae() {
        this.f31963y = true;
    }

    private int af() {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            return tkVar.d();
        }
        return -1;
    }

    private void ag() {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            tkVar.c();
        }
    }

    private void ah() {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            tkVar.f();
        }
    }

    private boolean ai() {
        return this.f31958t;
    }

    private void aj() {
        if (this.C == null) {
            this.C = new d();
        }
        d dVar = this.C;
        ne.this.f31947i.w();
        dVar.f31976a = null;
        dVar.f31977b = null;
    }

    private boolean ak() {
        tk tkVar = this.f31947i;
        return tkVar != null && ((Integer) tkVar.a((CallbackRunnable<tk.AnonymousClass161>) tkVar.new AnonymousClass161(M()), (tk.AnonymousClass161) 0)).intValue() == 1;
    }

    private String[] al() {
        Rect rectQ = this.f31949k.q();
        Point[] pointArr = {new Point(rectQ.centerX(), rectQ.centerY()), new Point(rectQ.left, rectQ.top), new Point(rectQ.left, rectQ.bottom), new Point(rectQ.right, rectQ.top), new Point(rectQ.right, rectQ.bottom)};
        HashSet hashSet = new HashSet();
        for (int i16 = 0; i16 < 5; i16++) {
            Point point = pointArr[i16];
            String strA = a(new GeoPoint(point.y, point.x));
            if (!hr.a(strA)) {
                hashSet.add(strA);
            }
        }
        return (String[]) hashSet.toArray(new String[0]);
    }

    private void am() {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            tkVar.l();
            this.f31957s = true;
        }
    }

    private void an() {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            tkVar.m();
            this.f31957s = false;
        }
    }

    private boolean ao() {
        return this.f31957s;
    }

    private boolean ap() {
        return this.f31937ab;
    }

    private void aq() {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            tkVar.a(tkVar.new AnonymousClass120());
        }
    }

    private void ar() {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            tkVar.a(tkVar.new AnonymousClass121());
        }
    }

    private void as() {
        this.f31960v.a();
    }

    private void at() {
        this.f31963y = true;
    }

    private boolean au() {
        return ((double) this.f31949k.i()) > 1.0E-10d;
    }

    private String[] av() {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            return (String[]) tkVar.a(tkVar.new AnonymousClass164(), (tk.AnonymousClass164) null);
        }
        return null;
    }

    private void aw() {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            tkVar.a(tkVar.new AnonymousClass102());
        }
    }

    private String ax() {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            return (String) tkVar.a(tkVar.new AnonymousClass167(), (tk.AnonymousClass167) null);
        }
        return null;
    }

    private Rect ay() {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            return (Rect) tkVar.a(tkVar.new AnonymousClass166(), (tk.AnonymousClass166) null);
        }
        return null;
    }

    @Deprecated
    private boolean az() {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            return tkVar.v();
        }
        return false;
    }

    public static /* synthetic */ boolean e(ne neVar) {
        neVar.f31963y = true;
        return true;
    }

    private void l(boolean z16) {
        this.f31947i.i(z16);
    }

    private void m(boolean z16) {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            tkVar.a(tkVar.new AnonymousClass141(z16));
        }
    }

    private void n(boolean z16) {
        tk tkVar = this.f31947i;
        if (0 != tkVar.f33082e) {
            tkVar.a(tkVar.new AnonymousClass178(z16));
        }
    }

    private void o(boolean z16) {
        if (this.f31947i != null) {
            LogUtil.b(kx.f31644g, "setLandMarkEnabled:".concat(String.valueOf(z16)));
            this.f31947i.c(z16);
        }
    }

    private void p(boolean z16) {
        tk tkVar = this.f31947i;
        if (tkVar == null || tkVar.f33082e == 0) {
            return;
        }
        tkVar.a(tkVar.new AnonymousClass171(z16));
    }

    @Deprecated
    private void q(boolean z16) {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            tkVar.j(z16);
        }
    }

    private void r(boolean z16) {
        ad adVar = this.f31949k;
        adVar.G = z16;
        adVar.f30267z.i().b(adVar.G);
    }

    private void s(boolean z16) {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            tkVar.b(z16);
        }
        this.f31963y = true;
    }

    @Override // com.tencent.mapsdk.internal.bn
    public final Map<Class<? extends TencentMapComponent.Component>, Class<? extends TencentMapComponent.Component>> A() {
        HashMap map = new HashMap();
        map.put(ee.class, si.class);
        map.put(cd.class, rk.class);
        return map;
    }

    @Override // com.tencent.mapsdk.internal.bn
    public final String G() {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            return (String) tkVar.a((CallbackRunnable<tk.AnonymousClass47>) tkVar.new AnonymousClass47(), (tk.AnonymousClass47) "");
        }
        return null;
    }

    @Override // com.tencent.mapsdk.internal.bn
    public final String H() {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            return (String) tkVar.a((CallbackRunnable<tk.AnonymousClass48>) tkVar.new AnonymousClass48(), (tk.AnonymousClass48) "");
        }
        return null;
    }

    @Override // com.tencent.mapsdk.internal.bn
    public final bs J() {
        return this.f31947i;
    }

    public final void K() {
        rw rwVar;
        if (!this.f31958t || (rwVar = this.f31950l) == null) {
            return;
        }
        rwVar.a();
    }

    public final void L() {
        aa.a aVar;
        File[] fileArrListFiles;
        Map<Integer, qz> map;
        re reVar = this.K;
        if (reVar != null && (map = reVar.f32587g) != null && !map.isEmpty()) {
            for (qz qzVar : (qz[]) reVar.f32587g.values().toArray(new qz[reVar.f32587g.keySet().size()])) {
                qzVar.remove();
            }
        }
        Context context = getContext();
        if (context != null) {
            File file = new File(mz.a(context, (TencentMapOptions) null).b().getPath() + "/tile/");
            if (file.exists() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length != 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                for (File file2 : fileArrListFiles) {
                    if (jCurrentTimeMillis - file2.lastModified() > TimeUnit.DAYS.toMillis(7L)) {
                        ks.b(file2);
                    }
                }
            }
        }
        a((ox) null);
        this.f31935J = null;
        this.f31949k.b(this);
        this.L.clear();
        d dVar = this.C;
        if (dVar != null) {
            ne.this.b(dVar);
        }
        aa aaVar = this.f31949k.f30256o;
        if (aaVar != null && (aVar = aaVar.f30194d) != null) {
            aVar.destroy();
        }
        this.f31964z = true;
        sa saVar = this.D;
        if (saVar != null) {
            saVar.f32742h = true;
            saVar.f32740f = false;
            saVar.f32743i.sendEmptyMessage(130819);
        }
        bi biVar = this.f31951m;
        if (biVar != null) {
            biVar.b();
        }
        rw rwVar = this.f31950l;
        if (rwVar != null) {
            rwVar.b();
        }
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            lw lwVar = tkVar.f33084g;
            if (lwVar != null) {
                lwVar.b(tkVar.f33085h);
                tkVar.f33084g.a();
            }
            if (tkVar.f33082e != 0) {
                long j16 = tkVar.f33082e;
                synchronized (tkVar.f33090m) {
                    tkVar.f33082e = 0L;
                    tkVar.f33081d.nativeDestroyEngine(j16);
                }
            }
            tkVar.f33087j = null;
            tkVar.f33081d.destory();
        }
    }

    public final String M() {
        return a(this.f31949k.A.f33836m);
    }

    public final int[] N() {
        int iMax = this.f30437b.getMapUserSetting().getMinScaleLevel() != -1 ? Math.max(3, this.f30437b.getMapUserSetting().getMinScaleLevel()) : 3;
        int maxScaleLevel = this.f30437b.getMapUserSetting().getMaxScaleLevel();
        int iMin = 22;
        if (maxScaleLevel == -1) {
            az azVar = this.f31953o;
            if (azVar == null || !azVar.C()) {
                az azVar2 = this.f31953o;
                if (azVar2 == null || !azVar2.s().f30216f) {
                    iMin = 20;
                }
            } else {
                iMin = 19;
            }
        } else {
            iMin = Math.min(maxScaleLevel, 22);
        }
        e(iMax);
        return new int[]{iMin, iMax};
    }

    public final bn O() {
        az azVar = this.f31953o;
        if (azVar == null) {
            return null;
        }
        return azVar.getMapContext();
    }

    @Deprecated
    public final boolean P() {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            return tkVar.h();
        }
        return false;
    }

    public final ArrayList<MapPoi> Q() {
        tk tkVar = this.f31947i;
        if (tkVar == null) {
            return null;
        }
        return tkVar.x();
    }

    public final boolean R() {
        tk tkVar = this.f31947i;
        if (tkVar == null) {
            return false;
        }
        return ((Boolean) tkVar.a((CallbackRunnable<tk.AnonymousClass53>) tkVar.new AnonymousClass53(1), (tk.AnonymousClass53) Boolean.FALSE)).booleanValue();
    }

    @Override // com.tencent.mapsdk.internal.fo
    public final void d_() {
    }

    @Override // com.tencent.mapsdk.internal.bd
    public final ey f() {
        return this.f31954p;
    }

    @Override // com.tencent.mapsdk.internal.bd
    public final VisualSettings g() {
        return this.f31955q;
    }

    @Override // com.tencent.mapsdk.internal.bd
    public final v h() {
        return this.f31961w;
    }

    @Override // com.tencent.mapsdk.internal.bd
    public final tk i() {
        return this.f31947i;
    }

    @Override // com.tencent.mapsdk.internal.bd
    public final Rect j() {
        return this.f31956r;
    }

    @Override // com.tencent.mapsdk.internal.bd
    public final float k() {
        if (getContext() == null) {
            return 1.0f;
        }
        return hs.a(getContext());
    }

    @Override // com.tencent.mapsdk.internal.bd
    public final TencentMap.OnMarkerDragListener t() {
        return this.f31953o.T();
    }

    public final String toString() {
        v vVar = this.f31961w;
        return vVar != null ? vVar.toString() : "";
    }

    @Override // com.tencent.mapsdk.internal.bd
    public final TencentMap.OnMapPoiClickListener u() {
        return this.f31953o.y();
    }

    @Override // com.tencent.mapsdk.internal.bd
    public final TencentMap.OnMapClickListener v() {
        return this.f31953o.W();
    }

    private void b(GL10 gl10) {
        if (this.W.size() == 0) {
            return;
        }
        boolean z16 = true;
        while (z16) {
            a aVarPoll = this.W.poll();
            if (aVarPoll != null) {
                try {
                    aVarPoll.a(gl10);
                } catch (Exception unused) {
                }
            } else {
                z16 = false;
            }
        }
    }

    private void d(int i16, int i17) {
        Rect rect = this.f31956r;
        if (rect != null) {
            rect.set(0, 0, i16, i17);
        }
    }

    private boolean g(int i16) {
        CustomRender customRender;
        if (i16 != b.AboveToplayer.f31973g || (customRender = this.I) == null) {
            return false;
        }
        customRender.onDrawFrame();
        return true;
    }

    private void h(int i16) {
        tk tkVar = this.f31947i;
        if (tkVar == null) {
            return;
        }
        tkVar.a(tkVar.new AnonymousClass111(i16));
    }

    private void i(int i16) {
        ng ngVarA;
        bi biVar = this.f31951m;
        if (biVar == null || (ngVarA = biVar.a((Class<ng>) oc.class, i16)) == null) {
            return;
        }
        ngVarA.remove();
    }

    private void j(int i16) {
        tk tkVar = this.f31947i;
        tkVar.a(tkVar.new AnonymousClass63(i16));
    }

    private void l(int i16) {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            tkVar.a(tkVar.new AnonymousClass162(i16));
        }
    }

    private void t(boolean z16) {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            tkVar.a(tkVar.new AnonymousClass45(z16));
        }
    }

    private void u(boolean z16) {
        ad adVar = this.f31949k;
        if (adVar != null) {
            adVar.L = z16;
        }
    }

    private void v(boolean z16) {
        ad adVar = this.f31949k;
        if (adVar != null) {
            adVar.M = z16;
        }
    }

    public final boolean a(Context context, ol olVar, lu luVar, oo ooVar) {
        TrafficStyle trafficStyle;
        this.f31962x = olVar;
        oq oqVarC = olVar.c();
        this.X = oqVarC;
        om omVarE = olVar.e();
        this.A = omVarE;
        this.f31959u = new w(context, this, oqVarC, omVarE);
        if (this.f31950l == null) {
            rw rwVar = new rw(this, luVar);
            this.f31950l = rwVar;
            az azVar = this.f31953o;
            if (azVar != null) {
                azVar.a(rwVar);
            }
        }
        boolean zA = a(context, ooVar);
        if (zA) {
            TencentMapOptions tencentMapOptions = this.f30437b;
            if (tencentMapOptions != null && (trafficStyle = tencentMapOptions.getTrafficStyle()) != null) {
                this.f31947i.a(trafficStyle);
            }
            tk tkVar = this.f31947i;
            if (0 != tkVar.f33082e) {
                tkVar.a(tkVar.new AnonymousClass146());
            }
            this.f31947i.g(true);
            this.f31947i.h(true);
            this.f31947i.c(20);
            this.f31947i.d(3);
            this.f31949k.a(this);
            int i16 = this.S;
            b(i16, i16);
        }
        return zA;
    }

    @Override // com.tencent.mapsdk.internal.bd
    public final ad c() {
        return this.f31949k;
    }

    @Override // com.tencent.mapsdk.internal.bd
    public final bi e() {
        return this.f31951m;
    }

    public final void f(boolean z16) {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            tkVar.g(z16);
        }
    }

    private void c(int i16, int i17) {
        if (this.f31947i == null) {
            return;
        }
        this.f31963y = true;
        this.f31956r.set(0, 0, i16, i17);
        a(0, 0, i16, i17, false);
        this.f31949k.n();
    }

    private void e(int i16, int i17) {
        tk tkVar = this.f31947i;
        if (tkVar == null) {
            return;
        }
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

    private void k(int i16) {
        tk tkVar = this.f31947i;
        if (tkVar == null) {
            return;
        }
        tkVar.a(tkVar.new AnonymousClass172(i16));
    }

    private void m(int i16) {
        tk tkVar = this.f31947i;
        if (tkVar == null || 0 == tkVar.f33082e) {
            return;
        }
        tkVar.a(tkVar.new AnonymousClass177(i16));
    }

    private void q(int i16) {
        tk tkVar = this.f31947i;
        tkVar.a(tkVar.new AnonymousClass160(i16));
    }

    private boolean d(String str) {
        tk tkVar = this.f31947i;
        if (tkVar == null) {
            return false;
        }
        return ((Boolean) tkVar.a((CallbackRunnable<tk.AnonymousClass115>) tkVar.new AnonymousClass115(str), (tk.AnonymousClass115) Boolean.FALSE)).booleanValue();
    }

    private void f(int i16, int i17) {
        this.H = i16;
        this.G = i17;
    }

    private void h(int i16, int i17) {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            tkVar.a(tkVar.new AnonymousClass29(i16, i17));
        }
    }

    @Deprecated
    private void n(int i16) {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            tkVar.f(i16);
            this.f31963y = true;
        }
    }

    @Deprecated
    private void o(int i16) {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            tkVar.g(i16);
        }
    }

    private static boolean p(int i16) {
        return v.b(i16);
    }

    public final void j(boolean z16) {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            tkVar.l(z16);
        }
    }

    @Override // com.tencent.mapsdk.internal.bd
    public final Object l() {
        return this.f30437b.getExtSurface();
    }

    @Override // com.tencent.mapsdk.internal.bd
    public final boolean r() {
        return this.f30437b.isMSAA();
    }

    @Override // com.tencent.mapsdk.internal.bd
    public final TencentMap.OnMarkerCollisionStatusListener s() {
        return this.f31953o.S();
    }

    public class c {

        /* renamed from: b */
        private List<fi> f31975b = new CopyOnWriteArrayList();

        public c() {
        }

        private Language a() {
            if (ne.this.f31947i == null) {
                return Language.zh;
            }
            tk tkVar = ne.this.f31947i;
            return Language.wrap(tkVar.f33081d.nativeGetLanguage(tkVar.f33082e));
        }

        private void b(Language language) {
            if (ne.this.f31947i != null) {
                tk tkVar = ne.this.f31947i;
                int languageType = language.getLanguageType();
                if (tkVar.f33082e != 0) {
                    tkVar.f33081d.nativeSetLanguage(tkVar.f33082e, languageType);
                }
                ne.e(ne.this);
                ne.this.f31963y = true;
                a(language);
            }
        }

        public final void a(fi fiVar) {
            if (fiVar == null) {
                return;
            }
            synchronized (this.f31975b) {
                if (!this.f31975b.contains(fiVar)) {
                    this.f31975b.add(fiVar);
                }
            }
        }

        public final void b(fi fiVar) {
            if (fiVar == null) {
                return;
            }
            this.f31975b.remove(fiVar);
        }

        public final synchronized void a(Language language) {
            for (fi fiVar : this.f31975b) {
                if (fiVar != null) {
                    fiVar.a(language);
                }
            }
        }
    }

    private void b(rt rtVar) {
        List<rt> list;
        rw rwVar = this.f31950l;
        if (rwVar == null || rtVar == null || (list = rwVar.f32719b.f32709a) == null) {
            return;
        }
        list.remove(rtVar);
    }

    public final void e(boolean z16) {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            tkVar.f(z16);
        }
    }

    public final void g(boolean z16) {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            tkVar.h(z16);
        }
    }

    public final void k(boolean z16) {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            tkVar.a(tkVar.new AnonymousClass44(z16));
        }
    }

    @Override // com.tencent.mapsdk.internal.bd
    public final float p() {
        return this.f30437b.getMapFrameRate();
    }

    @Override // com.tencent.mapsdk.internal.bd
    public final boolean q() {
        return this.f30437b.isOpaque();
    }

    private void f(String str) {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            tkVar.a(tkVar.new AnonymousClass36(str));
        }
    }

    public final void d(boolean z16) {
        if (this.f31947i != null) {
            LogUtil.b(kx.f31644g, "setIndoorEnabled:".concat(String.valueOf(z16)));
            this.f31947i.d(z16);
        }
    }

    public final void h(boolean z16) {
        tk tkVar = this.f31947i;
        if (tkVar == null) {
            return;
        }
        tkVar.k(z16);
    }

    public final void i(boolean z16) {
        if (this.D == null) {
            this.D = new sa(this);
        }
        sa saVar = this.D;
        saVar.f32740f = z16;
        if (z16) {
            saVar.f32743i.sendEmptyMessage(130817);
        } else {
            saVar.f32743i.sendEmptyMessage(130819);
        }
    }

    @Override // com.tencent.mapsdk.internal.bd
    public final int m() {
        return this.f30437b.getExtSurfaceWidth();
    }

    @Override // com.tencent.mapsdk.internal.bn, com.tencent.mapsdk.internal.bd
    public final boolean o() {
        return v.b(this.f31949k.m());
    }

    @Deprecated
    private void g(int i16, int i17) {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            tkVar.b(i16, i17);
        }
    }

    public final void e(int i16) {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            tkVar.d(i16);
        }
        v vVar = this.f31961w;
        if (vVar != null) {
            vVar.e(i16);
        }
    }

    @Override // com.tencent.mapsdk.internal.bd
    public final int n() {
        return this.f30437b.getExtSurfaceHeight();
    }

    private int c(fw fwVar) {
        if (this.f31951m == null || fwVar.f30931u == null) {
            return -1;
        }
        oc ocVar = (oc) this.f31951m.a((bi) b(fwVar));
        if (ocVar != null) {
            return ocVar.b();
        }
        return -1;
    }

    private void h(String str) {
        om omVar = this.A;
        if (omVar == null) {
            return;
        }
        omVar.a(str);
    }

    public final void f(int i16) {
        ad adVar = this.f31949k;
        if (adVar != null) {
            adVar.b(i16);
        }
        if (i16 == 8) {
            a(e.NIGHT);
        } else {
            a(e.DAY);
        }
    }

    private int g(String str) {
        tk tkVar = this.f31947i;
        if (tkVar == null) {
            return -1;
        }
        return ((Integer) tkVar.a((CallbackRunnable<tk.AnonymousClass50>) tkVar.new AnonymousClass50(str), (tk.AnonymousClass50) (-1))).intValue();
    }

    public final void b(PolygonInfo polygonInfo) {
        tk tkVar = this.f31947i;
        if (tkVar == null || polygonInfo == null) {
            return;
        }
        tkVar.a(tkVar.new AnonymousClass101(polygonInfo));
    }

    public final void d(int i16) {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            tkVar.c(i16);
        }
        v vVar = this.f31961w;
        if (vVar != null) {
            vVar.d(i16);
        }
    }

    public static oe b(fw fwVar) {
        oe oeVar = new oe(fwVar.f30931u, fwVar.f30912b);
        if (!TextUtils.isEmpty(fwVar.f30918h)) {
            SubMarkerInfo subMarkerInfo = new SubMarkerInfo();
            subMarkerInfo.iconName(fwVar.f30918h);
            subMarkerInfo.iconWidth(fwVar.f30919i);
            subMarkerInfo.iconHeight(fwVar.f30920j);
            subMarkerInfo.avoidAnnotation(true);
            subMarkerInfo.avoidOtherMarker(true);
            oeVar.subMarkerInfo(subMarkerInfo);
        }
        oeVar.iconWidth(fwVar.f30913c);
        oeVar.iconHeight(fwVar.f30914d);
        oeVar.avoidAnnotation(true);
        oeVar.avoidOtherMarker(true);
        float f16 = fwVar.f30917g;
        oeVar.scale(f16, f16);
        oeVar.priority(fwVar.f30928r);
        oeVar.displayLevel(2);
        oeVar.minScaleLevel(fwVar.f30929s);
        oeVar.maxScaleLevel(fwVar.f30930t);
        return oeVar;
    }

    private void e(String str) {
        tk tkVar = this.f31947i;
        if (tkVar == null || 0 == tkVar.f33082e) {
            return;
        }
        tkVar.a(tkVar.new AnonymousClass154(str));
    }

    public final void c(boolean z16) {
        this.f31936aa = z16;
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            tkVar.a(tkVar.new AnonymousClass141(z16));
        }
    }

    public final void c(int i16) {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            tkVar.b(i16);
        }
    }

    public final void c(String str) {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            tkVar.b(str);
        }
    }

    private void a(e eVar) {
        String str = "skybox_" + eVar.name().toLowerCase(Locale.ROOT) + ".png";
        tk tkVar = this.f31947i;
        if (tkVar.f33082e == 0 || tkVar.f33087j == null) {
            return;
        }
        tkVar.f33081d.nativeSetSkyBoxTexture(tkVar.f33082e, str);
    }

    private boolean a(Context context, oo ooVar) {
        String strC = this.X.c();
        String strA = this.X.a();
        String strB = this.X.b();
        try {
            if (!this.f31962x.a()) {
                strC = this.X.d();
            }
            String str = strC;
            LogUtil.b(kx.f31644g, "newEngine config:".concat(String.valueOf(str)));
            this.f31959u.a();
            return this.f31947i.a(context, ooVar, this.f31959u, str, strA, strB);
        } finally {
            this.f31959u.b();
        }
    }

    public final void b(String str) {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            this.f31946ak = str;
            if (tkVar.f33082e != 0) {
                tkVar.a(tkVar.new AnonymousClass42(str));
            }
        }
    }

    private static Point[] b(Rect rect) {
        return new Point[]{new Point(rect.centerX(), rect.centerY()), new Point(rect.left, rect.top), new Point(rect.left, rect.bottom), new Point(rect.right, rect.top), new Point(rect.right, rect.bottom)};
    }

    public final void a(oq oqVar) {
        if (oqVar == null) {
            return;
        }
        this.X = oqVar;
        if (this.f31947i != null) {
            String strC = oqVar.c();
            String strA = this.X.a();
            String strB = this.X.b();
            LogUtil.b(kx.f31644g, "resetMapPath config:".concat(String.valueOf(strC)));
            if (hr.a(strB) || hr.a(strA)) {
                return;
            }
            try {
                this.f31959u.a();
                tk tkVar = this.f31947i;
                tkVar.a(tkVar.new AnonymousClass37(strC, strA, strB));
            } finally {
                this.f31959u.b();
            }
        }
    }

    public final void b(boolean z16) {
        if (this.f31937ab == z16) {
            return;
        }
        this.f31937ab = z16;
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            tkVar.a(z16);
        }
    }

    private void b(List<IndoorCellInfo> list) {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            tkVar.a(tkVar.new AnonymousClass100(list));
        }
    }

    private String b(GeoPoint geoPoint) {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            return (String) tkVar.a(tkVar.new AnonymousClass168(geoPoint), (tk.AnonymousClass168) null);
        }
        return null;
    }

    public final void b(int i16) {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            tkVar.a(i16);
        }
    }

    @Deprecated
    private void b(int i16, int i17, int i18) {
        tk tkVar = this.f31947i;
        if (tkVar == null) {
            return;
        }
        tkVar.a(i16, i17, i18);
    }

    public final void a(a aVar) {
        try {
            this.W.put(aVar);
        } catch (InterruptedException e16) {
            LogUtil.b(e16.getMessage(), e16);
            Thread.currentThread().interrupt();
        }
    }

    public final void b(int i16, int i17) {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            tkVar.a(i16 + 50, i17 + 50);
        }
    }

    public final void b(oz ozVar) {
        if (this.L.isEmpty()) {
            return;
        }
        this.L.remove(ozVar);
    }

    private void a(Rect rect) {
        Rect rect2 = this.f31956r;
        if (rect2 == null || rect == null) {
            return;
        }
        this.F = rect;
        int iWidth = rect2.width();
        int iHeight = this.f31956r.height();
        int i16 = rect.left;
        int i17 = rect.bottom;
        a(i16, i17, (iWidth - rect.right) - i16, (iHeight - i17) - rect.top, true);
    }

    public final void b(fi fiVar) {
        if (this.B == null) {
            this.B = new c();
        }
        this.B.b(fiVar);
    }

    public final TappedElement b(float f16, float f17) {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            return tkVar.a(f16, f17);
        }
        return null;
    }

    private void b(fb fbVar) {
        az azVar = this.f31953o;
        if (azVar != null) {
            azVar.b(fbVar);
        }
    }

    @Override // com.tencent.mapsdk.internal.v.a
    public final boolean b() {
        TencentMapOptions.MapUserSetting mapUserSetting = this.f30437b.getMapUserSetting();
        int pendingMaxScaleLevel = mapUserSetting.getPendingMaxScaleLevel();
        if (pendingMaxScaleLevel != mapUserSetting.getMaxScaleLevel() && this.f31961w.f33825b.f33860m < pendingMaxScaleLevel) {
            mapUserSetting.setMaxZoomLevel(pendingMaxScaleLevel);
            d(pendingMaxScaleLevel);
        }
        int pendingMinScaleLevel = mapUserSetting.getPendingMinScaleLevel();
        if (pendingMinScaleLevel == mapUserSetting.getMinScaleLevel()) {
            return false;
        }
        if (this.f31961w.f33825b.f33860m <= pendingMinScaleLevel) {
            return true;
        }
        mapUserSetting.setMinZoomLevel(pendingMinScaleLevel);
        e(pendingMinScaleLevel);
        return false;
    }

    public final void a(int i16, int i17, int i18, int i19, boolean z16) {
        this.f31947i.a(i16, i17, i18, i19);
        LogUtil.a(this.N).c(la.a.f31705h, "setViewport, leftBomX: " + i16 + ", leftBomY: " + i17 + ", visibleWidth: " + i18 + ", visibleHeight: " + i19);
        this.f31938ac = i18;
        this.f31939ad = i19;
        if (z16) {
            a(this.f31940ae, this.f31941af, this.f31942ag);
        }
    }

    public final void a(float f16, float f17, boolean z16) {
        this.f31940ae = f16;
        this.f31941af = f17;
        double dWidth = f16;
        double dHeight = f17;
        if (this.f31956r != null) {
            if (this.f31939ad > 0) {
                dHeight = 0.5d - (((0.5d - dHeight) * r2.height()) / this.f31939ad);
            }
            if (this.f31938ac > 0) {
                dWidth = 0.5d - (((0.5d - dWidth) * this.f31956r.width()) / this.f31938ac);
            }
        }
        this.f31947i.a((float) dWidth, (float) dHeight, z16);
    }

    public final boolean a(GL10 gl10) {
        int i16;
        if (this.f31947i == null) {
            return false;
        }
        Collection<nh<?>> collectionValues = this.f31951m.f30403e.values();
        if (!collectionValues.isEmpty()) {
            Iterator<nh<?>> it = collectionValues.iterator();
            while (it.hasNext()) {
                it.next().d();
            }
        }
        this.f31949k.f30256o.g();
        if (this.W.size() != 0) {
            boolean z16 = true;
            while (z16) {
                a aVarPoll = this.W.poll();
                if (aVarPoll != null) {
                    try {
                        aVarPoll.a(gl10);
                    } catch (Exception unused) {
                    }
                } else {
                    z16 = false;
                }
            }
        }
        tk tkVar = this.f31947i;
        tkVar.a(tkVar.new AnonymousClass9());
        tk tkVar2 = this.f31947i;
        tk.AnonymousClass10 anonymousClass10 = tkVar2.new AnonymousClass10();
        Boolean bool = Boolean.FALSE;
        boolean z17 = ((Boolean) tkVar2.a((CallbackRunnable<tk.AnonymousClass10>) anonymousClass10, (tk.AnonymousClass10) bool)).booleanValue() || this.f31963y;
        if (z17) {
            g gVarC = this.f31960v.c();
            if (gVarC == null) {
                this.f31951m.f30401c.f30393j.a(gl10);
            } else if (this.f31960v != null && this.f31947i.h()) {
                this.f31960v.a(gl10, this.f31952n);
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            tk tkVar3 = this.f31947i;
            ((Boolean) tkVar3.a((CallbackRunnable<tk.AnonymousClass106>) tkVar3.new AnonymousClass106(), (tk.AnonymousClass106) bool)).booleanValue();
            this.f31963y = false;
            if (!this.f31953o.O()) {
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                Object objC = lb.c(la.f31697ab, "nativeTotalTime", this.N);
                long jLongValue = objC != null ? ((Long) objC).longValue() : 0L;
                lb.a(la.f31697ab, "nativeTime", Long.valueOf(jElapsedRealtime2), this.N);
                lb.a(la.f31697ab, "nativeTotalTime", Long.valueOf(jLongValue + jElapsedRealtime2), this.N);
                lb.d(la.f31697ab, this.N);
            }
            if (!this.f31960v.b() && gVarC != null) {
                if (!gVarC.c()) {
                    if (!this.f31947i.h() && (i16 = gVarC.f31989e) < 100) {
                        gVarC.f31989e = i16 + 1;
                    } else {
                        gVarC.f31989e = 0;
                        this.f31960v.a(gl10);
                    }
                } else {
                    gVarC.f31989e = 0;
                }
            }
        }
        nd ndVar = this.f31952n;
        if (ndVar != null) {
            ndVar.a();
        }
        return z17;
    }

    private void a(rt rtVar) {
        List<rt> list;
        rw rwVar = this.f31950l;
        if (rwVar == null || rtVar == null || (list = rwVar.f32719b.f32709a) == null) {
            return;
        }
        list.add(rtVar);
    }

    public final void a(boolean z16) {
        if (this.f31950l != null) {
            this.f31958t = z16;
            if (z16) {
                tk tkVar = this.f31947i;
                if (tkVar != null) {
                    tkVar.a(tkVar.new AnonymousClass120());
                }
                rw rwVar = this.f31950l;
                ne neVar = rwVar.f32718a;
                if (neVar != null) {
                    neVar.f31949k.a(rwVar);
                    try {
                        rwVar.f32719b.start();
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            }
            tk tkVar2 = this.f31947i;
            if (tkVar2 != null) {
                tkVar2.a(tkVar2.new AnonymousClass121());
            }
            this.f31950l.b();
        }
    }

    private void a(int[] iArr, int i16, boolean z16) {
        tk tkVar = this.f31947i;
        if (tkVar == null || iArr == null || i16 == 0) {
            return;
        }
        tkVar.a(tkVar.new AnonymousClass151(iArr, i16, z16));
    }

    private void a(int[] iArr, int i16) {
        tk tkVar = this.f31947i;
        if (tkVar == null || iArr == null || i16 == 0) {
            return;
        }
        tkVar.a(iArr, i16);
    }

    public final int a(PolygonInfo polygonInfo) {
        tk tkVar = this.f31947i;
        if (tkVar == null || polygonInfo == null) {
            return -1;
        }
        int i16 = 0;
        int iIntValue = ((Integer) tkVar.a((CallbackRunnable<tk.AnonymousClass57>) tkVar.new AnonymousClass57(polygonInfo), (tk.AnonymousClass57) 0)).intValue();
        if (this.Y == null) {
            this.Y = new ll<>();
        }
        if (this.Z == null) {
            this.Z = new ll<>();
        }
        this.Y.a(Integer.valueOf(iIntValue), Integer.valueOf(polygonInfo.borderLineId));
        ArrayList arrayList = new ArrayList();
        while (true) {
            int[] iArr = polygonInfo.holeLineIds;
            if (i16 < iArr.length) {
                arrayList.add(Integer.valueOf(iArr[i16]));
                i16++;
            } else {
                this.Z.a(Integer.valueOf(iIntValue), arrayList);
                return iIntValue;
            }
        }
    }

    private void a(int i16, boolean z16) {
        ll<Integer, Integer> llVar;
        if (this.f31947i == null || (llVar = this.Y) == null) {
            return;
        }
        Integer numA = llVar.a((ll<Integer, Integer>) Integer.valueOf(i16));
        int iIntValue = numA != null ? numA.intValue() : 0;
        ll<Integer, List<Integer>> llVar2 = this.Z;
        if (llVar2 != null) {
            List<Integer> listA = llVar2.a((ll<Integer, List<Integer>>) Integer.valueOf(i16));
            int[] iArr = new int[0];
            if (listA != null) {
                iArr = new int[listA.size()];
                for (int i17 = 0; i17 < listA.size(); i17++) {
                    iArr[i17] = listA.get(i17).intValue();
                }
            }
            tk tkVar = this.f31947i;
            tkVar.a(tkVar.new AnonymousClass107(i16, iIntValue, z16, iArr));
        }
    }

    public final void a(int i16) {
        ll<Integer, Integer> llVar;
        if (this.f31947i == null || (llVar = this.Y) == null) {
            return;
        }
        Integer numA = llVar.a((ll<Integer, Integer>) Integer.valueOf(i16));
        int iIntValue = numA != null ? numA.intValue() : 0;
        ll<Integer, List<Integer>> llVar2 = this.Z;
        if (llVar2 != null) {
            List<Integer> listA = llVar2.a((ll<Integer, List<Integer>>) Integer.valueOf(i16));
            int[] iArr = new int[0];
            if (listA != null) {
                iArr = new int[listA.size()];
                for (int i17 = 0; i17 < listA.size(); i17++) {
                    iArr[i17] = listA.get(i17).intValue();
                }
            }
            tk tkVar = this.f31947i;
            tkVar.a(tkVar.new AnonymousClass108(i16, iIntValue, iArr));
        }
    }

    private Circle a(CircleOptions circleOptions) {
        bh bhVar = this.M;
        if (bhVar == null) {
            return null;
        }
        return bhVar.a(circleOptions);
    }

    public final Polyline a(PolylineOptions polylineOptions) {
        bh bhVar = this.M;
        if (bhVar == null || polylineOptions == null) {
            return null;
        }
        return bhVar.a(polylineOptions);
    }

    private Marker a(MarkerOptions markerOptions) {
        bh bhVar = this.M;
        if (bhVar == null || markerOptions == null) {
            return null;
        }
        return bhVar.a(markerOptions);
    }

    private int a(int i16, int i17, int i18, int i19, int i26, float f16) {
        if (this.f31947i == null) {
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
        Rect rect = this.f31956r;
        if (rect != null) {
            maskLayer.width = rect.width();
            maskLayer.height = this.f31956r.height();
        }
        maskLayer.zIndex = f16;
        maskLayer.layer = i26;
        tk tkVar = this.f31947i;
        return ((Integer) tkVar.a((CallbackRunnable<tk.AnonymousClass109>) tkVar.new AnonymousClass109(maskLayer), (tk.AnonymousClass109) 0)).intValue();
    }

    private void a(List<MapRouteSection> list, List<GeoPoint> list2) {
        if (this.C == null) {
            this.C = new d();
        }
        d dVar = this.C;
        dVar.f31976a = list;
        dVar.f31977b = list2;
        ne.this.f31947i.a(list, list2);
    }

    private AnnocationTextResult a(AnnocationText annocationText) {
        tk tkVar = this.f31947i;
        return (AnnocationTextResult) tkVar.a(tkVar.new AnonymousClass33(annocationText), (tk.AnonymousClass33) null);
    }

    public final void a(fw fwVar) {
        ng<T> ngVarA;
        if (this.f31951m != null) {
            oe oeVarB = b(fwVar);
            bi biVar = this.f31951m;
            int i16 = fwVar.f30911a;
            nh<?> nhVar = biVar.f30403e.get(oeVarB.getClass());
            if (nhVar == null || (ngVarA = nhVar.a(i16)) == 0) {
                return;
            }
            ngVarA.a((ng<T>) oeVarB);
            nhVar.a(ngVarA);
        }
    }

    private List<Integer> a(Rect rect, int i16) {
        tk tkVar = this.f31947i;
        return (List) tkVar.a(tkVar.new AnonymousClass34(rect, i16), (tk.AnonymousClass34) null);
    }

    public final String a(GeoPoint geoPoint) {
        tk tkVar = this.f31947i;
        return tkVar == null ? "" : tkVar.a(geoPoint);
    }

    public final void a(String str) {
        tk tkVar = this.f31947i;
        if (tkVar == null || tkVar.f33082e == 0) {
            return;
        }
        tkVar.a(tkVar.new AnonymousClass41(str));
    }

    private void a(ez ezVar, int i16, int i17, fp fpVar) {
        Rect bound = ezVar.getBound(this.f31954p);
        if (bound == null || i16 <= 0 || i17 <= 0 || fpVar == null) {
            return;
        }
        this.f31960v.a(ezVar, bound, fpVar, i16, i17);
    }

    private void a(ez ezVar, Rect rect, int i16, int i17, fp fpVar) {
        if (ezVar == null || rect == null || i16 <= 0 || i17 <= 0 || fpVar == null) {
            return;
        }
        this.f31960v.a(ezVar, rect, fpVar, i16, i17);
    }

    private void a(Rect rect, int i16, int i17, fp fpVar) {
        if (rect == null || i16 <= 0 || i17 <= 0 || fpVar == null) {
            return;
        }
        this.f31960v.a(null, rect, fpVar, i16, i17);
    }

    private void a(List<LatLngBounds> list) {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            tkVar.a(list);
        }
    }

    private void a(int i16, int i17, int i18, int i19) {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            tkVar.a(tkVar.new AnonymousClass27(i17, i16, i18, i19));
        }
    }

    public final void a(GeoPoint geoPoint, float f16, float f17, boolean z16) {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            tkVar.a(geoPoint, f16, f17, z16);
        }
    }

    public final void a(boolean z16, boolean z17) {
        tk tkVar = this.f31947i;
        if (tkVar == null || 0 == tkVar.f33082e || tkVar.f33087j == null) {
            return;
        }
        tkVar.a(tkVar.new AnonymousClass144(false, z16, false, z17));
    }

    public final void a(float f16) {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            tkVar.a(f16);
        }
    }

    private void a(Rect rect, Rect rect2, boolean z16) {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            tkVar.a(rect, rect2, z16);
        }
    }

    public final void a(String[] strArr) {
        tk tkVar = this.f31947i;
        if (tkVar == null || tkVar.f33082e == 0) {
            return;
        }
        tkVar.a(tkVar.new AnonymousClass173(strArr));
    }

    public final int a(String str, float f16, float f17) {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            return tkVar.a(str, f16, f17);
        }
        return 0;
    }

    public final void a(String str, String str2, String str3, String str4, String str5) {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            tkVar.a(str, str2, str3, str4, str5);
        }
    }

    public final void a(float f16, int i16, LatLng latLng) {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            tkVar.a(f16, i16, latLng);
        }
    }

    private void a(GeoPoint geoPoint, RectF rectF, boolean z16) {
        ne neVar;
        Rect rect;
        if (rectF != null && (rect = this.F) != null) {
            rectF.left -= rect.left;
            rectF.top -= rect.top;
            rectF.right -= rect.right;
            rectF.bottom -= rect.bottom;
        }
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            int i16 = this.H;
            int i17 = this.G;
            if (0 == tkVar.f33082e || (neVar = tkVar.f33087j) == null) {
                return;
            }
            neVar.a(tkVar.new AnonymousClass6(rectF, geoPoint, i16, i17, z16));
        }
    }

    @Override // com.tencent.mapsdk.internal.v.a
    public final boolean a(float f16, float f17) {
        if (this.f31961w == null) {
            return false;
        }
        TencentMapOptions.MapUserSetting mapUserSetting = this.f30437b.getMapUserSetting();
        int pendingMaxScaleLevel = mapUserSetting.getPendingMaxScaleLevel();
        if (pendingMaxScaleLevel != mapUserSetting.getMaxScaleLevel()) {
            if (f17 <= v.b.a(pendingMaxScaleLevel)) {
                mapUserSetting.setMaxZoomLevel(pendingMaxScaleLevel);
                d(pendingMaxScaleLevel);
            }
            if (f16 > f17) {
                return true;
            }
        }
        int pendingMinScaleLevel = mapUserSetting.getPendingMinScaleLevel();
        if (pendingMinScaleLevel != mapUserSetting.getMinScaleLevel()) {
            if (f17 >= v.b.a(pendingMinScaleLevel)) {
                mapUserSetting.setMinZoomLevel(pendingMinScaleLevel);
                e(pendingMinScaleLevel);
            }
            if (f16 < f17) {
                return true;
            }
        }
        return false;
    }

    private void a(int i16, int i17, int i18) {
        tk tkVar = this.f31947i;
        if (tkVar == null || 0 == tkVar.f33082e || tkVar.f33087j == null) {
            return;
        }
        tkVar.a(tkVar.new AnonymousClass192(i16, i17, i18));
    }

    public final void a(ox oxVar) {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            tkVar.f33086i = oxVar;
        }
    }

    private void a(oy oyVar) {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            tkVar.f33081d.setMapCallbackGetGLContext(oyVar);
        }
    }

    public final void a(int i16, int i17) {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            tkVar.a(tkVar.new AnonymousClass28(i16, i17));
        }
    }

    private void a(int i16, float f16) {
        tk tkVar = this.f31947i;
        if (tkVar != null) {
            tkVar.a(i16, f16);
        }
    }

    private void a(Language language) {
        if (this.B == null) {
            this.B = new c();
        }
        c cVar = this.B;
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
    }

    public final void a(fi fiVar) {
        if (this.B == null) {
            this.B = new c();
        }
        this.B.a(fiVar);
    }

    public final void a(oz ozVar) {
        List<oz> list = this.L;
        if (list != null) {
            list.add(ozVar);
        }
    }

    private float a(double d16, GeoPoint geoPoint) {
        ey eyVar;
        if (geoPoint != null && this.f31961w != null && (eyVar = this.f31954p) != null) {
            double dMetersPerPixel = eyVar.metersPerPixel(geoPoint.getLatitudeE6() / 1000000.0d);
            if (dMetersPerPixel != 0.0d) {
                return (float) (d16 / dMetersPerPixel);
            }
        }
        return 0.0f;
    }

    private void a(CustomRender customRender) {
        this.I = customRender;
        this.f31963y = true;
    }

    private VectorHeatOverlay a(VectorHeatOverlayOptions vectorHeatOverlayOptions) {
        if (this.f31947i == null) {
            return null;
        }
        hg hgVar = this.f30440e;
        if (hgVar != null) {
            hgVar.h().a();
        }
        return (VectorHeatOverlay) this.f31951m.a((bi) new nl(vectorHeatOverlayOptions));
    }

    public final <V extends VectorOverlay> V a(VectorOverlayProvider vectorOverlayProvider) {
        if (this.f31947i == null) {
            return null;
        }
        if (vectorOverlayProvider instanceof AggregationOverlayProvider) {
            hg hgVar = this.f30440e;
            if (hgVar != null) {
                hgVar.h().a();
            }
            return (nk) this.f31951m.a((bi) new nl((AggregationOverlayProvider) vectorOverlayProvider));
        }
        if (vectorOverlayProvider instanceof GradientVectorOverlayProvider) {
            hg hgVar2 = this.f30440e;
            if (hgVar2 != null) {
                hgVar2.i().f31131a++;
            }
            return (nw) this.f31951m.a((bi) new ny((GradientVectorOverlayProvider) vectorOverlayProvider));
        }
        if (vectorOverlayProvider instanceof ArcLineOverlayProvider) {
            hg hgVar3 = this.f30440e;
            if (hgVar3 != null) {
                hgVar3.j().f31116a++;
            }
            return (nn) this.f31951m.a((bi) new np((ArcLineOverlayProvider) vectorOverlayProvider));
        }
        if (vectorOverlayProvider instanceof DotScatterPlotOverlayProvider) {
            hg hgVar4 = this.f30440e;
            if (hgVar4 != null) {
                hgVar4.k().f31128a++;
            }
            return (of) this.f31951m.a((bi) new oh(this.f31947i.A(), (DotScatterPlotOverlayProvider) vectorOverlayProvider));
        }
        if (vectorOverlayProvider instanceof BitmapScatterPlotOverlayProvider) {
            hg hgVar5 = this.f30440e;
            if (hgVar5 != null) {
                hgVar5.l().f31123a++;
            }
            return (of) this.f31951m.a((bi) new oh(this.f31947i.A(), (BitmapScatterPlotOverlayProvider) vectorOverlayProvider));
        }
        if (vectorOverlayProvider instanceof TrailOverlayProvider) {
            hg hgVar6 = this.f30440e;
            if (hgVar6 != null) {
                hgVar6.m().f31205a++;
            }
            return (oi) this.f31951m.a((bi) new ok((TrailOverlayProvider) vectorOverlayProvider));
        }
        if (!(vectorOverlayProvider instanceof GLModelOverlayProvider)) {
            return null;
        }
        hg hgVar7 = this.f30440e;
        if (hgVar7 != null) {
            hgVar7.n().f31129a++;
        }
        return (ns) this.f31951m.a((bi) new nr((GLModelOverlayProvider) vectorOverlayProvider));
    }

    private void a(VectorOverlay vectorOverlay, VectorOverlayProvider vectorOverlayProvider) {
        if (this.f31947i == null) {
            return;
        }
        if (vectorOverlayProvider instanceof AggregationOverlayProvider) {
            nk nkVar = (nk) this.f31951m.a(nk.class, ((nk) vectorOverlay).b());
            if (nkVar != null) {
                nkVar.a((nk) new nl((AggregationOverlayProvider) vectorOverlayProvider));
                return;
            } else {
                a(vectorOverlayProvider);
                return;
            }
        }
        if (vectorOverlayProvider instanceof GradientVectorOverlayProvider) {
            nw nwVar = (nw) this.f31951m.a(nw.class, ((nw) vectorOverlay).b());
            if (nwVar != null) {
                nwVar.a((nw) new ny((GradientVectorOverlayProvider) vectorOverlayProvider));
                return;
            } else {
                a(vectorOverlayProvider);
                return;
            }
        }
        if (vectorOverlayProvider instanceof ArcLineOverlayProvider) {
            nn nnVar = (nn) this.f31951m.a(nn.class, ((nn) vectorOverlay).b());
            if (nnVar != null) {
                nnVar.a((nn) new np((ArcLineOverlayProvider) vectorOverlayProvider));
                return;
            } else {
                a(vectorOverlayProvider);
                return;
            }
        }
        if (vectorOverlayProvider instanceof DotScatterPlotOverlayProvider) {
            of ofVar = (of) this.f31951m.a(of.class, ((of) vectorOverlay).b());
            if (ofVar != null) {
                ofVar.a((of) new oh(this.f31947i.A(), (DotScatterPlotOverlayProvider) vectorOverlayProvider));
                return;
            } else {
                a(vectorOverlayProvider);
                return;
            }
        }
        if (vectorOverlayProvider instanceof BitmapScatterPlotOverlayProvider) {
            of ofVar2 = (of) this.f31951m.a(of.class, ((of) vectorOverlay).b());
            if (ofVar2 != null) {
                ofVar2.a((of) new oh(this.f31947i.A(), (BitmapScatterPlotOverlayProvider) vectorOverlayProvider));
                return;
            } else {
                a(vectorOverlayProvider);
                return;
            }
        }
        if (vectorOverlayProvider instanceof TrailOverlayProvider) {
            oi oiVar = (oi) this.f31951m.a(oi.class, ((oi) vectorOverlay).b());
            if (oiVar != null) {
                oiVar.a((oi) new ok((TrailOverlayProvider) vectorOverlayProvider));
                return;
            } else {
                a(vectorOverlayProvider);
                return;
            }
        }
        if (vectorOverlayProvider instanceof GLModelOverlayProvider) {
            ns nsVar = (ns) this.f31951m.a(ns.class, ((ns) vectorOverlay).b());
            if (nsVar != null) {
                nsVar.a((ns) new nr((GLModelOverlayProvider) vectorOverlayProvider));
            } else {
                a(vectorOverlayProvider);
            }
        }
    }

    private GroundOverlay a(GroundOverlayOptions groundOverlayOptions) {
        if (this.f31947i == null) {
            return null;
        }
        hg hgVar = this.f30440e;
        if (hgVar != null) {
            hgVar.o().f31130a++;
        }
        return (GroundOverlay) this.f31951m.a((bi) new nv(this.f31947i.A(), groundOverlayOptions));
    }

    private IntersectionOverlay a(IntersectionOverlayOptions intersectionOverlayOptions) {
        if (this.f31947i == null) {
            return null;
        }
        return (IntersectionOverlay) this.f31951m.a((bi) new ob(intersectionOverlayOptions));
    }

    private void a(OverSeaTileProvider overSeaTileProvider) {
        az azVar = this.f31953o;
        if (azVar == null) {
            return;
        }
        azVar.a(overSeaTileProvider);
    }

    private void a(TrafficStyle trafficStyle) {
        tk tkVar = this.f31947i;
        if (tkVar == null) {
            return;
        }
        tkVar.a(trafficStyle);
    }

    private void a(fb fbVar) {
        az azVar = this.f31953o;
        if (azVar != null) {
            azVar.a(fbVar);
        }
    }

    public final void a(String str, String str2) {
        tk tkVar = this.f31947i;
        if (tkVar == null) {
            return;
        }
        tkVar.a(str, str2);
    }

    public final void a(LatLngBounds latLngBounds, int i16) {
        if (this.f31947i == null) {
            return;
        }
        if (latLngBounds != null && !latLngBounds.isEmptySpan()) {
            this.f31947i.a(new double[]{latLngBounds.getLonWest(), latLngBounds.getLatSouth(), latLngBounds.getLonEast(), latLngBounds.getLatNorth()}, new double[]{0.0d, 0.0d, this.f31938ac, this.f31939ad}, i16);
        } else {
            this.f31947i.a((double[]) null, (double[]) null, 0);
        }
    }

    private void a(pb pbVar) {
        this.f31935J = pbVar;
    }

    private void a(TencentMap.OnVectorOverlayClickListener onVectorOverlayClickListener) {
        this.O = onVectorOverlayClickListener;
    }

    private boolean a(float f16, float f17, fb fbVar) {
        tk tkVar;
        if (this.P == null) {
            nh<?> nhVar = this.f31951m.f30403e.get(nr.class);
            if ((nhVar != null ? nhVar.f() : false) && (tkVar = this.f31947i) != null) {
                tkVar.f33081d.scheduleClickOnNextRender(tkVar.f33082e, f16, f17);
                this.P = fbVar;
                return true;
            }
        }
        this.P = null;
        return false;
    }

    @Override // com.tencent.mapsdk.internal.v.a
    public final boolean a() {
        TencentMapOptions.MapUserSetting mapUserSetting = this.f30437b.getMapUserSetting();
        int pendingMinScaleLevel = mapUserSetting.getPendingMinScaleLevel();
        if (pendingMinScaleLevel != mapUserSetting.getMinScaleLevel() && this.f31961w.f33825b.f33860m > pendingMinScaleLevel) {
            mapUserSetting.setMinZoomLevel(pendingMinScaleLevel);
            e(pendingMinScaleLevel);
        }
        int pendingMaxScaleLevel = mapUserSetting.getPendingMaxScaleLevel();
        if (pendingMaxScaleLevel == mapUserSetting.getMaxScaleLevel()) {
            return false;
        }
        if (this.f31961w.f33825b.f33860m >= pendingMaxScaleLevel) {
            return true;
        }
        mapUserSetting.setMaxZoomLevel(pendingMaxScaleLevel);
        d(pendingMaxScaleLevel);
        return false;
    }

    private void a(float f16, float f17, long j16, String str, String str2) {
        Pair<VectorOverlay, TencentMap.IClickedObject> pair;
        TencentMap.OnVectorOverlayClickListener onVectorOverlayClickListener;
        if (j16 > 0) {
            LatLng latLngFromScreenLocation = this.f31954p.fromScreenLocation(new Point((int) f16, (int) f17));
            nh<?> nhVar = this.f31951m.f30403e.get(nr.class);
            if (nhVar != null) {
                pair = nhVar.a(latLngFromScreenLocation, j16, str, str2);
            } else {
                pair = new Pair<>(null, null);
            }
            Object obj = pair.first;
            if (obj != null && (onVectorOverlayClickListener = this.O) != null) {
                onVectorOverlayClickListener.onClicked((VectorOverlay) obj, (TencentMap.IClickedObject) pair.second);
            }
        } else {
            this.P.b(f16, f17);
        }
        this.P = null;
    }
}
