package com.tencent.mapsdk.internal;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.tencent.map.lib.models.GeoPoint;
import com.tencent.map.tools.CallbackRunnable;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.engine.jni.models.TappedElement;
import com.tencent.mapsdk.internal.tk;
import com.tencent.mapsdk.internal.tk.AnonymousClass147;
import com.tencent.mapsdk.internal.tk.AnonymousClass148;
import com.tencent.tencentmap.mapsdk.maps.interfaces.Selectable;
import com.tencent.tencentmap.mapsdk.maps.model.MarkerCollisionRelation;
import com.tencent.tencentmap.mapsdk.maps.model.MarkerCollisionRelationUnit;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes11.dex */
public final class qx extends po<ao> implements MarkerCollisionRelationUnit {

    /* renamed from: b, reason: collision with root package name */
    protected qy f32521b;

    /* renamed from: d, reason: collision with root package name */
    protected final pi f32522d;

    /* renamed from: p, reason: collision with root package name */
    protected Selectable.OnSelectedListener f32523p;

    /* renamed from: q, reason: collision with root package name */
    protected fu f32524q;

    /* renamed from: r, reason: collision with root package name */
    public ib f32525r;

    /* renamed from: s, reason: collision with root package name */
    public qx f32526s;

    /* renamed from: t, reason: collision with root package name */
    public final List<qx> f32527t;

    /* renamed from: u, reason: collision with root package name */
    public MarkerCollisionRelation f32528u;

    /* renamed from: v, reason: collision with root package name */
    private final nd f32529v;

    /* renamed from: w, reason: collision with root package name */
    private final bd f32530w;

    /* renamed from: x, reason: collision with root package name */
    private ib f32531x;

    /* renamed from: y, reason: collision with root package name */
    private final ao f32532y;

    /* renamed from: z, reason: collision with root package name */
    private final AtomicBoolean f32533z;

    public qx(ao aoVar, az azVar, qy qyVar) {
        super(azVar);
        this.f32524q = new fu();
        this.f32531x = null;
        this.f32527t = new CopyOnWriteArrayList();
        this.f32528u = MarkerCollisionRelation.ALONE;
        this.f32533z = new AtomicBoolean(false);
        this.f32532y = aoVar;
        this.f32529v = azVar.c();
        this.f32530w = azVar.getMapContext();
        this.f32521b = qyVar;
        this.f32522d = new pi(this, qyVar);
        setVisible(true);
        a(qyVar);
    }

    private boolean A() {
        pi piVar = this.f32522d;
        if (piVar != null) {
            return piVar.f32063y;
        }
        return false;
    }

    private float B() {
        pi piVar = this.f32522d;
        if (piVar != null) {
            return piVar.f32056r;
        }
        return 0.0f;
    }

    private float C() {
        pi piVar = this.f32522d;
        if (piVar != null) {
            return piVar.f32057s;
        }
        return 0.0f;
    }

    private float D() {
        pi piVar = this.f32522d;
        if (piVar != null) {
            return piVar.f32058t;
        }
        return 0.0f;
    }

    private float E() {
        pi piVar = this.f32522d;
        if (piVar != null) {
            return piVar.f32059u;
        }
        return 0.0f;
    }

    private boolean F() {
        qy qyVar = this.f32521b;
        if (qyVar != null) {
            return qyVar.f32547n;
        }
        return false;
    }

    private static boolean G() {
        return false;
    }

    private boolean H() {
        qy qyVar = this.f32521b;
        if (qyVar != null) {
            return qyVar.f32559z;
        }
        return true;
    }

    private List<qx> I() {
        return this.f32527t;
    }

    private qx J() {
        return this.f32526s;
    }

    private MarkerCollisionRelation K() {
        return this.f32528u;
    }

    private void a(ib ibVar) {
        this.f32525r = ibVar;
    }

    private void b(ib ibVar) {
        if (ibVar == null) {
            return;
        }
        this.f32531x = ibVar;
        ibVar.a();
    }

    private void h() {
        pi piVar = this.f32522d;
        if (piVar != null) {
            piVar.a(true);
        }
    }

    private GeoPoint i() {
        return this.f32521b.f32542i;
    }

    private int j() {
        return this.f32521b.f32548o;
    }

