package gd1;

/* loaded from: classes3.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f237547a;

    /* renamed from: b, reason: collision with root package name */
    public final String f237548b;

    public g(boolean z16, String realSrc) {
        kotlin.jvm.internal.o.g(realSrc, "realSrc");
        this.f237547a = z16;
        this.f237548b = realSrc;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f237547a == gVar.f237547a && kotlin.jvm.internal.o.b(this.f237548b, gVar.f237548b);
    }

    public int hashCode() {
        return (Boolean.hashCode(this.f237547a) * 31) + this.f237548b.hashCode();
    }

    public String toString() {
        return "DataSourceInfo(isHls=" + this.f237547a + ", realSrc=" + this.f237548b + ')';
    }
}
