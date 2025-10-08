package va5;

import kotlinx.coroutines.q2;

/* loaded from: classes14.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final long f380716a;

    /* renamed from: b, reason: collision with root package name */
    public final wa5.e f380717b;

    /* renamed from: c, reason: collision with root package name */
    public final int f380718c;

    /* renamed from: d, reason: collision with root package name */
    public q2 f380719d;

    /* renamed from: e, reason: collision with root package name */
    public p f380720e;

    /* renamed from: f, reason: collision with root package name */
    public int f380721f;

    /* renamed from: g, reason: collision with root package name */
    public int f380722g;

    /* renamed from: h, reason: collision with root package name */
    public final l f380723h;

    public m(long j16, wa5.e srcRect, int i16, kotlin.jvm.internal.i iVar) {
        kotlin.jvm.internal.o.g(srcRect, "srcRect");
        this.f380716a = j16;
        this.f380717b = srcRect;
        this.f380718c = i16;
        this.f380723h = new l();
    }

    public final void a() {
        b(null, 0, false);
    }

    public final void b(p pVar, int i16, boolean z16) {
        if (kotlin.jvm.internal.o.b(pVar, this.f380720e)) {
            return;
        }
        this.f380720e = pVar;
        this.f380721f = i16;
        l lVar = this.f380723h;
        if (pVar != null && z16) {
            lVar.getClass();
            int i17 = xk5.f.f424581b;
            lVar.f380713a = System.nanoTime() - xk5.f.f424580a;
            lVar.a(0.0f);
            lVar.f380715c = 0;
            return;
        }
        if (lVar.f380714b < 1.0f) {
            int i18 = xk5.f.f424581b;
            lVar.f380713a = System.nanoTime() - xk5.f.f424580a;
            lVar.a(1.0f);
            lVar.f380715c = 255;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m.class != obj.getClass()) {
            return false;
        }
        m mVar = (m) obj;
        int i16 = wa5.c.f390231c;
        return ((this.f380716a > mVar.f380716a ? 1 : (this.f380716a == mVar.f380716a ? 0 : -1)) == 0) && kotlin.jvm.internal.o.b(this.f380717b, mVar.f380717b) && this.f380718c == mVar.f380718c;
    }

    public int hashCode() {
        int i16 = wa5.c.f390231c;
        return (((Long.hashCode(this.f380716a) * 31) + this.f380717b.hashCode()) * 31) + this.f380718c;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("Tile(coordinate=");
        sb6.append(wa5.d.b(this.f380716a));
        sb6.append(",srcRect=");
        wa5.e eVar = this.f380717b;
        sb6.append(wa5.f.b(eVar));
        sb6.append(",srcSize=");
        sb6.append(eVar.f390236c - eVar.f390234a);
        sb6.append('x');
        sb6.append(eVar.f390237d - eVar.f390235b);
        sb6.append(",state=");
        int i16 = t.f380735c;
        int i17 = this.f380722g;
        String str = "UNKNOWN";
        sb6.append(i17 != 0 ? i17 != 1 ? i17 != 2 ? i17 != 3 ? "UNKNOWN" : "ERROR" : "LOADED" : "LOADING" : "NONE");
        sb6.append(",from=");
        int i18 = q.f380727b;
        int i19 = this.f380721f;
        if (i19 == 1) {
            str = "MEMORY_CACHE";
        } else if (i19 == 2) {
            str = "LOCAL";
        }
        sb6.append(str);
        sb6.append(",sampleSize=");
        sb6.append(this.f380718c);
        sb6.append(",bitmap=");
        sb6.append(this.f380720e);
        sb6.append(')');
        return sb6.toString();
    }
}