    private float k() {
        return this.f32521b.f32546m;
    }

    private float l() {
        pi piVar = this.f32522d;
        if (piVar != null) {
            return piVar.f32061w;
        }
        return 1.0f;
    }

    private float m() {
        pi piVar = this.f32522d;
        if (piVar != null) {
            return piVar.f32062x;
        }
        return 1.0f;
    }

    private qy n() {
        return this.f32521b;
    }

    private pi z() {
        return this.f32522d;
    }

    public final void c(boolean z16) {
        qy qyVar = this.f32521b;
        if (qyVar != null) {
            qyVar.f32558y = z16;
        }
        pi piVar = this.f32522d;
        if (piVar != null) {
            piVar.d(z16);
            this.f32522d.a(true);
        }
    }

    public final float d() {
        return this.f32521b.f32544k;
    }

    public final float e() {
        return this.f32521b.f32545l;
    }

    public final void f() {
        ib ibVar = this.f32525r;
        if (ibVar != null) {
            ibVar.f31308b = false;
        }
    }

    @Override // com.tencent.mapsdk.internal.au
    public final ao f_() {
        return this.f32532y;
    }

    public final boolean g() {
        pi piVar = this.f32522d;
        if (piVar == null) {
            return false;
        }
        return piVar.C;
    }

    @Override // com.tencent.mapsdk.internal.po, com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Levelable
    public final int getZIndex() {
        return this.f32521b.f32552s;
    }

    @Override // com.tencent.mapsdk.internal.po
    public final void h_() {
        super.h_();
        f();
        for (qx qxVar : this.f32527t) {
            if (b(qxVar)) {
                qxVar.remove();
            }
        }
    }

    @Override // com.tencent.mapsdk.internal.po, com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Selectable
    public final boolean isSelected() {
        return this.f32522d.N == 1;
    }

    @Override // com.tencent.mapsdk.internal.po, com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Visible
    public final boolean isVisible() {
        return this.f32522d.f32039J;
    }

    @Override // com.tencent.mapsdk.internal.po
    public final void j_() {
        if (this.f32529v == null) {
            return;
        }
        ib ibVar = this.f32531x;
        if (ibVar != null) {
            if (ibVar.f31310d) {
                this.f32531x = null;
            } else {
                ibVar.b();
            }
        }
        ib ibVar2 = this.f32525r;
        if (ibVar2 != null && !ibVar2.f31310d) {
            ibVar2.b();
        }
        pi piVar = this.f32522d;
        if (piVar != null) {
            nd ndVar = this.f32529v;
            int iA = piVar.I.a();
            if (iA <= 0 || !ndVar.f31932c.containsKey(Integer.valueOf(iA))) {
                LogUtil.b("Marker", "addMarker GIcon before [" + iA + "]");
                tk tkVar = ndVar.f31931b;
                int iIntValue = ((Integer) tkVar.a((CallbackRunnable<tk.AnonymousClass147>) tkVar.new AnonymousClass147(piVar), (tk.AnonymousClass147) 0)).intValue();
                piVar.I.f32114m = iIntValue;
                LogUtil.b("Marker", "addMarker GIcon after [" + iIntValue + "]");
                if (iIntValue > 0) {
                    hl.f31209b.a(piVar.f32044f, piVar.d());
                    piVar.b(false);
                    piVar.a(false);
                    ndVar.f31933d.put(Integer.valueOf(iIntValue), piVar);
                    LogUtil.b("Marker", "mCurFrameDisplayMap: " + ndVar.f31933d.keySet());
                }
            } else {
                if (piVar.f32055q.get() > 0) {
                    piVar.f32054p = true;
                    piVar.f32055q.set(0);
                }
                if (piVar.f32054p) {
                    tk tkVar2 = ndVar.f31931b;
                    if (0 != tkVar2.f33082e) {
                        tkVar2.a(tkVar2.new AnonymousClass148(piVar));
                    }
                    if (piVar.B.get() > 0) {
                        piVar.A = true;
                        piVar.B.set(0);
                    }
                    if (piVar.A) {
                        if (!piVar.H) {
                            ndVar.f31934e.add(piVar.f32045g);
                        }
                        hl.f31209b.a(piVar.f32044f, piVar.d());
                        piVar.b(false);
                    }
                }
                piVar.a(false);
                ndVar.f31933d.put(Integer.valueOf(iA), piVar);
            }
        }
        if (!this.f32533z.get() || a() <= 0) {
            return;
        }
        qx qxVar = this.f32526s;
        if (qxVar == null) {
            LogUtil.b("Marker", "setMarkerMainSubRelation parent[-1] => child[" + getId() + " :" + a() + "] relation:" + this.f32528u);
            this.f32530w.i().a(-1, a(), this.f32528u == MarkerCollisionRelation.TOGETHER);
            this.f32533z.set(false);
            return;
        }
        String id6 = qxVar.getId();
        int iA2 = this.f32526s.a();
        if (iA2 > 0) {
            LogUtil.b("Marker", "setMarkerMainSubRelation parent[" + id6 + ":" + iA2 + "] => child[" + getId() + " :" + a() + "] relation:" + this.f32528u);
            this.f32530w.i().a(iA2, a(), this.f32528u == MarkerCollisionRelation.TOGETHER);
            this.f32533z.set(false);
        }
    }

