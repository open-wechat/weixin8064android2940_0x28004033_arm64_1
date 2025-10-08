package ho0;

import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.moviecomposing.segments.CaptionItem;

/* loaded from: classes12.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final MJID f263558a;

    /* renamed from: b, reason: collision with root package name */
    public final CaptionItem f263559b;

    /* renamed from: c, reason: collision with root package name */
    public final MJTime f263560c;

    public m(MJID segmentID, CaptionItem captionItem, MJTime duration) {
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        kotlin.jvm.internal.o.g(captionItem, "captionItem");
        kotlin.jvm.internal.o.g(duration, "duration");
        this.f263558a = segmentID;
        this.f263559b = captionItem;
        this.f263560c = duration;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return kotlin.jvm.internal.o.b(this.f263558a, mVar.f263558a) && kotlin.jvm.internal.o.b(this.f263559b, mVar.f263559b) && kotlin.jvm.internal.o.b(this.f263560c, mVar.f263560c);
    }

    public int hashCode() {
        return (((this.f263558a.hashCode() * 31) + this.f263559b.hashCode()) * 31) + this.f263560c.hashCode();
    }

    public String toString() {
        return "TimbreIdentity(segmentID=" + this.f263558a + ", captionItem=" + this.f263559b + ", duration=" + this.f263560c + ')';
    }
}
