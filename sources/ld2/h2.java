package ld2;

/* loaded from: classes3.dex */
public final class h2 {

    /* renamed from: a, reason: collision with root package name */
    public final long f297672a;

    /* renamed from: b, reason: collision with root package name */
    public final xd2.m f297673b;

    public h2(long j16, xd2.m mVar) {
        this.f297672a = j16;
        this.f297673b = mVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h2)) {
            return false;
        }
        h2 h2Var = (h2) obj;
        return this.f297672a == h2Var.f297672a && kotlin.jvm.internal.o.b(this.f297673b, h2Var.f297673b);
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.f297672a) * 31;
        xd2.m mVar = this.f297673b;
        return iHashCode + (mVar == null ? 0 : mVar.hashCode());
    }

    public String toString() {
        return "LoadMoreInfo(loadMoreCostMs=" + this.f297672a + ", firstLiveData=" + this.f297673b + ')';
    }

    public /* synthetic */ h2(long j16, xd2.m mVar, int i16, kotlin.jvm.internal.i iVar) {
        this((i16 & 1) != 0 ? 0L : j16, (i16 & 2) != 0 ? null : mVar);
    }
}
