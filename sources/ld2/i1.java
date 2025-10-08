package ld2;

/* loaded from: classes3.dex */
public final class i1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f297675a;

    /* renamed from: b, reason: collision with root package name */
    public final long f297676b;

    /* renamed from: c, reason: collision with root package name */
    public final String f297677c;

    public i1(String comboId, long j16, String fromNickName) {
        kotlin.jvm.internal.o.g(comboId, "comboId");
        kotlin.jvm.internal.o.g(fromNickName, "fromNickName");
        this.f297675a = comboId;
        this.f297676b = j16;
        this.f297677c = fromNickName;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i1)) {
            return false;
        }
        i1 i1Var = (i1) obj;
        return kotlin.jvm.internal.o.b(this.f297675a, i1Var.f297675a) && this.f297676b == i1Var.f297676b && kotlin.jvm.internal.o.b(this.f297677c, i1Var.f297677c);
    }

    public int hashCode() {
        return (((this.f297675a.hashCode() * 31) + Long.hashCode(this.f297676b)) * 31) + this.f297677c.hashCode();
    }

    public String toString() {
        return "OvertimeCacheData(comboId=" + this.f297675a + ", offerTime=" + this.f297676b + ", fromNickName=" + this.f297677c + ')';
    }
}
