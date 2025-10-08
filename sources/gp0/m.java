package gp0;

import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final String f255124a;

    /* renamed from: b, reason: collision with root package name */
    public final float f255125b;

    public m(String filterID, float f16) {
        o.g(filterID, "filterID");
        this.f255124a = filterID;
        this.f255125b = f16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return o.b(this.f255124a, mVar.f255124a) && Float.compare(this.f255125b, mVar.f255125b) == 0;
    }

    public int hashCode() {
        return (this.f255124a.hashCode() * 31) + Float.hashCode(this.f255125b);
    }

    public String toString() {
        return "MJSegmentFilterInfo(filterID=" + this.f255124a + ", intensity=" + this.f255125b + ')';
    }
}
