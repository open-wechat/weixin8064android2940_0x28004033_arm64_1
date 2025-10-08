package dp0;

import com.tencent.maas.base.MJID;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final MJID f215263a;

    /* renamed from: b, reason: collision with root package name */
    public final long f215264b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f215265c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f215266d;

    public h(MJID segmentID, long j16, boolean z16, boolean z17) {
        o.g(segmentID, "segmentID");
        this.f215263a = segmentID;
        this.f215264b = j16;
        this.f215265c = z16;
        this.f215266d = z17;
    }

    public static h a(h hVar, MJID segmentID, long j16, boolean z16, boolean z17, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            segmentID = hVar.f215263a;
        }
        if ((i16 & 2) != 0) {
            j16 = hVar.f215264b;
        }
        long j17 = j16;
        if ((i16 & 4) != 0) {
            z16 = hVar.f215265c;
        }
        boolean z18 = z16;
        if ((i16 & 8) != 0) {
            z17 = hVar.f215266d;
        }
        hVar.getClass();
        o.g(segmentID, "segmentID");
        return new h(segmentID, j17, z18, z17);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return o.b(this.f215263a, hVar.f215263a) && this.f215264b == hVar.f215264b && this.f215265c == hVar.f215265c && this.f215266d == hVar.f215266d;
    }

    public int hashCode() {
        return (((((this.f215263a.hashCode() * 31) + Long.hashCode(this.f215264b)) * 31) + Boolean.hashCode(this.f215265c)) * 31) + Boolean.hashCode(this.f215266d);
    }

    public String toString() {
        return "SimpleSegmentInfo(segmentID=" + this.f215263a + ", durationInMs=" + this.f215264b + ", isImage=" + this.f215265c + ", selected=" + this.f215266d + ')';
    }
}
