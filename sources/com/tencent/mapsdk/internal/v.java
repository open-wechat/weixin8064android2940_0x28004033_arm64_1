package com.tencent.mapsdk.internal;

import android.graphics.Rect;
import com.tencent.map.lib.models.GeoPoint;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.internal.tk.AnonymousClass15;
import com.tencent.mapsdk.internal.tk.AnonymousClass188;
import com.tencent.mapsdk.internal.tk.AnonymousClass191;
import com.tencent.mapsdk.internal.tk.AnonymousClass193;
import com.tencent.tencentmap.mapsdk.maps.MapParamConstants;
import com.tencent.tencentmap.mapsdk.maps.model.GeometryConstants;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes11.dex */
public final class v implements Cloneable {

    /* renamed from: d, reason: collision with root package name */
    public int f33827d;

    /* renamed from: e, reason: collision with root package name */
    public double f33828e;

    /* renamed from: f, reason: collision with root package name */
    public double f33829f;

    /* renamed from: n, reason: collision with root package name */
    public Rect f33837n;

    /* renamed from: o, reason: collision with root package name */
    public final ne f33838o;

    /* renamed from: p, reason: collision with root package name */
    public final tk f33839p;

    /* renamed from: r, reason: collision with root package name */
    public d f33841r;

    /* renamed from: g, reason: collision with root package name */
    public double f33830g = 0.0d;

    /* renamed from: h, reason: collision with root package name */
    public double f33831h = 1.0d;

    /* renamed from: i, reason: collision with root package name */
    public double f33832i = 0.0d;

    /* renamed from: j, reason: collision with root package name */
    public double f33833j = 1.0d;

    /* renamed from: k, reason: collision with root package name */
    public double f33834k = 0.0d;

    /* renamed from: l, reason: collision with root package name */
    public double f33835l = 1.0d;

    /* renamed from: s, reason: collision with root package name */
    public boolean f33842s = false;

    /* renamed from: t, reason: collision with root package name */
    public final List<a> f33843t = new CopyOnWriteArrayList();

    /* renamed from: a, reason: collision with root package name */
    public int f33824a = 0;

    /* renamed from: b, reason: collision with root package name */
    public b f33825b = new b();

    /* renamed from: c, reason: collision with root package name */
    public Rect f33826c = new Rect();

    /* renamed from: m, reason: collision with root package name */
    public GeoPoint f33836m = new GeoPoint();

    /* renamed from: q, reason: collision with root package name */
    public fu f33840q = new fu();

    /* renamed from: com.tencent.mapsdk.internal.v$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f33844a;

        static {
            int[] iArr = new int[gf.a().length];
            f33844a = iArr;
            try {
                iArr[gf.f31015c - 1] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public interface a {
        boolean a();

        boolean a(float f16, float f17);

        boolean b();
    }

    public static class b implements Cloneable {

        /* renamed from: a, reason: collision with root package name */
        public static final int f33845a = 22;

        /* renamed from: b, reason: collision with root package name */
        public static final int f33846b = 20;

        /* renamed from: c, reason: collision with root package name */
        public static final int f33847c = 3;

        /* renamed from: d, reason: collision with root package name */
        public static final int f33848d = 19;

        /* renamed from: e, reason: collision with root package name */
        public static final int f33849e = 16;

        /* renamed from: f, reason: collision with root package name */
        public static final float f33850f = 4.0f;

        /* renamed from: g, reason: collision with root package name */
        public static final float f33851g = 3.0517578E-5f;

        /* renamed from: n, reason: collision with root package name */
        public static final int f33852n = 20;

        /* renamed from: o, reason: collision with root package name */
        public static final int f33853o = 1;

        /* renamed from: p, reason: collision with root package name */
        public static final float f33854p = 1.9073486E-6f;

        /* renamed from: l, reason: collision with root package name */
        public float f33859l;

        /* renamed from: m, reason: collision with root package name */
        public int f33860m;

        /* renamed from: i, reason: collision with root package name */
        public float f33856i = 4.0f;

        /* renamed from: h, reason: collision with root package name */
        public float f33855h = 3.0517578E-5f;

        /* renamed from: k, reason: collision with root package name */
        public int f33858k = 20;

        /* renamed from: j, reason: collision with root package name */
        public int f33857j = 3;

        public static float a(int i16) {
            return (1 << (i16 - 1)) * 1.9073486E-6f;
        }

        private int c() {
            return this.f33860m;
        }

        private int d() {
            return this.f33857j;
        }

        private int e() {
            return this.f33858k;
        }

        private static int f() {
            return 20;
        }

        private float g() {
            return this.f33855h;
        }