    @Override // com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Tappable
    public final boolean onTap(float f16, float f17) {
        bd bdVar;
        Selectable.OnSelectedListener onSelectedListener;
        if (!isVisible() || this.f32521b.f32542i == null || (bdVar = this.f32530w) == null) {
            return false;
        }
        TappedElement tappedElementA = bdVar.i().a(f16, f17);
        boolean z16 = tappedElementA != null && tappedElementA.itemId == ((long) a());
        if (z16) {
            this.f32522d.b(1);
        } else {
            this.f32522d.b(0);
        }
        if (z16 && (onSelectedListener = this.f32523p) != null) {
            onSelectedListener.onSelected(this);
        }
        return z16;
    }

    @Override // com.tencent.mapsdk.internal.po, com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Levelable, com.tencent.tencentmap.mapsdk.maps.model.VectorOverlay
    public final void setLevel(int i16) {
        qy qyVar = this.f32521b;
        qyVar.f32553t = i16;
        this.f32521b = qyVar;
        pi piVar = this.f32522d;
        if (piVar != null) {
            piVar.F = i16;
            piVar.a(true);
        }
    }

    @Override // com.tencent.mapsdk.internal.po, com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Selectable
    public final void setSelected(boolean z16) {
        if (z16) {
            this.f32522d.b(1);
        } else {
            this.f32522d.b(0);
        }
    }

    @Override // com.tencent.mapsdk.internal.po, com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Selectable
    public final void setSelectedListener(Selectable.OnSelectedListener onSelectedListener) {
        this.f32523p = onSelectedListener;
    }

    @Override // com.tencent.mapsdk.internal.po, com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Visible
    public final void setVisible(boolean z16) {
        super.setVisible(z16);
        pi piVar = this.f32522d;
        piVar.a(piVar.f32039J != z16);
        piVar.f32039J = z16;
    }

    @Override // com.tencent.mapsdk.internal.po, com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Levelable
    public final void setZIndex(int i16) {
        qy qyVar = this.f32521b;
        qyVar.f32552s = i16;
        this.f32521b = qyVar;
        pi piVar = this.f32522d;
        if (piVar != null) {
            piVar.G = i16;
            piVar.a(true);
        }
    }

    public final String toString() {
        return "GLMarkerOverlayImpl{id='" + getId() + "'nativeId='" + a() + "'tag='" + getTag() + "'}";
    }

    public final void a(qy qyVar) {
        if (qyVar == null) {
            return;
        }
        this.f32521b = qyVar;
        this.f32522d.a(qyVar);
        setTag(qyVar.A);
    }

    private void e(boolean z16) {
        this.f32521b.f32549p = z16;
    }

