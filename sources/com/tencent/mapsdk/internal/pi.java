package com.tencent.mapsdk.internal;

import android.graphics.Bitmap;
import android.graphics.RectF;
import com.tencent.map.lib.models.GeoPoint;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.internal.pj;
import com.tencent.mm.plugin.appbrand.jsapi.u5;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes11.dex */
public final class pi extends pj implements pj.a {

    /* renamed from: a */
    public static final int f32034a = 1;

    /* renamed from: b */
    public static final int f32035b = 16;

    /* renamed from: c */
    public static final int f32036c = 256;

    /* renamed from: d */
    public static final int f32037d = 4096;

    /* renamed from: e */
    public static final int f32038e = 65536;
    public boolean A;
    public final AtomicInteger B;
    public boolean C;
    public boolean D;
    public boolean E;
    public int F;
    public int G;
    public boolean H;
    public final qx I;

    /* renamed from: J */
    public boolean f32039J;
    private RectF Y;
    private int Z;

    /* renamed from: aa */
    private int f32040aa;

    /* renamed from: ab */
    private int f32041ab;

    /* renamed from: ac */
    private int f32042ac;

    /* renamed from: ad */
    private boolean f32043ad;

    /* renamed from: f */
    public String f32044f;

    /* renamed from: g */
    public String f32045g;

    /* renamed from: h */
    public Bitmap[] f32046h;

    /* renamed from: i */
    public double f32047i;

    /* renamed from: j */
    public double f32048j;

    /* renamed from: k */
    public int f32049k;

    /* renamed from: l */
    public int f32050l;

    /* renamed from: m */
    public final String f32051m;

    /* renamed from: n */
    public float f32052n;

    /* renamed from: o */
    public float f32053o;

    /* renamed from: p */
    public boolean f32054p;

    /* renamed from: q */
    public final AtomicInteger f32055q;

    /* renamed from: r */
    public float f32056r;

    /* renamed from: s */
    public float f32057s;

    /* renamed from: t */
    public float f32058t;

    /* renamed from: u */
    public float f32059u;

    /* renamed from: v */
    public float f32060v;

    /* renamed from: w */
    public float f32061w;

    /* renamed from: x */
    public float f32062x;

    /* renamed from: y */
    public boolean f32063y;

    /* renamed from: z */
    public boolean f32064z;

    /* JADX WARN: Illegal instructions before constructor call */
    public pi(qx qxVar, qy qyVar) {
        String strA = qyVar.a();
        Object obj = qyVar.A;
        this(qxVar, strA, obj == null ? "" : obj.toString(), qyVar.f32542i, qyVar.f32544k, qyVar.f32545l, qyVar.f32550q, qyVar.f32551r, qyVar.f32543j);
    }

    private float A() {
        return this.f32058t;
    }

    private float B() {
        return this.f32059u;
    }

    private boolean C() {
        return this.f32043ad;
    }

    private int D() {
        return this.F;
    }

    private int E() {
        return this.G;
    }

    private boolean F() {
        return this.f32039J;
    }

    private void a(int i16, int i17) {
        if (this.Z == i16 && this.f32040aa == i17) {
            return;
        }
        this.Z = i16;
        this.f32040aa = i17;
        float f16 = this.f32049k / i16;
        float f17 = this.f32050l / i17;
        this.Y = new RectF(f16, -f17, 0.0f, -0.0f);
        float f18 = this.f32052n - f16;
        this.f32052n = f18;
        float f19 = this.f32053o - f17;
        this.f32053o = f19;
        int i18 = this.Z;
        float f26 = (-i18) * f18;
        this.f32056r = f26;
        this.f32057s = i18 + f26;
        int i19 = this.f32040aa;
        float f27 = i19 * f19;
        this.f32058t = f27;
        this.f32059u = f27 - i19;
    }

    private void c(int i16) {
        this.I.f32114m = i16;
    }

    private double e() {
        return this.f32047i;
    }

    private double f() {
        return this.f32048j;
    }

    private boolean g() {
        return this.H;
    }

    private boolean h() {
        if (this.f32055q.get() > 0) {
            this.f32054p = true;
            this.f32055q.set(0);
        }
        return this.f32054p;
    }

    private boolean i() {
        if (this.B.get() > 0) {
            this.A = true;
            this.B.set(0);
        }
        return this.A;
    }

    private String j() {
        return this.f32045g;
    }

    private int k() {
        return this.I.a();
    }

    private float l() {
        return this.f32052n;
    }

    private float m() {
        return this.f32053o;
    }

    private float n() {
        return this.f32060v;
    }

    private float o() {
        return this.f32061w;
    }

    private float p() {
        return this.f32062x;
    }

    private boolean q() {
        return this.f32063y;
    }

    private boolean r() {
        return this.C;
    }

    private boolean s() {
        return this.f32064z;
    }

    private boolean t() {
        return this.D;
    }

    private boolean u() {
        return this.E;
    }

    private RectF v() {
        return new RectF(this.Y);
    }

    private String w() {
        return this.f32044f;
    }

    private String x() {
        return this.f32051m;
    }

    private float y() {
        return this.f32056r;
    }

    private float z() {
        return this.f32057s;
    }

    @Override // com.tencent.mapsdk.internal.pj.a
    public final boolean b() {
        return true;
    }

