package ii0;

import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final vh0.e f270157a;

    /* renamed from: b, reason: collision with root package name */
    public final int f270158b;

    public f(vh0.e liveQosInfo, int i16) {
        o.g(liveQosInfo, "liveQosInfo");
        this.f270157a = liveQosInfo;
        this.f270158b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return o.b(this.f270157a, fVar.f270157a) && this.f270158b == fVar.f270158b;
    }

    public int hashCode() {
        return (this.f270157a.hashCode() * 31) + Integer.hashCode(this.f270158b);
    }

    public String toString() {
        return "FLVQualitySample(liveQosInfo=" + this.f270157a + ", blockCnt=" + this.f270158b + ')';
    }
}
