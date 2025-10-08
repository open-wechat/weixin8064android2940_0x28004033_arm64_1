package i62;

/* loaded from: classes.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final long f267363a;

    /* renamed from: b, reason: collision with root package name */
    public final long f267364b;

    /* renamed from: c, reason: collision with root package name */
    public final int f267365c;

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.protobuf.g f267366d;

    public w(long j16, long j17, int i16, com.tencent.mm.protobuf.g gVar) {
        this.f267363a = j16;
        this.f267364b = j17;
        this.f267365c = i16;
        this.f267366d = gVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return this.f267363a == wVar.f267363a && this.f267364b == wVar.f267364b && this.f267365c == wVar.f267365c && kotlin.jvm.internal.o.b(this.f267366d, wVar.f267366d);
    }

    public int hashCode() {
        int iHashCode = ((((Long.hashCode(this.f267363a) * 31) + Long.hashCode(this.f267364b)) * 31) + Integer.hashCode(this.f267365c)) * 31;
        com.tencent.mm.protobuf.g gVar = this.f267366d;
        return iHashCode + (gVar == null ? 0 : gVar.hashCode());
    }

    public String toString() {
        return "FinderLiveModPromoteInfoReq(objectId=" + this.f267363a + ", liveId=" + this.f267364b + ", optType=" + this.f267365c + ", op_cmd_req_buf=" + this.f267366d + ')';
    }
}
