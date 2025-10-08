package uq1;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final com.tencent.mm.protobuf.f f374784a;

    /* renamed from: b, reason: collision with root package name */
    public final int f374785b;

    /* renamed from: c, reason: collision with root package name */
    public final int f374786c;

    /* renamed from: d, reason: collision with root package name */
    public final String f374787d;

    public d(com.tencent.mm.protobuf.f fVar, int i16, int i17, String errMsg) {
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        this.f374784a = fVar;
        this.f374785b = i16;
        this.f374786c = i17;
        this.f374787d = errMsg;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return kotlin.jvm.internal.o.b(this.f374784a, dVar.f374784a) && this.f374785b == dVar.f374785b && this.f374786c == dVar.f374786c && kotlin.jvm.internal.o.b(this.f374787d, dVar.f374787d);
    }

    public int hashCode() {
        com.tencent.mm.protobuf.f fVar = this.f374784a;
        return ((((((fVar == null ? 0 : fVar.hashCode()) * 31) + Integer.hashCode(this.f374785b)) * 31) + Integer.hashCode(this.f374786c)) * 31) + this.f374787d.hashCode();
    }

    public String toString() {
        return "CgiBack(resp=" + this.f374784a + ", errType=" + this.f374785b + ", errCode=" + this.f374786c + ", errMsg=" + this.f374787d + ')';
    }
}