    public final void d(boolean z16) {
        this.E = z16;
        LogUtil.b(kx.f31644g, "setAvoidMarker = ".concat(String.valueOf(z16)));
        a(true);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof pi) && this.I.a() == ((pi) obj).I.a();
    }

    public final int hashCode() {
        return String.valueOf(this.I.a()).hashCode() + u5.CTRL_INDEX;
    }

    private void b(int i16, int i17) {
        this.f32049k = i16;
        this.f32050l = i17;
        a(true);
    }

    private void e(boolean z16) {
        this.H = z16;
    }

    private void f(boolean z16) {
        this.f32063y = z16;
    }

    private void g(boolean z16) {
        this.C = z16;
    }

    private void j(boolean z16) {
        a(this.f32039J != z16);
        this.f32039J = z16;
    }

    private void e(int i16) {
        this.F = i16;
    }

    private void f(int i16) {
        this.G = i16;
    }

    public final void c(boolean z16) {
        this.D = z16;
        LogUtil.b(kx.f31644g, "setAvoidPoi = ".concat(String.valueOf(z16)));
        a(true);
    }

    private Bitmap d(int i16) {
        Bitmap[] bitmapArr = this.f32046h;
        if (bitmapArr == null) {
            return null;
        }
        if (i16 >= 0 && i16 < bitmapArr.length) {
            return bitmapArr[i16];
        }
        return bitmapArr[0];
    }

    private void h(boolean z16) {
        this.f32064z = z16;
        a(true);
    }

    private void i(boolean z16) {
        this.f32043ad = z16;
    }

    public final void b(boolean z16) {
        if (z16) {
            this.B.incrementAndGet();
        }
        this.A = z16;
        if (z16) {
            return;
        }
        this.f32045g = this.f32044f;
    }

    @Override // com.tencent.mapsdk.internal.pj.a
    public final String c() {
        return this.f32044f;
    }

    private void b(float f16, float f17) {
        this.f32061w = f16;
        this.f32062x = f17;
        a(true);
    }

    @Override // com.tencent.mapsdk.internal.pj.a
    public final synchronized Bitmap d() {
        return d(this.N);
    }

    private pi(qx qxVar, String str, String str2, GeoPoint geoPoint, float f16, float f17, int i16, int i17, Bitmap... bitmapArr) {
        this.f32041ab = 0;
        this.f32052n = 0.5f;
        this.f32053o = 0.5f;
        this.f32054p = false;
        this.f32055q = new AtomicInteger(0);
        this.f32056r = 0.0f;
        this.f32057s = 0.0f;
        this.f32058t = 0.0f;
        this.f32059u = 0.0f;
        this.f32060v = 1.0f;
        this.f32042ac = 0;
        this.f32061w = 1.0f;
        this.f32062x = 1.0f;
        this.f32063y = false;
        this.f32064z = true;
        this.A = false;
        this.B = new AtomicInteger(0);
        this.C = true;
        this.D = false;
        this.E = false;
        this.f32043ad = true;
        this.H = false;
        this.I = qxVar;
        a(this);
        this.f32051m = str2;
        this.f32052n = f16;
        this.f32053o = f17;
        this.f32049k = i16;
        this.f32050l = i17;
        if (geoPoint != null) {
            this.f32047i = geoPoint.getLongitudeE6() / 1000000.0d;
            this.f32048j = geoPoint.getLatitudeE6() / 1000000.0d;
        }
        a(str, bitmapArr);
    }

    @Override // com.tencent.mapsdk.internal.pj
    public final synchronized void b(int i16) {
        this.f32041ab = i16;
        a(true);
        b(true);
        Bitmap bitmapD = d(i16);
        if (bitmapD != null) {
            int width = bitmapD.getWidth();
            int height = bitmapD.getHeight();
            if (this.Z != width || this.f32040aa != height) {
                a(width, height);
            }
        }
        super.b(i16);
    }

    private void a(GeoPoint geoPoint) {
        if (geoPoint != null) {
            double d16 = this.f32063y ? 1.0d : 1000000.0d;
            this.f32047i = geoPoint.getLongitudeE6() / d16;
            this.f32048j = geoPoint.getLatitudeE6() / d16;
            a(true);
        }
    }

    public final void a(boolean z16) {
        if (z16) {
            this.f32055q.incrementAndGet();
        }
        this.f32054p = z16;
    }

    public final synchronized void a(String str, Bitmap... bitmapArr) {
        if (bitmapArr == null) {
            return;
        }
        a(true);
        b(true);
        this.f32044f = str;
        this.f32046h = bitmapArr;
        int i16 = this.f32041ab;
        if (i16 < 0 || i16 >= bitmapArr.length) {
            this.f32041ab = 0;
        }
        Bitmap bitmap = bitmapArr[this.f32041ab];
        if (bitmap != null) {
            a(bitmap.getWidth(), bitmapArr[this.f32041ab].getHeight());
        }
    }

    public final void a(float f16, float f17) {
        this.f32052n = f16;
        this.f32053o = f17;
        a(this.Z, this.f32040aa);
        a(true);
    }

    public final void a(float f16) {
        this.f32060v = f16;
        a(true);
    }

    public final void a(int i16) {
        this.f32042ac = i16;
        a(true);
    }

    public final float a() {
        return this.f32043ad ? 360 - this.f32042ac : this.f32042ac;
    }

    public final void a(qy qyVar) {
        a(qyVar.f32546m);
        a(qyVar.f32544k, qyVar.f32545l);
        a(qyVar.f32548o);
        this.f32063y = qyVar.f32554u;
        this.C = qyVar.f32555v;
        c(qyVar.f32557x);
        d(qyVar.f32558y);
        this.f32043ad = qyVar.f32559z;
        this.f32064z = qyVar.f32547n;
        a(true);
        this.F = qyVar.f32553t;
        this.G = qyVar.f32552s;
    }
}
