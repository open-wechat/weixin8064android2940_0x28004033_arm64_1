package sf2;

/* loaded from: classes2.dex */
public final class q6 {

    /* renamed from: a, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f355543a;

    /* renamed from: b, reason: collision with root package name */
    public int f355544b;

    /* renamed from: c, reason: collision with root package name */
    public long f355545c;

    /* renamed from: d, reason: collision with root package name */
    public long f355546d;

    /* renamed from: e, reason: collision with root package name */
    public int f355547e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f355548f;

    public q6(com.tencent.mm.protobuf.g gVar, int i16, long j16, long j17, int i17, com.tencent.mm.protobuf.g gVar2, int i18, kotlin.jvm.internal.i iVar) {
        gVar = (i18 & 1) != 0 ? null : gVar;
        i16 = (i18 & 2) != 0 ? -1 : i16;
        j16 = (i18 & 4) != 0 ? 0L : j16;
        j17 = (i18 & 8) != 0 ? 0L : j17;
        i17 = (i18 & 16) != 0 ? -1 : i17;
        gVar2 = (i18 & 32) != 0 ? null : gVar2;
        this.f355543a = gVar;
        this.f355544b = i16;
        this.f355545c = j16;
        this.f355546d = j17;
        this.f355547e = i17;
        this.f355548f = gVar2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q6)) {
            return false;
        }
        q6 q6Var = (q6) obj;
        return kotlin.jvm.internal.o.b(this.f355543a, q6Var.f355543a) && this.f355544b == q6Var.f355544b && this.f355545c == q6Var.f355545c && this.f355546d == q6Var.f355546d && this.f355547e == q6Var.f355547e && kotlin.jvm.internal.o.b(this.f355548f, q6Var.f355548f);
    }

    public int hashCode() {
        com.tencent.mm.protobuf.g gVar = this.f355543a;
        int iHashCode = (((((((((gVar == null ? 0 : gVar.hashCode()) * 31) + Integer.hashCode(this.f355544b)) * 31) + Long.hashCode(this.f355545c)) * 31) + Long.hashCode(this.f355546d)) * 31) + Integer.hashCode(this.f355547e)) * 31;
        com.tencent.mm.protobuf.g gVar2 = this.f355548f;
        return iHashCode + (gVar2 != null ? gVar2.hashCode() : 0);
    }

    public String toString() {
        return "TopicCollectionReqArgs(lastBuffer=" + this.f355543a + ", topicType=" + this.f355544b + ", fromObjectId=" + this.f355545c + ", topicId=" + this.f355546d + ", rollDir=" + this.f355547e + ", topicBuffer=" + this.f355548f + ')';
    }
}
