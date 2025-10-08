package xb5;

/* loaded from: classes5.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final int f422267a;

    /* renamed from: b, reason: collision with root package name */
    public final String f422268b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f422269c;

    public c(int i16, String title, boolean z16, int i17, kotlin.jvm.internal.i iVar) {
        z16 = (i17 & 4) != 0 ? false : z16;
        kotlin.jvm.internal.o.g(title, "title");
        this.f422267a = i16;
        this.f422268b = title;
        this.f422269c = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f422267a == cVar.f422267a && kotlin.jvm.internal.o.b(this.f422268b, cVar.f422268b) && this.f422269c == cVar.f422269c;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f422267a) * 31) + this.f422268b.hashCode()) * 31) + Boolean.hashCode(this.f422269c);
    }

    public String toString() {
        return "EffectInfo(beautyId=" + this.f422267a + ", title=" + this.f422268b + ", isBothSides=" + this.f422269c + ')';
    }
}