    @Override // com.tencent.mapsdk.internal.po, com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Boundable
    /* renamed from: b */
    public final Rect getBound(ey eyVar) {
        qy qyVar;
        if (this.f32522d == null || (qyVar = this.f32521b) == null || qyVar.f32542i == null) {
            return null;
        }
        if (A()) {
            GeoPoint geoPoint = this.f32521b.f32542i;
            fu fuVar = new fu(0.0d, 0.0d);
            if (geoPoint != null) {
                fuVar.f30905a = geoPoint.getLongitudeE6();
                fuVar.f30906b = geoPoint.getLatitudeE6();
            }
            this.f32524q = fuVar;
        } else {
            this.f32524q = eyVar.a(this.f32521b.f32542i);
        }
        fu fuVar2 = new fu();
        fu fuVar3 = new fu();
        Bitmap bitmapD = this.f32522d.d();
        if (bitmapD == null) {
            return null;
        }
        int width = bitmapD.getWidth();
        int height = bitmapD.getHeight();
        fu fuVar4 = this.f32524q;
        fuVar2.f30905a = fuVar4.f30905a;
        fuVar3.f30905a = fuVar4.f30905a + width;
        fuVar2.f30906b = fuVar4.f30906b;
        fuVar3.f30906b = fuVar4.f30906b + height;
        qy qyVar2 = this.f32521b;
        int i16 = (int) (qyVar2.f32544k * width);
        int i17 = (int) (qyVar2.f32545l * height);
        double d16 = i16;
        fuVar2.f30905a -= d16;
        fuVar3.f30905a -= d16;
        double d17 = i17;
        fuVar2.f30906b -= d17;
        fuVar3.f30906b -= d17;
        int i18 = qyVar2.f32550q;
        int i19 = qyVar2.f32551r;
        double d18 = i18;
        fuVar2.f30905a += d18;
        fuVar3.f30905a += d18;
        double d19 = i19;
        fuVar2.f30906b += d19;
        fuVar3.f30906b += d19;
        GeoPoint geoPointA = eyVar.a(fuVar2);
        GeoPoint geoPointA2 = eyVar.a(fuVar3);
        return new Rect(geoPointA.getLongitudeE6(), geoPointA.getLatitudeE6(), geoPointA2.getLongitudeE6(), geoPointA2.getLatitudeE6());
    }

    public final void d(boolean z16) {
        pi piVar = this.f32522d;
        if (piVar == null) {
            return;
        }
        piVar.C = z16;
        piVar.a(true);
    }

    private void c(qx qxVar) {
        this.f32533z.set(this.f32526s != qxVar);
        this.f32526s = qxVar;
        if (qxVar != null) {
            LogUtil.b("Marker", "this[" + getId() + " :" + a() + "] set parent => parent:[" + qxVar.getId() + ":" + qxVar.a() + "] changed:" + this.f32533z.get());
            return;
        }
        LogUtil.b("Marker", "this[" + getId() + " :" + a() + "] set parent => null changed:" + this.f32533z.get());
    }

    @Override // com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Boundable
    /* renamed from: a */
    public final Rect getScreenBound(ey eyVar) {
        qy qyVar;
        int width;
        int height;
        if (this.f32522d == null || (qyVar = this.f32521b) == null || qyVar.f32542i == null) {
            return null;
        }
        if (A()) {
            GeoPoint geoPoint = this.f32521b.f32542i;
            fu fuVar = new fu(0.0d, 0.0d);
            if (geoPoint != null) {
                fuVar.f30905a = geoPoint.getLongitudeE6();
                fuVar.f30906b = geoPoint.getLatitudeE6();
            }
            this.f32524q = fuVar;
        } else {
            this.f32524q = eyVar.a(this.f32521b.f32542i);
        }
        fu fuVar2 = new fu();
        fu fuVar3 = new fu();
        Bitmap bitmapD = this.f32522d.d();
        if (bitmapD != null) {
            width = bitmapD.getWidth();
            height = bitmapD.getHeight();
        } else {
            width = 0;
            height = 0;
        }
        fu fuVar4 = this.f32524q;
        fuVar2.f30905a = fuVar4.f30905a;
        fuVar3.f30905a = fuVar4.f30905a + width;
        fuVar2.f30906b = fuVar4.f30906b;
        fuVar3.f30906b = fuVar4.f30906b + height;
        qy qyVar2 = this.f32521b;
        int i16 = (int) (qyVar2.f32544k * width);
        int i17 = (int) (qyVar2.f32545l * height);
        double d16 = i16;
        fuVar2.f30905a -= d16;
        fuVar3.f30905a -= d16;
        double d17 = i17;
        fuVar2.f30906b -= d17;
        fuVar3.f30906b -= d17;
        int i18 = qyVar2.f32550q;
        int i19 = qyVar2.f32551r;
        double d18 = i18;
        fuVar2.f30905a += d18;
        fuVar3.f30905a += d18;
        double d19 = i19;
        fuVar2.f30906b += d19;
        fuVar3.f30906b += d19;
        return new Rect((int) fuVar2.f30905a, (int) fuVar2.f30906b, (int) fuVar3.f30905a, (int) fuVar3.f30906b);
    }

