package w2;

/* loaded from: classes12.dex */
public final class o1 {

    /* renamed from: d, reason: collision with root package name */
    public static final o1 f388586d = new o1(0, 0, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, 0, null, 262143, null);

    /* renamed from: a, reason: collision with root package name */
    public final g1 f388587a;

    /* renamed from: b, reason: collision with root package name */
    public final p f388588b;

    /* renamed from: c, reason: collision with root package name */
    public final u f388589c;

    /* JADX WARN: Illegal instructions before constructor call */
    public o1(g1 spanStyle, p paragraphStyle) {
        kotlin.jvm.internal.o.g(spanStyle, "spanStyle");
        kotlin.jvm.internal.o.g(paragraphStyle, "paragraphStyle");
        t tVar = spanStyle.f388534o;
        s sVar = paragraphStyle.f388594e;
        this(spanStyle, paragraphStyle, (tVar == null && sVar == null) ? null : new u(tVar, sVar));
    }

    public static o1 a(o1 o1Var, long j16, long j17, b3.r rVar, b3.p pVar, b3.q qVar, b3.h hVar, String str, long j18, h3.a aVar, h3.m mVar, d3.d dVar, long j19, h3.g gVar, a2.z0 z0Var, h3.f fVar, h3.h hVar2, long j26, h3.n nVar, int i16, Object obj) {
        h3.m mVar2;
        long j27;
        h3.g gVar2;
        h3.h hVar3;
        long j28;
        h3.l bVar;
        long jA = (i16 & 1) != 0 ? o1Var.f388587a.a() : j16;
        long j29 = (i16 & 2) != 0 ? o1Var.f388587a.f388521b : j17;
        b3.r rVar2 = (i16 & 4) != 0 ? o1Var.f388587a.f388522c : rVar;
        b3.p pVar2 = (i16 & 8) != 0 ? o1Var.f388587a.f388523d : pVar;
        b3.q qVar2 = (i16 & 16) != 0 ? o1Var.f388587a.f388524e : qVar;
        b3.h hVar4 = (i16 & 32) != 0 ? o1Var.f388587a.f388525f : hVar;
        String str2 = (i16 & 64) != 0 ? o1Var.f388587a.f388526g : str;
        long j36 = (i16 & 128) != 0 ? o1Var.f388587a.f388527h : j18;
        h3.a aVar2 = (i16 & 256) != 0 ? o1Var.f388587a.f388528i : aVar;
        h3.m mVar3 = (i16 & 512) != 0 ? o1Var.f388587a.f388529j : mVar;
        d3.d dVar2 = (i16 & 1024) != 0 ? o1Var.f388587a.f388530k : dVar;
        if ((i16 & 2048) != 0) {
            mVar2 = mVar3;
            j27 = o1Var.f388587a.f388531l;
        } else {
            mVar2 = mVar3;
            j27 = j19;
        }
        long j37 = j27;
        h3.g gVar3 = (i16 & 4096) != 0 ? o1Var.f388587a.f388532m : gVar;
        a2.z0 z0Var2 = (i16 & 8192) != 0 ? o1Var.f388587a.f388533n : z0Var;
        h3.f fVar2 = (i16 & 16384) != 0 ? o1Var.f388588b.f388590a : fVar;
        h3.h hVar5 = (i16 & 32768) != 0 ? o1Var.f388588b.f388591b : hVar2;
        if ((i16 & 65536) != 0) {
            hVar3 = hVar5;
            gVar2 = gVar3;
            j28 = o1Var.f388588b.f388592c;
        } else {
            gVar2 = gVar3;
            hVar3 = hVar5;
            j28 = j26;
        }
        h3.n nVar2 = (i16 & 131072) != 0 ? o1Var.f388588b.f388593d : nVar;
        long j38 = j28;
        g1 g1Var = o1Var.f388587a;
        long j39 = j36;
        if (a2.y.c(jA, g1Var.a())) {
            bVar = g1Var.f388520a;
        } else {
            int i17 = h3.l.f258624a;
            bVar = (jA > a2.y.f777j ? 1 : (jA == a2.y.f777j ? 0 : -1)) != 0 ? new h3.b(jA, null) : h3.j.f258622b;
        }
        g1 g1Var2 = new g1(bVar, j29, rVar2, pVar2, qVar2, hVar4, str2, j39, aVar2, mVar2, dVar2, j37, gVar2, z0Var2, g1Var.f388534o, (kotlin.jvm.internal.i) null);
        p pVar3 = o1Var.f388588b;
        return new o1(g1Var2, new p(fVar2, hVar3, j38, nVar2, pVar3.f388594e, pVar3.f388595f, null), o1Var.f388589c);
    }

    public final long b() {
        return this.f388587a.a();
    }

