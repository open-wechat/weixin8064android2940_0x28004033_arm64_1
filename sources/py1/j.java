package py1;

import java.io.Serializable;

/* loaded from: classes9.dex */
public final class j implements Serializable {

    /* renamed from: d, reason: collision with root package name */
    public String f331833d;

    /* renamed from: e, reason: collision with root package name */
    public final long f331834e;

    /* renamed from: f, reason: collision with root package name */
    public final int f331835f;

    /* renamed from: g, reason: collision with root package name */
    public final int f331836g;

    public j(String resName, long j16, int i16, int i17) {
        kotlin.jvm.internal.o.g(resName, "resName");
        this.f331833d = resName;
        this.f331834e = j16;
        this.f331835f = i16;
        this.f331836g = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return kotlin.jvm.internal.o.b(this.f331833d, jVar.f331833d) && this.f331834e == jVar.f331834e && this.f331835f == jVar.f331835f && this.f331836g == jVar.f331836g;
    }

    public int hashCode() {
        return (((((this.f331833d.hashCode() * 31) + Long.hashCode(this.f331834e)) * 31) + Integer.hashCode(this.f331835f)) * 31) + Integer.hashCode(this.f331836g);
    }

    public String toString() {
        return "ReportItem(resName=" + this.f331833d + ", cost=" + this.f331834e + ", resType=" + this.f331835f + ", resId=" + this.f331836g + ')';
    }
}