        public final Object clone() {
            return super.clone();
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f33859l == bVar.f33859l && this.f33860m == bVar.f33860m;
        }

        public final int hashCode() {
            return toString().hashCode();
        }

        public final String toString() {
            return "scale:" + this.f33859l + ", scaleLevel:" + this.f33860m;
        }

        private void a(float f16) {
            this.f33859l = f16;
        }

        private void b(float f16) {
            b bVar = new b();
            this.f33857j = bVar.f33860m;
            this.f33855h = f16 / bVar.a();
        }

        private void c(int i16) {
            this.f33857j = i16;
        }

        public final void a(int i16, float f16) {
            this.f33859l = f16;
            this.f33860m = i16;
        }

        private void a(b bVar) {
            this.f33855h = bVar.f33855h;
            this.f33856i = bVar.f33856i;
            this.f33857j = bVar.f33857j;
            this.f33858k = bVar.f33858k;
            this.f33859l = bVar.f33859l;
            this.f33860m = bVar.f33860m;
        }

        private float b() {
            return this.f33859l;
        }

        private void b(int i16) {
            this.f33858k = i16;
        }

        public final float a() {
            return this.f33859l / a(this.f33860m);
        }
    }

    public static class c implements Comparable<c> {

        /* renamed from: a, reason: collision with root package name */
        public long f33861a;

        /* renamed from: b, reason: collision with root package name */
        public long f33862b;

        /* renamed from: c, reason: collision with root package name */
        public long f33863c;

        public c() {
        }

        private int a(c cVar) {
            return (this.f33861a + "," + this.f33862b + "," + this.f33863c).compareTo(cVar.f33861a + "," + cVar.f33862b + "," + cVar.f33863c);
        }

        @Override // java.lang.Comparable
        public final /* synthetic */ int compareTo(c cVar) {
            c cVar2 = cVar;
            return (this.f33861a + "," + this.f33862b + "," + this.f33863c).compareTo(cVar2.f33861a + "," + cVar2.f33862b + "," + cVar2.f33863c);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && c.class == obj.getClass()) {
                c cVar = (c) obj;
                if (this.f33861a == cVar.f33861a && this.f33862b == cVar.f33862b && this.f33863c == cVar.f33863c) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(Long.valueOf(this.f33861a), Long.valueOf(this.f33862b), Long.valueOf(this.f33863c));
        }

        public final String toString() {
            return "MapTile{x=" + this.f33861a + ", y=" + this.f33862b + ", z=" + this.f33863c + '}';
        }

        public c(long j16, long j17, long j18) {
            this.f33861a = j16;
            this.f33862b = j17;
            this.f33863c = j18;
        }
    }

    public v(ne neVar) {
        this.f33838o = neVar;
        this.f33839p = neVar.f31947i;
    }

    private d A() {
        return this.f33841r;
    }

    private static byte[] B() {
        return null;
    }

    private void a(v vVar) {
        this.f33824a = vVar.f33824a;
        b bVar = this.f33825b;
        b bVar2 = vVar.f33825b;
        bVar.f33855h = bVar2.f33855h;
        bVar.f33856i = bVar2.f33856i;
        bVar.f33857j = bVar2.f33857j;
        bVar.f33858k = bVar2.f33858k;
        bVar.f33859l = bVar2.f33859l;
        bVar.f33860m = bVar2.f33860m;
        this.f33826c.set(vVar.f33826c);
        this.f33827d = vVar.f33827d;
        this.f33828e = vVar.f33828e;
        this.f33829f = vVar.f33829f;
        this.f33830g = vVar.f33830g;
        this.f33831h = vVar.f33831h;
        this.f33832i = vVar.f33832i;
        this.f33833j = vVar.f33833j;
        this.f33834k = vVar.f33834k;
        this.f33835l = vVar.f33835l;
        this.f33836m.setGeoPoint(vVar.f33836m);
        fu fuVar = this.f33840q;
        fu fuVar2 = vVar.f33840q;
        fuVar.a(fuVar2.f30905a, fuVar2.f30906b);
        this.f33837n = vVar.f33837n;
    }

    public static boolean b(int i16) {
        return i16 == 8 || i16 == 13 || i16 == 10;
    }

    private int c() {
        tk tkVar = this.f33839p;
        return tkVar == null ? this.f33824a : tkVar.u();
    }

    private float d() {
        return this.f33839p.s();
    }

    private double e() {
        return this.f33830g;
    }

    public static float f(float f16) {
        if (f16 < 16.0f) {
            return 40.0f;
        }
        if (f16 >= 16.0f && f16 < 17.0f) {
            return ((f16 - 16.0f) * 10.0f) + 40.0f;
        }
        if (f16 >= 17.0f && f16 < 18.0f) {
            return ((f16 - 17.0f) * 10.0f) + 50.0f;
        }
        if (f16 < 18.0f || f16 >= 19.0f) {
            return 75.0f;
        }
        return ((f16 - 18.0f) * 15.0f) + 60.0f;
    }

    private double g() {
        return this.f33832i;
    }

    private double h() {
        return this.f33833j;
    }

    private double i() {
        return this.f33835l;
    }

    private double j() {
        return this.f33834k;
    }

    private float k() {
        return this.f33839p.r();
    }

    private List<a> l() {
        return this.f33843t;
    }

    private void m() {
        this.f33843t.clear();
    }

    private int n() {
        return this.f33827d;
    }

    private double o() {
        return this.f33828e;
    }

    private double p() {
        return this.f33829f;
    }

    private float q() {
        return this.f33825b.f33859l;
    }

    private int r() {
        return this.f33825b.f33860m;
    }

    private float s() {
        return this.f33825b.a();
    }

    private int t() {
        return this.f33825b.f33857j;
    }

    private int u() {
        return this.f33825b.f33858k;
    }

    private static int v() {
        return 20;
    }

    private float w() {
        return this.f33825b.f33855h;
    }

    private GeoPoint x() {
        return this.f33836m;
    }

    private Rect y() {
        return this.f33837n;
    }

    private fu z() {
        return this.f33840q;
    }

    public final Object clone() {
        v vVar = (v) super.clone();
        vVar.f33826c = new Rect(this.f33826c);
        vVar.f33825b = (b) this.f33825b.clone();
        vVar.f33836m = new GeoPoint(this.f33836m);
        fu fuVar = this.f33840q;
        vVar.f33840q = new fu(fuVar.f30905a, fuVar.f30906b);
        return vVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return vVar.f33836m.equals(this.f33836m) && vVar.f33825b.equals(this.f33825b) && vVar.f33824a == this.f33824a;
    }

    public final int hashCode() {
        return toString().hashCode();
    }

    public final String toString() {
        StringBuilder sb6 = new StringBuilder("mapParam: ");
        sb6.append("center:" + this.f33836m.toString() + " ");
        sb6.append("mode:" + this.f33824a + " ");
        sb6.append("mapScale:" + this.f33825b.toString() + " ");
        StringBuilder sb7 = new StringBuilder("screenRect:");
        Rect rect = this.f33837n;
        sb7.append(rect != null ? rect.toString() : "null");
        sb7.append(" ");
        sb6.append(sb7.toString());
        return sb6.toString();
    }

    public static class d {

        /* renamed from: a, reason: collision with root package name */
        public float f33864a;

        /* renamed from: b, reason: collision with root package name */
        public float f33865b;

        public d(float f16, float f17) {
            this.f33864a = f16;
            this.f33865b = f17;
        }

        private void a(float f16, float f17) {
            this.f33864a = f16;
            this.f33865b = f17;
        }

        private float b() {
            return this.f33865b;
        }

        private float a() {
            return this.f33864a;
        }
    }

    private void b() {
        if (this.f33838o == null) {
            return;
        }
        this.f33836m = this.f33839p.o();
        int iQ = this.f33839p.q();
        float fP = this.f33839p.p();
        b bVar = this.f33825b;
        if (iQ != bVar.f33860m) {
            this.f33838o.f31949k.c(gf.f31015c);
        } else if (fP != bVar.f33859l) {
            this.f33838o.f31949k.c(gf.f31014b);
        }
        if (this.f33825b != null) {
            float fD = d(fP);
            if (fD < a()) {
                float f16 = f(fD);
                if (this.f33839p.r() > f16) {
                    b(f16);
                }
            }
            this.f33825b.a(iQ, fP);
        }
    }

    public static float d(float f16) {
        return ((float) (Math.log(f16) / Math.log(2.0d))) + 20.0f;
    }

    private double f() {
        return this.f33831h;
    }

    private int g(float f16) {
        tk tkVar = this.f33839p;
        if (tkVar != null) {
            tkVar.a(tkVar.new AnonymousClass193(f16));
        }
        this.f33825b.f33859l = f16;
        return gf.f31015c;
    }

    private void h(float f16) {
        float fD = d(f16);
        if (fD >= a()) {
            return;
        }
        float f17 = f(fD);
        if (this.f33839p.r() <= f17) {
            return;
        }
        b(f17);
    }

    private void i(float f16) {
        if (this.f33842s) {
            MapParamConstants.MAX_SKEW_ANGLE = f(f16);
        } else {
            MapParamConstants.MAX_SKEW_ANGLE = 40.0f;
        }
    }

    public final void e(int i16) {
        this.f33825b.f33857j = i16;
    }

    private void f(int i16) {
        double d16 = (1 << i16) * 256;
        this.f33827d = (int) d16;
        this.f33828e = d16 / 360.0d;
        this.f33829f = d16 / 6.283185307179586d;
    }

    public final void d(int i16) {
        this.f33825b.f33858k = i16;
    }

    public final int c(float f16) {
        int iQ;
        float fP;
        ne neVar;
        int i16 = gf.f31013a;
        b bVar = this.f33825b;
        float f17 = bVar.f33859l;
        int i17 = bVar.f33860m;
        Iterator<a> it = this.f33843t.iterator();
        while (it.hasNext()) {
            if (it.next().a(f16, f17)) {
                return i16;
            }
        }
        tk tkVar = this.f33839p;
        if (tkVar != null) {
            double d16 = f16;
            if (0 != tkVar.f33082e && (neVar = tkVar.f33087j) != null) {
                neVar.a(tkVar.new AnonymousClass191(d16));
            }
            fP = this.f33839p.p();
            iQ = this.f33839p.q();
        } else {
            iQ = i17;
            fP = f17;
        }
        this.f33825b.a(iQ, fP);
        if (iQ != i17) {
            i16 = gf.f31015c;
        } else if (fP != f17) {
            i16 = gf.f31014b;
        }
        if (AnonymousClass1.f33844a[i16 - 1] == 1) {
            double d17 = (1 << this.f33825b.f33860m) * 256;
            this.f33827d = (int) d17;
            this.f33828e = d17 / 360.0d;
            this.f33829f = d17 / 6.283185307179586d;
        }
        fu fuVarA = y.a(this, this.f33836m);
        this.f33840q.a(fuVarA.f30905a, fuVarA.f30906b);
        return i16;
    }

    public final void e(float f16) {
        b bVar = this.f33825b;
        b bVar2 = new b();
        bVar.f33857j = bVar2.f33860m;
        bVar.f33855h = f16 / bVar2.a();
    }

    private static float g(int i16) {
        return b.a(i16);
    }

    private void a(Rect rect, int i16, int i17) {
        this.f33837n = rect;
        this.f33826c = GeometryConstants.BOUNDARY_WORLD;
        c(13);
        a(0);
        a(i16, i17, false);
    }

    public final float b(float f16) {
        if (this.f33839p.r() == f16) {
            return f16;
        }
        i(a());
        float fMax = Math.max(0.0f, Math.min(MapParamConstants.MAX_SKEW_ANGLE, f16));
        double radians = Math.toRadians(f16);
        this.f33832i = Math.sin(radians);
        this.f33833j = Math.cos(radians);
        double d16 = 1.5707963267948966d - radians;
        this.f33835l = Math.cos(d16);
        this.f33834k = Math.sin(d16);
        this.f33839p.b(fMax);
        return fMax;
    }

    public final boolean a(int i16) {
        int iU;
        tk tkVar = this.f33839p;
        if (tkVar == null || (iU = tkVar.u()) == i16) {
            return false;
        }
        if (iU == 11) {
            this.f33838o.b(false);
        }
        if (i16 == 11) {
            this.f33838o.b(true);
        }
        this.f33824a = i16;
        this.f33839p.e(i16);
        this.f33839p.e(b(i16));
        LogUtil.b(kx.f31644g, "setMapStyle : styleId[" + i16 + "]");
        ne neVar = this.f33838o;
        if (neVar.f31958t) {
            neVar.K();
        }
        return true;
    }

    public final boolean c(int i16) {
        return c(b.a(i16)) == gf.f31015c;
    }

    private void b(a aVar) {
        if (aVar != null) {
            this.f33843t.remove(aVar);
        }
    }

    private boolean b(GeoPoint geoPoint) {
        int iWidth;
        int iHeight;
        int latitudeE6 = geoPoint.getLatitudeE6();
        int longitudeE6 = geoPoint.getLongitudeE6();
        int i16 = 1 << (20 - this.f33825b.f33860m);
        if (131072 > i16) {
            iWidth = ((this.f33837n.width() * 131072) - (this.f33837n.width() * i16)) / 2;
            iHeight = ((this.f33837n.height() * 131072) - (this.f33837n.height() * i16)) / 2;
        } else {
            iWidth = 0;
            iHeight = 0;
        }
        Rect rect = this.f33826c;
        int i17 = rect.left - iWidth;
        int i18 = rect.right + iWidth;
        int i19 = rect.top - iHeight;
        int i26 = rect.bottom + iHeight;
        if (latitudeE6 < i19) {
            latitudeE6 = i19;
        }
        if (latitudeE6 <= i26) {
            i26 = latitudeE6;
        }
        if (longitudeE6 < i17) {
            longitudeE6 = i17;
        }
        if (longitudeE6 <= i18) {
            i18 = longitudeE6;
        }
        GeoPoint geoPoint2 = new GeoPoint(i26, i18);
        tk tkVar = this.f33839p;
        tkVar.f33087j.a(tkVar.new AnonymousClass188(geoPoint2));
        return true;
    }

    public final float a(float f16) {
        if (this.f33839p.s() == f16) {
            return f16;
        }
        float f17 = f16 % 360.0f;
        double radians = Math.toRadians(f16);
        this.f33830g = Math.sin(radians);
        this.f33831h = Math.cos(radians);
        tk tkVar = this.f33839p;
        tkVar.a(tkVar.new AnonymousClass15(f17));
        return f17;
    }

    public final void a(a aVar) {
        if (this.f33843t.contains(aVar)) {
            return;
        }
        this.f33843t.add(aVar);
    }

    private boolean b(int i16, int i17) {
        int iWidth;
        int iHeight;
        int i18 = 1 << (20 - this.f33825b.f33860m);
        if (131072 > i18) {
            iWidth = ((this.f33837n.width() * 131072) - (this.f33837n.width() * i18)) / 2;
            iHeight = ((this.f33837n.height() * 131072) - (this.f33837n.height() * i18)) / 2;
        } else {
            iWidth = 0;
            iHeight = 0;
        }
        Rect rect = this.f33826c;
        int i19 = rect.left - iWidth;
        int i26 = rect.right + iWidth;
        int i27 = rect.top - iHeight;
        int i28 = rect.bottom + iHeight;
        if (i16 < i27) {
            i16 = i27;
        }
        if (i16 <= i28) {
            i28 = i16;
        }
        if (i17 < i19) {
            i17 = i19;
        }
        if (i17 <= i26) {
            i26 = i17;
        }
        GeoPoint geoPoint = new GeoPoint(i28, i26);
        tk tkVar = this.f33839p;
        tkVar.f33087j.a(tkVar.new AnonymousClass188(geoPoint));
        return true;
    }

    public final float a() {
        return d(this.f33825b.f33859l);
    }

    public final void a(Rect rect) {
        this.f33826c.set(rect);
    }

    private boolean a(GeoPoint geoPoint) {
        return a(geoPoint.getLatitudeE6(), geoPoint.getLongitudeE6(), true);
    }

    private boolean a(int i16, int i17) {
        return a(i16, i17, false);
    }

    private void a(double d16, double d17) {
        this.f33840q.a(d16, d17);
    }

    public final boolean a(float f16, float f17, boolean z16) {
        d dVar = this.f33841r;
        if (dVar == null) {
            this.f33841r = new d(f16, f17);
        } else {
            dVar.f33864a = f16;
            dVar.f33865b = f17;
        }
        this.f33838o.a(f16, f17, z16);
        return true;
    }

    private void a(boolean z16) {
        this.f33842s = z16;
    }

    public final boolean a(int i16, int i17, boolean z16) {
        int iWidth;
        int iHeight;
        int i18 = this.f33825b.f33860m;
        boolean z17 = true;
        int i19 = (1 << (20 - i18)) < 0 ? 0 : 20 - i18;
        if (131072 > i19) {
            iWidth = ((this.f33837n.width() * 131072) - (this.f33837n.width() * i19)) / 2;
            iHeight = ((this.f33837n.height() * 131072) - (this.f33837n.height() * i19)) / 2;
        } else {
            iWidth = 0;
            iHeight = 0;
        }
        Rect rect = this.f33826c;
        int i26 = rect.left - iWidth;
        int i27 = rect.right + iWidth;
        int i28 = rect.top - iHeight;
        int i29 = rect.bottom + iHeight;
        if (i16 < i28) {
            i16 = i28;
        }
        if (i16 <= i29) {
            i29 = i16;
        }
        if (i17 < i26) {
            i17 = i26;
        }
        if (i17 <= i27) {
            i27 = i17;
        }
        if (i29 == this.f33836m.getLatitudeE6() && i27 == this.f33836m.getLongitudeE6()) {
            z17 = false;
        }
        this.f33836m.setLatitudeE6(i29);
        this.f33836m.setLongitudeE6(i27);
        fu fuVarA = y.a(this, this.f33836m);
        a(fuVarA.f30905a, fuVarA.f30906b);
        this.f33839p.a(this.f33836m, z16);
        return z17;
    }
}
