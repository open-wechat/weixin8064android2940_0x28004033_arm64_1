package w2;

/* loaded from: classes12.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final h3.f f388590a;

    /* renamed from: b, reason: collision with root package name */
    public final h3.h f388591b;

    /* renamed from: c, reason: collision with root package name */
    public final long f388592c;

    /* renamed from: d, reason: collision with root package name */
    public final h3.n f388593d;

    /* renamed from: e, reason: collision with root package name */
    public final s f388594e;

    /* renamed from: f, reason: collision with root package name */
    public final h3.d f388595f;

    public p(h3.f fVar, h3.h hVar, long j16, h3.n nVar, s sVar, h3.d dVar, kotlin.jvm.internal.i iVar) {
        this.f388590a = fVar;
        this.f388591b = hVar;
        this.f388592c = j16;
        this.f388593d = nVar;
        this.f388594e = sVar;
        this.f388595f = dVar;
        if (i3.t.a(j16, i3.t.f266517c)) {
            return;
        }
        if (i3.t.c(j16) >= 0.0f) {
            return;
        }
        throw new IllegalStateException(("lineHeight can't be negative (" + i3.t.c(j16) + ')').toString());
    }

    public final p a(p pVar) {
        if (pVar == null) {
            return this;
        }
        long j16 = pVar.f388592c;
        if (i3.u.c(j16)) {
            j16 = this.f388592c;
        }
        long j17 = j16;
        h3.n nVar = pVar.f388593d;
        if (nVar == null) {
            nVar = this.f388593d;
        }
        h3.n nVar2 = nVar;
        h3.f fVar = pVar.f388590a;
        if (fVar == null) {
            fVar = this.f388590a;
        }
        h3.f fVar2 = fVar;
        h3.h hVar = pVar.f388591b;
        if (hVar == null) {
            hVar = this.f388591b;
        }
        h3.h hVar2 = hVar;
        s sVar = pVar.f388594e;
        s sVar2 = this.f388594e;
        s sVar3 = (sVar2 != null && sVar == null) ? sVar2 : sVar;
        h3.d dVar = pVar.f388595f;
        if (dVar == null) {
            dVar = this.f388595f;
        }
        return new p(fVar2, hVar2, j17, nVar2, sVar3, dVar, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return kotlin.jvm.internal.o.b(this.f388590a, pVar.f388590a) && kotlin.jvm.internal.o.b(this.f388591b, pVar.f388591b) && i3.t.a(this.f388592c, pVar.f388592c) && kotlin.jvm.internal.o.b(this.f388593d, pVar.f388593d) && kotlin.jvm.internal.o.b(this.f388594e, pVar.f388594e) && kotlin.jvm.internal.o.b(this.f388595f, pVar.f388595f);
    }

    public int hashCode() {
        h3.f fVar = this.f388590a;
        int iHashCode = (fVar != null ? Integer.hashCode(fVar.f258616a) : 0) * 31;
        h3.h hVar = this.f388591b;
        int iHashCode2 = (iHashCode + (hVar != null ? Integer.hashCode(hVar.f258621a) : 0)) * 31;
        i3.v[] vVarArr = i3.t.f266516b;
        int iHashCode3 = (iHashCode2 + Long.hashCode(this.f388592c)) * 31;
        h3.n nVar = this.f388593d;
        int iHashCode4 = (iHashCode3 + (nVar != null ? nVar.hashCode() : 0)) * 31;
        s sVar = this.f388594e;
        int iHashCode5 = (iHashCode4 + (sVar != null ? sVar.hashCode() : 0)) * 31;
        h3.d dVar = this.f388595f;
        return iHashCode5 + (dVar != null ? dVar.hashCode() : 0);
    }

    public String toString() {
        return "ParagraphStyle(textAlign=" + this.f388590a + ", textDirection=" + this.f388591b + ", lineHeight=" + ((Object) i3.t.d(this.f388592c)) + ", textIndent=" + this.f388593d + ", platformStyle=" + this.f388594e + ", lineHeightStyle=" + this.f388595f + ')';
    }
}
