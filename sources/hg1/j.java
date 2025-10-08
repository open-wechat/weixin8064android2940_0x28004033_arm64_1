package hg1;

/* loaded from: classes9.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final com.tencent.mm.protobuf.f f261369a;

    /* renamed from: b, reason: collision with root package name */
    public final int f261370b;

    /* renamed from: c, reason: collision with root package name */
    public final int f261371c;

    /* renamed from: d, reason: collision with root package name */
    public final String f261372d;

    public j(com.tencent.mm.protobuf.f fVar, int i16, int i17, String errMsg) {
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        this.f261369a = fVar;
        this.f261370b = i16;
        this.f261371c = i17;
        this.f261372d = errMsg;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return kotlin.jvm.internal.o.b(this.f261369a, jVar.f261369a) && this.f261370b == jVar.f261370b && this.f261371c == jVar.f261371c && kotlin.jvm.internal.o.b(this.f261372d, jVar.f261372d);
    }

    public int hashCode() {
        com.tencent.mm.protobuf.f fVar = this.f261369a;
        return ((((((fVar == null ? 0 : fVar.hashCode()) * 31) + Integer.hashCode(this.f261370b)) * 31) + Integer.hashCode(this.f261371c)) * 31) + this.f261372d.hashCode();
    }

    public String toString() {
        return "CgiBack(resp=" + this.f261369a + ", errType=" + this.f261370b + ", errCode=" + this.f261371c + ", errMsg=" + this.f261372d + ')';
    }
}
