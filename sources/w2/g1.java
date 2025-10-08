package w2;

/* loaded from: classes12.dex */
public final class g1 {

    /* renamed from: a, reason: collision with root package name */
    public final h3.l f388520a;

    /* renamed from: b, reason: collision with root package name */
    public final long f388521b;

    /* renamed from: c, reason: collision with root package name */
    public final b3.r f388522c;

    /* renamed from: d, reason: collision with root package name */
    public final b3.p f388523d;

    /* renamed from: e, reason: collision with root package name */
    public final b3.q f388524e;

    /* renamed from: f, reason: collision with root package name */
    public final b3.h f388525f;

    /* renamed from: g, reason: collision with root package name */
    public final String f388526g;

    /* renamed from: h, reason: collision with root package name */
    public final long f388527h;

    /* renamed from: i, reason: collision with root package name */
    public final h3.a f388528i;

    /* renamed from: j, reason: collision with root package name */
    public final h3.m f388529j;

    /* renamed from: k, reason: collision with root package name */
    public final d3.d f388530k;

    /* renamed from: l, reason: collision with root package name */
    public final long f388531l;

    /* renamed from: m, reason: collision with root package name */
    public final h3.g f388532m;

    /* renamed from: n, reason: collision with root package name */
    public final a2.z0 f388533n;

    /* renamed from: o, reason: collision with root package name */
    public final t f388534o;

    public g1(h3.l lVar, long j16, b3.r rVar, b3.p pVar, b3.q qVar, b3.h hVar, String str, long j17, h3.a aVar, h3.m mVar, d3.d dVar, long j18, h3.g gVar, a2.z0 z0Var, t tVar, kotlin.jvm.internal.i iVar) {
        this.f388520a = lVar;
        this.f388521b = j16;
        this.f388522c = rVar;
        this.f388523d = pVar;
        this.f388524e = qVar;
        this.f388525f = hVar;
        this.f388526g = str;
        this.f388527h = j17;
        this.f388528i = aVar;
        this.f388529j = mVar;
        this.f388530k = dVar;
        this.f388531l = j18;
        this.f388532m = gVar;
        this.f388533n = z0Var;
        this.f388534o = tVar;
    }

    public final long a() {
        return this.f388520a.a();
    }

    public final boolean b(g1 other) {
        kotlin.jvm.internal.o.g(other, "other");
        if (this == other) {
            return true;
        }
        return i3.t.a(this.f388521b, other.f388521b) && kotlin.jvm.internal.o.b(this.f388522c, other.f388522c) && kotlin.jvm.internal.o.b(this.f388523d, other.f388523d) && kotlin.jvm.internal.o.b(this.f388524e, other.f388524e) && kotlin.jvm.internal.o.b(this.f388525f, other.f388525f) && kotlin.jvm.internal.o.b(this.f388526g, other.f388526g) && i3.t.a(this.f388527h, other.f388527h) && kotlin.jvm.internal.o.b(this.f388528i, other.f388528i) && kotlin.jvm.internal.o.b(this.f388529j, other.f388529j) && kotlin.jvm.internal.o.b(this.f388530k, other.f388530k) && a2.y.c(this.f388531l, other.f388531l) && kotlin.jvm.internal.o.b(this.f388534o, other.f388534o);
    }

