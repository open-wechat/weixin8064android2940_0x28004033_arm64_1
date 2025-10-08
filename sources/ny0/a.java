package ny0;

import iy0.j;

/* loaded from: classes11.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final j f315295a;

    /* renamed from: b, reason: collision with root package name */
    public final j f315296b;

    /* renamed from: c, reason: collision with root package name */
    public final long f315297c;

    public a(j jVar, j jVar2, long j16) {
        this.f315295a = jVar;
        this.f315296b = jVar2;
        this.f315297c = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        j jVar = aVar.f315296b;
        j jVar2 = this.f315296b;
        if (jVar2 == null) {
            if (jVar != null) {
                return false;
            }
        } else if (!jVar2.equals(jVar)) {
            return false;
        }
        j jVar3 = aVar.f315295a;
        j jVar4 = this.f315295a;
        if (jVar4 == null) {
            if (jVar3 != null) {
                return false;
            }
        } else if (!jVar4.equals(jVar3)) {
            return false;
        }
        return this.f315297c == aVar.f315297c;
    }

    public int hashCode() {
        j jVar = this.f315296b;
        int iHashCode = ((jVar == null ? 0 : jVar.hashCode()) + 31) * 31;
        j jVar2 = this.f315295a;
        int iHashCode2 = jVar2 != null ? jVar2.hashCode() : 0;
        long j16 = this.f315297c;
        return ((iHashCode + iHashCode2) * 31) + ((int) (j16 ^ (j16 >>> 32)));
    }
}
