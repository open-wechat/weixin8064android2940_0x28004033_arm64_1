package nq0;

import com.tencent.maas.base.MJID;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final MJID f313308a;

    /* renamed from: b, reason: collision with root package name */
    public final int f313309b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f313310c;

    public b(MJID segmentID, int i16, boolean z16) {
        o.g(segmentID, "segmentID");
        this.f313308a = segmentID;
        this.f313309b = i16;
        this.f313310c = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!o.b(b.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        o.e(obj, "null cannot be cast to non-null type com.tencent.mm.mj_publisher.finder.movie_composing.timeline.mutation.TimelineMutationEntry");
        b bVar = (b) obj;
        return o.b(this.f313308a, bVar.f313308a) && this.f313309b == bVar.f313309b && this.f313310c == bVar.f313310c;
    }

    public int hashCode() {
        return this.f313308a.hashCode();
    }

    public String toString() {
        return "TimelineMutationEntry(segmentID=" + this.f313308a + ", indexPath=" + this.f313309b + ", isVisualClipChanged=" + this.f313310c + ')';
    }
}