    public final g1 c(g1 g1Var) {
        if (g1Var == null) {
            return this;
        }
        h3.l lVarB = this.f388520a.b(g1Var.f388520a);
        b3.h hVar = g1Var.f388525f;
        if (hVar == null) {
            hVar = this.f388525f;
        }
        b3.h hVar2 = hVar;
        long j16 = g1Var.f388521b;
        if (i3.u.c(j16)) {
            j16 = this.f388521b;
        }
        long j17 = j16;
        b3.r rVar = g1Var.f388522c;
        if (rVar == null) {
            rVar = this.f388522c;
        }
        b3.r rVar2 = rVar;
        b3.p pVar = g1Var.f388523d;
        if (pVar == null) {
            pVar = this.f388523d;
        }
        b3.p pVar2 = pVar;
        b3.q qVar = g1Var.f388524e;
        if (qVar == null) {
            qVar = this.f388524e;
        }
        b3.q qVar2 = qVar;
        String str = g1Var.f388526g;
        if (str == null) {
            str = this.f388526g;
        }
        String str2 = str;
        long j18 = g1Var.f388527h;
        if (i3.u.c(j18)) {
            j18 = this.f388527h;
        }
        long j19 = j18;
        h3.a aVar = g1Var.f388528i;
        if (aVar == null) {
            aVar = this.f388528i;
        }
        h3.a aVar2 = aVar;
        h3.m mVar = g1Var.f388529j;
        if (mVar == null) {
            mVar = this.f388529j;
        }
        h3.m mVar2 = mVar;
        d3.d dVar = g1Var.f388530k;
        if (dVar == null) {
            dVar = this.f388530k;
        }
        d3.d dVar2 = dVar;
        int i16 = a2.y.f778k;
        long j26 = a2.y.f777j;
        long j27 = g1Var.f388531l;
        long j28 = (j27 > j26 ? 1 : (j27 == j26 ? 0 : -1)) != 0 ? j27 : this.f388531l;
        h3.g gVar = g1Var.f388532m;
        if (gVar == null) {
            gVar = this.f388532m;
        }
        h3.g gVar2 = gVar;
        a2.z0 z0Var = g1Var.f388533n;
        if (z0Var == null) {
            z0Var = this.f388533n;
        }
        a2.z0 z0Var2 = z0Var;
        t tVar = this.f388534o;
        return new g1(lVarB, j17, rVar2, pVar2, qVar2, hVar2, str2, j19, aVar2, mVar2, dVar2, j28, gVar2, z0Var2, tVar == null ? g1Var.f388534o : tVar, (kotlin.jvm.internal.i) null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g1)) {
            return false;
        }
        g1 g1Var = (g1) obj;
        if (b(g1Var)) {
            if (kotlin.jvm.internal.o.b(this.f388520a, g1Var.f388520a) && kotlin.jvm.internal.o.b(this.f388532m, g1Var.f388532m) && kotlin.jvm.internal.o.b(this.f388533n, g1Var.f388533n)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long jA = a();
        int i16 = a2.y.f778k;
        int iHashCode = Long.hashCode(jA) * 31;
        a2.r rVarD = this.f388520a.d();
        int iHashCode2 = (iHashCode + (rVarD != null ? rVarD.hashCode() : 0)) * 31;
        i3.v[] vVarArr = i3.t.f266516b;
        int iHashCode3 = (iHashCode2 + Long.hashCode(this.f388521b)) * 31;
        b3.r rVar = this.f388522c;
        int i17 = (iHashCode3 + (rVar != null ? rVar.f11487d : 0)) * 31;
        b3.p pVar = this.f388523d;
        int iHashCode4 = (i17 + (pVar != null ? Integer.hashCode(pVar.f11478a) : 0)) * 31;
        b3.q qVar = this.f388524e;
        int iHashCode5 = (iHashCode4 + (qVar != null ? Integer.hashCode(qVar.f11479a) : 0)) * 31;
        b3.h hVar = this.f388525f;
        int iHashCode6 = (iHashCode5 + (hVar != null ? hVar.hashCode() : 0)) * 31;
        String str = this.f388526g;
        int iHashCode7 = (((iHashCode6 + (str != null ? str.hashCode() : 0)) * 31) + Long.hashCode(this.f388527h)) * 31;
        h3.a aVar = this.f388528i;
        int iHashCode8 = (iHashCode7 + (aVar != null ? Float.hashCode(aVar.f258606a) : 0)) * 31;
        h3.m mVar = this.f388529j;
        int iHashCode9 = (iHashCode8 + (mVar != null ? mVar.hashCode() : 0)) * 31;
        d3.d dVar = this.f388530k;
        int iHashCode10 = (((iHashCode9 + (dVar != null ? dVar.hashCode() : 0)) * 31) + Long.hashCode(this.f388531l)) * 31;
        h3.g gVar = this.f388532m;
        int i18 = (iHashCode10 + (gVar != null ? gVar.f258620a : 0)) * 31;
        a2.z0 z0Var = this.f388533n;
        int iHashCode11 = (i18 + (z0Var != null ? z0Var.hashCode() : 0)) * 31;
        t tVar = this.f388534o;
        return iHashCode11 + (tVar != null ? tVar.hashCode() : 0);
    }

    public String toString() {
        return "SpanStyle(color=" + ((Object) a2.y.i(a())) + ", brush=" + this.f388520a.d() + ", fontSize=" + ((Object) i3.t.d(this.f388521b)) + ", fontWeight=" + this.f388522c + ", fontStyle=" + this.f388523d + ", fontSynthesis=" + this.f388524e + ", fontFamily=" + this.f388525f + ", fontFeatureSettings=" + this.f388526g + ", letterSpacing=" + ((Object) i3.t.d(this.f388527h)) + ", baselineShift=" + this.f388528i + ", textGeometricTransform=" + this.f388529j + ", localeList=" + this.f388530k + ", background=" + ((Object) a2.y.i(this.f388531l)) + ", textDecoration=" + this.f388532m + ", shadow=" + this.f388533n + ", platformStyle=" + this.f388534o + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public g1(long j16, long j17, b3.r rVar, b3.p pVar, b3.q qVar, b3.h hVar, String str, long j18, h3.a aVar, h3.m mVar, d3.d dVar, long j19, h3.g gVar, a2.z0 z0Var, int i16, kotlin.jvm.internal.i iVar) {
        long j26;
        long j27;
        long j28;
        long j29;
        if ((i16 & 1) != 0) {
            int i17 = a2.y.f778k;
            j26 = a2.y.f777j;
        } else {
            j26 = j16;
        }
        if ((i16 & 2) != 0) {
            i3.v[] vVarArr = i3.t.f266516b;
            j27 = i3.t.f266517c;
        } else {
            j27 = j17;
        }
        b3.r rVar2 = (i16 & 4) != 0 ? null : rVar;
        b3.p pVar2 = (i16 & 8) != 0 ? null : pVar;
        b3.q qVar2 = (i16 & 16) != 0 ? null : qVar;
        b3.h hVar2 = (i16 & 32) != 0 ? null : hVar;
        String str2 = (i16 & 64) != 0 ? null : str;
        if ((i16 & 128) != 0) {
            i3.v[] vVarArr2 = i3.t.f266516b;
            j28 = i3.t.f266517c;
        } else {
            j28 = j18;
        }
        h3.a aVar2 = (i16 & 256) != 0 ? null : aVar;
        h3.m mVar2 = (i16 & 512) != 0 ? null : mVar;
        d3.d dVar2 = (i16 & 1024) != 0 ? null : dVar;
        if ((i16 & 2048) != 0) {
            int i18 = a2.y.f778k;
            j29 = a2.y.f777j;
        } else {
            j29 = j19;
        }
        this(j26, j27, rVar2, pVar2, qVar2, hVar2, str2, j28, aVar2, mVar2, dVar2, j29, (i16 & 4096) != 0 ? null : gVar, (i16 & 8192) != 0 ? null : z0Var, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public g1(long j16, long j17, b3.r rVar, b3.p pVar, b3.q qVar, b3.h hVar, String str, long j18, h3.a aVar, h3.m mVar, d3.d dVar, long j19, h3.g gVar, a2.z0 z0Var, kotlin.jvm.internal.i iVar) {
        this((j16 > a2.y.f777j ? 1 : (j16 == a2.y.f777j ? 0 : -1)) != 0 ? new h3.b(j16, null) : h3.j.f258622b, j17, rVar, pVar, qVar, hVar, str, j18, aVar, mVar, dVar, j19, gVar, z0Var, (t) null, (kotlin.jvm.internal.i) null);
        int i16 = h3.l.f258624a;
    }
}
