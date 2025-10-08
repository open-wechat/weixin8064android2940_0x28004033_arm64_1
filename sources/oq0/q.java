package oq0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.k0;

/* loaded from: classes12.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public k0 f321411a;

    /* renamed from: b, reason: collision with root package name */
    public final MJTimeRange f321412b;

    /* renamed from: c, reason: collision with root package name */
    public p f321413c;

    /* renamed from: d, reason: collision with root package name */
    public MJTime f321414d;

    public q(k0 k0Var, MJTimeRange timeRange, p pVar, MJTime mJTime) {
        kotlin.jvm.internal.o.g(timeRange, "timeRange");
        this.f321411a = k0Var;
        this.f321412b = timeRange;
        this.f321413c = pVar;
        this.f321414d = mJTime;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return kotlin.jvm.internal.o.b(this.f321411a, qVar.f321411a) && kotlin.jvm.internal.o.b(this.f321412b, qVar.f321412b) && kotlin.jvm.internal.o.b(this.f321413c, qVar.f321413c) && kotlin.jvm.internal.o.b(this.f321414d, qVar.f321414d);
    }

    public int hashCode() {
        k0 k0Var = this.f321411a;
        int iHashCode = (((k0Var == null ? 0 : k0Var.hashCode()) * 31) + this.f321412b.hashCode()) * 31;
        p pVar = this.f321413c;
        int iHashCode2 = (iHashCode + (pVar == null ? 0 : pVar.hashCode())) * 31;
        MJTime mJTime = this.f321414d;
        return iHashCode2 + (mJTime != null ? mJTime.hashCode() : 0);
    }

    public String toString() {
        return "ThumbnailData(taskID=" + this.f321411a + ", timeRange=" + this.f321412b + ", thumbnailInfo=" + this.f321413c + ", timeStamp=" + this.f321414d + ')';
    }
}