    public final o1 c(o1 o1Var) {
        return (o1Var == null || kotlin.jvm.internal.o.b(o1Var, f388586d)) ? this : new o1(this.f388587a.c(o1Var.f388587a), this.f388588b.a(o1Var.f388588b));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o1)) {
            return false;
        }
        o1 o1Var = (o1) obj;
        return kotlin.jvm.internal.o.b(this.f388587a, o1Var.f388587a) && kotlin.jvm.internal.o.b(this.f388588b, o1Var.f388588b) && kotlin.jvm.internal.o.b(this.f388589c, o1Var.f388589c);
    }

    public int hashCode() {
        int iHashCode = ((this.f388587a.hashCode() * 31) + this.f388588b.hashCode()) * 31;
        u uVar = this.f388589c;
        return iHashCode + (uVar != null ? uVar.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("TextStyle(color=");
        sb6.append((Object) a2.y.i(b()));
        sb6.append(", brush=");
        g1 g1Var = this.f388587a;
        sb6.append(g1Var.f388520a.d());
        sb6.append(", fontSize=");
        sb6.append((Object) i3.t.d(g1Var.f388521b));
        sb6.append(", fontWeight=");
        sb6.append(g1Var.f388522c);
        sb6.append(", fontStyle=");
        sb6.append(g1Var.f388523d);
        sb6.append(", fontSynthesis=");
        sb6.append(g1Var.f388524e);
        sb6.append(", fontFamily=");
        sb6.append(g1Var.f388525f);
        sb6.append(", fontFeatureSettings=");
        sb6.append(g1Var.f388526g);
        sb6.append(", letterSpacing=");
        sb6.append((Object) i3.t.d(g1Var.f388527h));
        sb6.append(", baselineShift=");
        sb6.append(g1Var.f388528i);
        sb6.append(", textGeometricTransform=");
        sb6.append(g1Var.f388529j);
        sb6.append(", localeList=");
        sb6.append(g1Var.f388530k);
        sb6.append(", background=");
        sb6.append((Object) a2.y.i(g1Var.f388531l));
        sb6.append(", textDecoration=");
        sb6.append(g1Var.f388532m);
        sb6.append(", shadow=");
        sb6.append(g1Var.f388533n);
        sb6.append(", textAlign=");
        p pVar = this.f388588b;
        sb6.append(pVar.f388590a);
        sb6.append(", textDirection=");
        sb6.append(pVar.f388591b);
        sb6.append(", lineHeight=");
        sb6.append((Object) i3.t.d(pVar.f388592c));
        sb6.append(", textIndent=");
        sb6.append(pVar.f388593d);
        sb6.append(", platformStyle=");
        sb6.append(this.f388589c);
        sb6.append("lineHeightStyle=");
        sb6.append(pVar.f388595f);
        sb6.append(')');
        return sb6.toString();
    }

    public o1(g1 spanStyle, p paragraphStyle, u uVar) {
        kotlin.jvm.internal.o.g(spanStyle, "spanStyle");
        kotlin.jvm.internal.o.g(paragraphStyle, "paragraphStyle");
        this.f388587a = spanStyle;
        this.f388588b = paragraphStyle;
        this.f388589c = uVar;
    }

    public o1(long j16, long j17, b3.r rVar, b3.p pVar, b3.q qVar, b3.h hVar, String str, long j18, h3.a aVar, h3.m mVar, d3.d dVar, long j19, h3.g gVar, a2.z0 z0Var, h3.f fVar, h3.h hVar2, long j26, h3.n nVar, int i16, kotlin.jvm.internal.i iVar) {
        long j27;
        long j28;
        long j29;
        long j36;
        long j37;
        h3.f fVar2;
        d3.d dVar2;
        h3.l bVar;
        if ((i16 & 1) != 0) {
            int i17 = a2.y.f778k;
            j27 = a2.y.f777j;
        } else {
            j27 = j16;
        }
        if ((i16 & 2) != 0) {
            i3.v[] vVarArr = i3.t.f266516b;
            j28 = i3.t.f266517c;
        } else {
            j28 = j17;
        }
        b3.r rVar2 = (i16 & 4) != 0 ? null : rVar;
        b3.p pVar2 = (i16 & 8) != 0 ? null : pVar;
        b3.q qVar2 = (i16 & 16) != 0 ? null : qVar;
        b3.h hVar3 = (i16 & 32) != 0 ? null : hVar;
        String str2 = (i16 & 64) != 0 ? null : str;
        if ((i16 & 128) != 0) {
            i3.v[] vVarArr2 = i3.t.f266516b;
            j29 = i3.t.f266517c;
        } else {
            j29 = j18;
        }
        h3.a aVar2 = (i16 & 256) != 0 ? null : aVar;
        h3.m mVar2 = (i16 & 512) != 0 ? null : mVar;
        d3.d dVar3 = (i16 & 1024) != 0 ? null : dVar;
        if ((i16 & 2048) != 0) {
            int i18 = a2.y.f778k;
            j36 = a2.y.f777j;
        } else {
            j36 = j19;
        }
        h3.g gVar2 = (i16 & 4096) != 0 ? null : gVar;
        a2.z0 z0Var2 = (i16 & 8192) != 0 ? null : z0Var;
        h3.f fVar3 = (i16 & 16384) != 0 ? null : fVar;
        h3.h hVar4 = (i16 & 32768) != 0 ? null : hVar2;
        if ((i16 & 65536) != 0) {
            i3.v[] vVarArr3 = i3.t.f266516b;
            j37 = i3.t.f266517c;
        } else {
            j37 = j26;
        }
        h3.n nVar2 = (i16 & 131072) != 0 ? null : nVar;
        int i19 = h3.l.f258624a;
        if (j27 != a2.y.f777j) {
            fVar2 = fVar3;
            dVar2 = dVar3;
            bVar = new h3.b(j27, null);
        } else {
            fVar2 = fVar3;
            dVar2 = dVar3;
            bVar = h3.j.f258622b;
        }
        this(new g1(bVar, j28, rVar2, pVar2, qVar2, hVar3, str2, j29, aVar2, mVar2, dVar2, j36, gVar2, z0Var2, (t) null, (kotlin.jvm.internal.i) null), new p(fVar2, hVar4, j37, nVar2, null, null, null), null);
    }
}
