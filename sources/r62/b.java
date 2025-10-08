package r62;

import wq4.g21;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a */
    public final g21 f342815a;

    /* renamed from: b */
    public final int f342816b;

    public b(g21 g21Var, int i16) {
        this.f342815a = g21Var;
        this.f342816b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return kotlin.jvm.internal.o.b(this.f342815a, bVar.f342815a) && this.f342816b == bVar.f342816b;
    }

    public int hashCode() {
        g21 g21Var = this.f342815a;
        return ((g21Var == null ? 0 : g21Var.hashCode()) * 31) + Integer.hashCode(this.f342816b);
    }

    public String toString() {
        return "FinderGetLiveMsgRespWrapper(resp=" + this.f342815a + ", reqVisitorRoleType=" + this.f342816b + ')';
    }

    public /* synthetic */ b(g21 g21Var, int i16, int i17, kotlin.jvm.internal.i iVar) {
        this(g21Var, (i17 & 2) != 0 ? 4 : i16);
    }
}
