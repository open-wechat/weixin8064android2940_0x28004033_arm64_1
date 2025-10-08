package os0;

import java.util.Arrays;

/* loaded from: classes6.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final String f321910a;

    /* renamed from: b, reason: collision with root package name */
    public final String f321911b;

    /* renamed from: c, reason: collision with root package name */
    public final int[] f321912c;

    public j(String segmentId, String localPath, int[] timeMsRangeOfSegment) {
        kotlin.jvm.internal.o.g(segmentId, "segmentId");
        kotlin.jvm.internal.o.g(localPath, "localPath");
        kotlin.jvm.internal.o.g(timeMsRangeOfSegment, "timeMsRangeOfSegment");
        this.f321910a = segmentId;
        this.f321911b = localPath;
        this.f321912c = timeMsRangeOfSegment;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return kotlin.jvm.internal.o.b(this.f321910a, jVar.f321910a) && kotlin.jvm.internal.o.b(this.f321911b, jVar.f321911b) && kotlin.jvm.internal.o.b(this.f321912c, jVar.f321912c);
    }

    public int hashCode() {
        return (((this.f321910a.hashCode() * 31) + this.f321911b.hashCode()) * 31) + Arrays.hashCode(this.f321912c);
    }

    public String toString() {
        return "SegmentItemDataJumpSecondCutApp(segmentId=" + this.f321910a + ", localPath=" + this.f321911b + ", timeMsRangeOfSegment=" + Arrays.toString(this.f321912c) + ')';
    }
}
