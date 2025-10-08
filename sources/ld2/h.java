package ld2;

/* loaded from: classes3.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final String f297648a;

    /* renamed from: b, reason: collision with root package name */
    public int f297649b;

    /* renamed from: c, reason: collision with root package name */
    public int f297650c;

    public h(String key, int i16, int i17, int i18, kotlin.jvm.internal.i iVar) {
        key = (i18 & 1) != 0 ? "" : key;
        i16 = (i18 & 2) != 0 ? 0 : i16;
        i17 = (i18 & 4) != 0 ? 0 : i17;
        kotlin.jvm.internal.o.g(key, "key");
        this.f297648a = key;
        this.f297649b = i16;
        this.f297650c = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return kotlin.jvm.internal.o.b(this.f297648a, hVar.f297648a) && this.f297649b == hVar.f297649b && this.f297650c == hVar.f297650c;
    }

    public int hashCode() {
        return (((this.f297648a.hashCode() * 31) + Integer.hashCode(this.f297649b)) * 31) + Integer.hashCode(this.f297650c);
    }

    public String toString() {
        return "CachePair(key=" + this.f297648a + ", value=" + this.f297649b + ", times=" + this.f297650c + ')';
    }
}
