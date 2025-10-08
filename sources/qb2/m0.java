package qb2;

/* loaded from: classes.dex */
public final class m0 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f334618a;

    /* renamed from: b, reason: collision with root package name */
    public final int f334619b;

    /* renamed from: c, reason: collision with root package name */
    public final int f334620c;

    /* renamed from: d, reason: collision with root package name */
    public final String f334621d;

    /* renamed from: e, reason: collision with root package name */
    public final xd2.b f334622e;

    public m0(boolean z16, int i16, int i17, String errMsg, xd2.b bVar) {
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        this.f334618a = z16;
        this.f334619b = i16;
        this.f334620c = i17;
        this.f334621d = errMsg;
        this.f334622e = bVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        return this.f334618a == m0Var.f334618a && this.f334619b == m0Var.f334619b && this.f334620c == m0Var.f334620c && kotlin.jvm.internal.o.b(this.f334621d, m0Var.f334621d) && kotlin.jvm.internal.o.b(this.f334622e, m0Var.f334622e);
    }

    public int hashCode() {
        int iHashCode = ((((((Boolean.hashCode(this.f334618a) * 31) + Integer.hashCode(this.f334619b)) * 31) + Integer.hashCode(this.f334620c)) * 31) + this.f334621d.hashCode()) * 31;
        xd2.b bVar = this.f334622e;
        return iHashCode + (bVar == null ? 0 : bVar.hashCode());
    }

    public String toString() {
        return "CloseLiveResult(success=" + this.f334618a + ", errCode=" + this.f334619b + ", errType=" + this.f334620c + ", errMsg=" + this.f334621d + ", anchorFinishInfo=" + this.f334622e + ')';
    }
}
