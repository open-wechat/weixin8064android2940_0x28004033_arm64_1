package com.tencent.mapsdk.internal;

import android.graphics.Rect;
import com.tencent.map.lib.models.GeoPoint;
import com.tencent.map.tools.CallbackRunnable;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.engine.jni.models.TappedElement;
import com.tencent.mapsdk.internal.tk;
import com.tencent.mapsdk.internal.tk.AnonymousClass124;
import com.tencent.mapsdk.internal.tk.AnonymousClass125;
import com.tencent.mapsdk.internal.tk.AnonymousClass127;
import com.tencent.mapsdk.internal.tk.AnonymousClass129;
import com.tencent.mapsdk.vector.VectorMap;
import com.tencent.tencentmap.mapsdk.maps.interfaces.Selectable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public final class qv extends po {
    private boolean A;
    private ao B;

    /* renamed from: b, reason: collision with root package name */
    public fy f32504b;

    /* renamed from: d, reason: collision with root package name */
    public int[] f32505d;

    /* renamed from: p, reason: collision with root package name */
    public int[] f32506p;

    /* renamed from: q, reason: collision with root package name */
    public int f32507q;

    /* renamed from: r, reason: collision with root package name */
    public GeoPoint f32508r;

    /* renamed from: s, reason: collision with root package name */
    public int f32509s;

    /* renamed from: t, reason: collision with root package name */
    public a f32510t;

    /* renamed from: u, reason: collision with root package name */
    private bd f32511u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f32512v;

    /* renamed from: w, reason: collision with root package name */
    private Selectable.OnSelectedListener f32513w;

    /* renamed from: x, reason: collision with root package name */
    private float f32514x;

    /* renamed from: y, reason: collision with root package name */
    private int f32515y;

    /* renamed from: z, reason: collision with root package name */
    private nd f32516z;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public int f32517a;

        /* renamed from: b, reason: collision with root package name */
        public int f32518b;
    }

    public qv(ao aoVar, az azVar, fy fyVar) {
        super(azVar);
        this.f32512v = true;
        this.f32509s = -1;
        this.f32514x = -1.0f;
        this.f32515y = -1;
        this.B = aoVar;
        this.f32516z = azVar.c();
        a(fyVar);
    }

    private int A() {
        return this.f32507q;
    }

    private boolean B() {
        return this.f32504b.f30961w;
    }

    private boolean C() {
        return this.f32504b.f30964z;
    }

    private boolean D() {
        return this.f32504b.B;
    }

    private int E() {
        return this.f32504b.C;
    }

    private boolean F() {
        return this.f32504b.O;
    }

    private float G() {
        return this.f32504b.f30962x;
    }

    private float H() {
        fy fyVar = this.f32504b;
        if (fyVar == null) {
            return 1.0f;
        }
        return fyVar.A;
    }

    private a I() {
        return this.f32510t;
    }

    private String J() {
        fy fyVar = this.f32504b;
        int[] iArr = fyVar.f30956r;
        if (iArr != null && iArr.length > 0) {
            int i16 = iArr[0];
            if (i16 == 33) {
                return fy.f30947j;
            }
            if (i16 == 20) {
                return fy.f30948k;
            }
        }
        return hr.a(fyVar.f30963y) ? fy.f30946i : this.f32504b.f30963y;
    }

    private int K() {
        return this.f32509s;
    }

    private boolean L() {
        return this.f32504b.D;
    }

    private boolean M() {
        return this.f32504b.E;
    }

    private Rect N() {
        int i16;
        Rect rect;
        ArrayList<GeoPoint> arrayList = this.f32504b.f30950l;
        if (arrayList != null && !arrayList.isEmpty() && (i16 = this.f32507q) >= 0 && i16 < arrayList.size()) {
            List<GeoPoint> listSubList = arrayList.subList(this.f32507q, arrayList.size());
            if (listSubList == null || listSubList.isEmpty()) {
                rect = null;
            } else {
                GeoPoint geoPoint = listSubList.get(0);
                int longitudeE6 = geoPoint.getLongitudeE6();
                int longitudeE62 = geoPoint.getLongitudeE6();
                int latitudeE6 = geoPoint.getLatitudeE6();
                int latitudeE62 = geoPoint.getLatitudeE6();
                int size = listSubList.size();
                for (int i17 = 0; i17 < size; i17++) {
                    GeoPoint geoPoint2 = listSubList.get(i17);
                    if (geoPoint2 != null) {
                        int latitudeE63 = geoPoint2.getLatitudeE6();
                        int longitudeE63 = geoPoint2.getLongitudeE6();
                        if (longitudeE63 < longitudeE6) {
                            longitudeE6 = longitudeE63;
                        } else if (longitudeE63 > longitudeE62) {
                            longitudeE62 = longitudeE63;
                        }
                        if (latitudeE63 < latitudeE62) {
                            latitudeE62 = latitudeE63;
                        } else if (latitudeE63 > latitudeE6) {
                            latitudeE6 = latitudeE63;
                        }
                    }
                }
                rect = new Rect(longitudeE6, latitudeE6, longitudeE62, latitudeE62);
            }
            if (rect != null) {
                this.f32504b.F = rect;
            }
        }
        return this.f32504b.F;
    }

    private String O() {
        return this.f32504b.H;
    }

    private float P() {
        return this.f32504b.I;
    }

    private int[] Q() {
        fy fyVar = this.f32504b;
        return new int[]{fyVar.f30949J, fyVar.K};
    }

    private List<Integer> R() {
        return this.f32504b.L;
    }

    private void c(float f16) {
        fy fyVar = this.f32504b;
        if (fyVar == null || f16 < 0.0f || f16 > 1.0f) {
            return;
        }
        fyVar.A = f16;
    }

    private ArrayList<GeoPoint> e() {
        return this.f32504b.f30951m;
    }

    private int[] f() {
        return this.f32505d;
    }

    private int[] g() {
        return this.f32506p;
    }

    private boolean h() {
        return this.f32504b.f30960v;
    }

    private int[] i() {
        return this.f32504b.f30957s;
    }

    private int[] j() {
        return this.f32504b.f30958t;
    }

    private float k() {
        return this.f32504b.f30959u;
    }

    private int[] l() {
        return this.f32504b.f30952n;
    }

    private int[] m() {
        return this.f32504b.f30953o;
    }

    private String[] n() {
        return this.f32504b.f30954p;
    }

    private GeoPoint z() {
        return this.f32508r;
    }

    @Override // com.tencent.mapsdk.internal.au
    /* renamed from: a */
    public final Rect getScreenBound(ey eyVar) {
        Rect bound = getBound(eyVar);
        if (bound == null) {
            return null;
        }
        GeoPoint geoPoint = new GeoPoint(bound.top, bound.left);
        GeoPoint geoPoint2 = new GeoPoint(bound.bottom, bound.right);
        fu fuVarA = eyVar.a(geoPoint);
        fu fuVarA2 = eyVar.a(geoPoint2);
        return new Rect((int) fuVarA.f30905a, (int) fuVarA.f30906b, (int) fuVarA2.f30905a, (int) fuVarA2.f30906b);
    }

    @Override // com.tencent.mapsdk.internal.po, com.tencent.mapsdk.internal.au
    /* renamed from: b */
    public final Rect getBound(ey eyVar) {
        ArrayList<GeoPoint> arrayList;
        fy fyVar = this.f32504b;
        if (fyVar == null || (arrayList = fyVar.f30951m) == null || arrayList.isEmpty()) {
            return null;
        }
        Iterator<GeoPoint> it = this.f32504b.f30951m.iterator();
        int i16 = Integer.MAX_VALUE;
        int i17 = Integer.MIN_VALUE;
        int i18 = Integer.MIN_VALUE;
        int i19 = Integer.MAX_VALUE;
        while (it.hasNext()) {
            GeoPoint next = it.next();
            int latitudeE6 = next.getLatitudeE6();
            int longitudeE6 = next.getLongitudeE6();
            if (latitudeE6 > i17) {
                i17 = latitudeE6;
            }
            if (latitudeE6 < i19) {
                i19 = latitudeE6;
            }
            if (longitudeE6 > i18) {
                i18 = longitudeE6;
            }
            if (longitudeE6 < i16) {
                i16 = longitudeE6;
            }
        }
        return new Rect(i16, i17, i18, i19);
    }

    public final void d() {
        a aVar = this.f32510t;
        if (aVar != null) {
            aVar.f32517a = -1;
            w();
        }
    }

    @Override // com.tencent.mapsdk.internal.au
    public final ao f_() {
        return this.B;
    }

    @Override // com.tencent.mapsdk.internal.po, com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Levelable
    public final int getLevel() {
        return this.f32504b.M;
    }

    @Override // com.tencent.mapsdk.internal.po, com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Levelable
    public final int getZIndex() {
        return this.f32504b.G;
    }

    @Override // com.tencent.mapsdk.internal.po
    public final void h_() {
        this.A = true;
    }

    @Override // com.tencent.mapsdk.internal.po, com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Selectable
    public final boolean isSelected() {
        return this.f32512v;
    }

    @Override // com.tencent.mapsdk.internal.po
    public final void j_() {
        nd ndVar = this.f32516z;
        if (ndVar == null) {
            return;
        }
        bd bdVar = ndVar.f31930a;
        this.f32511u = bdVar;
        tr trVar = (tr) bdVar.d();
        if (trVar == null) {
            return;
        }
        if (this.A && this.f32509s != -1) {
            LogUtil.b(kx.f31644g, "deleteLine..." + this.f32509s);
            VectorMap vectorMap = (VectorMap) trVar.e_;
            vectorMap.f33928o.f31951m.b(this);
            vectorMap.f33928o.f31963y = true;
            tk tkVarI = this.f32511u.i();
            tkVarI.a(tkVarI.new AnonymousClass129(this.f32509s, this.f32504b.B));
            this.f32509s = -1;
            return;
        }
        float f16 = ndVar.f31930a.c().A.f33825b.f33859l;
        float f17 = this.f32514x;
        if (f17 == -1.0f || f17 != f16) {
            this.f32514x = f16;
        }
        if (this.f32509s == -1) {
            tk tkVarI2 = this.f32511u.i();
            this.f32509s = ((Integer) tkVarI2.a((CallbackRunnable<tk.AnonymousClass124>) tkVarI2.new AnonymousClass124(this), (tk.AnonymousClass124) (-1))).intValue();
            LogUtil.b(kx.f31644g, "createLine..." + this.f32509s);
        }
        if (v()) {
            tk tkVarI3 = this.f32511u.i();
            tkVarI3.a(tkVarI3.new AnonymousClass125(this));
        }
    }

    @Override // com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Tappable
    public final boolean onTap(float f16, float f17) {
        TappedElement tappedElementA;
        bd bdVar = this.f32511u;
        return (bdVar == null || (tappedElementA = bdVar.i().a(f16, f17)) == null || tappedElementA.itemId != ((long) this.f32509s)) ? false : true;
    }

    @Override // com.tencent.mapsdk.internal.po, com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Selectable
    public final void setSelected(boolean z16) {
        this.f32512v = z16;
        bd bdVar = this.f32511u;
        if (bdVar == null || bdVar.i() == null) {
            return;
        }
        tk tkVarI = this.f32511u.i();
        tkVarI.a(tkVarI.new AnonymousClass127(this));
    }

    @Override // com.tencent.mapsdk.internal.po, com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Levelable
    public final void setZIndex(int i16) {
        this.f32504b.G = i16;
        bd bdVar = this.f32511u;
        if (bdVar == null || bdVar.i() == null) {
            return;
        }
        this.f32511u.i().a(this.f32515y, i16);
    }

    @Deprecated
    private void c(String str) {
        this.f32504b.f30963y = str;
    }

    private void b(float f16) {
        this.f32504b.f30959u = f16;
    }

    public final void a(int i16, GeoPoint geoPoint) {
        this.f32507q = i16;
        this.f32508r = geoPoint;
        w();
    }

    private void b(String str) {
        this.f32504b.f30963y = str;
    }

    private void b(boolean z16) {
        this.f32504b.E = z16;
    }

    private void a(boolean z16) {
        this.f32504b.f30961w = z16;
    }

    private static Rect b(List<GeoPoint> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        GeoPoint geoPoint = list.get(0);
        int longitudeE6 = geoPoint.getLongitudeE6();
        int longitudeE62 = geoPoint.getLongitudeE6();
        int latitudeE6 = geoPoint.getLatitudeE6();
        int latitudeE62 = geoPoint.getLatitudeE6();
        int size = list.size();
        for (int i16 = 0; i16 < size; i16++) {
            GeoPoint geoPoint2 = list.get(i16);
            if (geoPoint2 != null) {
                int latitudeE63 = geoPoint2.getLatitudeE6();
                int longitudeE63 = geoPoint2.getLongitudeE6();
                if (longitudeE63 < longitudeE6) {
                    longitudeE6 = longitudeE63;
                } else if (longitudeE63 > longitudeE62) {
                    longitudeE62 = longitudeE63;
                }
                if (latitudeE63 < latitudeE62) {
                    latitudeE62 = latitudeE63;
                } else if (latitudeE63 > latitudeE6) {
                    latitudeE6 = latitudeE63;
                }
            }
        }
        return new Rect(longitudeE6, latitudeE6, longitudeE62, latitudeE62);
    }

    private void a(float f16) {
        this.f32504b.f30962x = f16;
    }

    private void a(int[] iArr) {
        this.f32504b.f30958t = iArr;
    }

    private void a(int i16, int i17) {
        a aVar = new a();
        this.f32510t = aVar;
        aVar.f32517a = i16;
        aVar.f32518b = i17;
        w();
    }

    @Deprecated
    private void a(String str) {
        this.f32504b.f30963y = str;
    }

    private void a(int i16) {
        this.f32509s = i16;
    }

    public final void a(fy fyVar) {
        if (fyVar != null && fyVar.a()) {
            if (fyVar.equals(this.f32504b)) {
                return;
            }
            w();
            this.f32504b = fyVar;
            this.f32505d = fyVar.f30955q;
            this.f32506p = fyVar.f30956r;
            return;
        }
        LogUtil.c("LineOptions\u4e0d\u80fd\u4e3a\u7a7a\uff01");
    }

    private void a(List<Integer> list) {
        this.f32504b.b(list);
    }
}