    public final void b(float f16, float f17) {
        pi piVar = this.f32522d;
        if (piVar != null) {
            piVar.f32061w = f16;
            piVar.f32062x = f17;
            piVar.a(true);
            this.f32522d.a(true);
        }
    }

    private void a(String str, Bitmap... bitmapArr) {
        a(str, false, bitmapArr);
    }

    private void a(int i16, int i17) {
        qy qyVar = this.f32521b;
        qyVar.f32550q = i16;
        qyVar.f32551r = i17;
        pi piVar = this.f32522d;
        if (piVar != null) {
            piVar.f32049k = i16;
            piVar.f32050l = i17;
            piVar.a(true);
            this.f32522d.a(true);
        }
    }

    public final void b(boolean z16) {
        qy qyVar = this.f32521b;
        if (qyVar != null) {
            qyVar.f32557x = z16;
        }
        pi piVar = this.f32522d;
        if (piVar != null) {
            piVar.c(z16);
            this.f32522d.a(true);
        }
    }

    public final void a(String str, boolean z16, Bitmap... bitmapArr) {
        this.f32521b = this.f32521b.a(str, bitmapArr);
        pi piVar = this.f32522d;
        if (piVar != null) {
            piVar.H = z16;
            piVar.a(str, bitmapArr);
            this.f32522d.a(true);
        }
    }

    public final boolean b(qx qxVar) {
        LogUtil.b("Marker", "this[" + getId() + " :" + a() + "] removeChild => child[" + qxVar.getId() + ":" + qxVar.a() + "]");
        boolean zRemove = this.f32527t.remove(qxVar);
        if (zRemove) {
            qxVar.c((qx) null);
        }
        return zRemove;
    }

    public final void a(GeoPoint geoPoint) {
        qy qyVar = this.f32521b;
        qyVar.f32542i = geoPoint;
        this.f32521b = qyVar;
        pi piVar = this.f32522d;
        if (piVar != null) {
            if (geoPoint != null) {
                double d16 = piVar.f32063y ? 1.0d : 1000000.0d;
                piVar.f32047i = geoPoint.getLongitudeE6() / d16;
                piVar.f32048j = geoPoint.getLatitudeE6() / d16;
                piVar.a(true);
            }
            this.f32522d.a(true);
        }
    }

    public final void a(int i16) {
        qy qyVar = this.f32521b;
        qyVar.f32548o = i16;
        this.f32521b = qyVar;
        pi piVar = this.f32522d;
        if (piVar != null) {
            piVar.a(i16);
            this.f32522d.a(true);
        }
    }

    public final void a(float f16) {
        qy qyVar = this.f32521b;
        qyVar.f32546m = f16;
        this.f32521b = qyVar;
        pi piVar = this.f32522d;
        if (piVar != null) {
            piVar.a(f16);
            this.f32522d.a(true);
        }
    }

    public final void a(float f16, float f17) {
        this.f32521b = this.f32521b.a(f16, f17);
        pi piVar = this.f32522d;
        if (piVar != null) {
            piVar.a(f16, f17);
            this.f32522d.a(true);
        }
    }

    public final void a(boolean z16) {
        pi piVar = this.f32522d;
        if (piVar != null) {
            piVar.f32063y = z16;
            piVar.a(true);
        }
    }

    public final void a(qx qxVar) {
        LogUtil.b("Marker", "this[" + getId() + " :" + a() + "] addChild => child[" + qxVar.getId() + ":" + qxVar.a() + "]");
        this.f32527t.add(qxVar);
        qxVar.c(this);
    }

    private void a(MarkerCollisionRelation markerCollisionRelation) {
        this.f32528u = markerCollisionRelation;
    }
}
