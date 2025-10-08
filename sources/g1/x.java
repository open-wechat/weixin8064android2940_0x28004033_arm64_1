package g1;

import f1.u1;

/* loaded from: classes12.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public final u1 f234889a;

    /* renamed from: b, reason: collision with root package name */
    public final long f234890b;

    public x(u1 u1Var, long j16, kotlin.jvm.internal.i iVar) {
        this.f234889a = u1Var;
        this.f234890b = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return this.f234889a == xVar.f234889a && z1.e.a(this.f234890b, xVar.f234890b);
    }

    public int hashCode() {
        int iHashCode = this.f234889a.hashCode() * 31;
        int i16 = z1.e.f441010e;
        return iHashCode + Long.hashCode(this.f234890b);
    }

    public String toString() {
        return "SelectionHandleInfo(handle=" + this.f234889a + ", position=" + ((Object) z1.e.h(this.f234890b)) + ')';
    }
}
