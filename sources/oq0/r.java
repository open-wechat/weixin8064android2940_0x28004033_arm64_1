package oq0;

import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTimeRange;
import java.util.Objects;

/* loaded from: classes12.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final MJID f321415a;

    /* renamed from: b, reason: collision with root package name */
    public final MJTimeRange f321416b;

    public r(MJID segmentID, MJTimeRange timeRange) {
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        kotlin.jvm.internal.o.g(timeRange, "timeRange");
        this.f321415a = segmentID;
        this.f321416b = timeRange;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return kotlin.jvm.internal.o.b(this.f321415a.value(), rVar.f321415a.value()) && kotlin.jvm.internal.o.b(o.c(this.f321416b), o.c(rVar.f321416b));
    }

    public int hashCode() {
        return Objects.hash(this.f321415a.value(), o.c(this.f321416b));
    }
}
