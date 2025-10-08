package c2;

import a2.u;
import i3.s;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public i3.f f19067a;

    /* renamed from: b, reason: collision with root package name */
    public s f19068b;

    /* renamed from: c, reason: collision with root package name */
    public u f19069c;

    /* renamed from: d, reason: collision with root package name */
    public long f19070d;

    public a(i3.f fVar, s sVar, u uVar, long j16, int i16, kotlin.jvm.internal.i iVar) {
        fVar = (i16 & 1) != 0 ? e.f19078a : fVar;
        sVar = (i16 & 2) != 0 ? s.Ltr : sVar;
        uVar = (i16 & 4) != 0 ? new l() : uVar;
        if ((i16 & 8) != 0) {
            int i17 = z1.k.f441027d;
            j16 = z1.k.f441025b;
        }
        this.f19067a = fVar;
        this.f19068b = sVar;
        this.f19069c = uVar;
        this.f19070d = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f19067a, aVar.f19067a) && this.f19068b == aVar.f19068b && o.b(this.f19069c, aVar.f19069c) && z1.k.a(this.f19070d, aVar.f19070d);
    }

    public int hashCode() {
        int iHashCode = ((((this.f19067a.hashCode() * 31) + this.f19068b.hashCode()) * 31) + this.f19069c.hashCode()) * 31;
        long j16 = this.f19070d;
        int i16 = z1.k.f441027d;
        return iHashCode + Long.hashCode(j16);
    }

    public String toString() {
        return "DrawParams(density=" + this.f19067a + ", layoutDirection=" + this.f19068b + ", canvas=" + this.f19069c + ", size=" + ((Object) z1.k.f(this.f19070d)) + ')';
    }
}
