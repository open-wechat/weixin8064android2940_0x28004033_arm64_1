package va5;

/* loaded from: classes5.dex */
public final class k {

    /* renamed from: a */
    public final d f380710a;

    /* renamed from: b */
    public final c f380711b;

    /* renamed from: c */
    public final oh5.g f380712c;

    public k(d imageSource, c cVar) {
        kotlin.jvm.internal.o.g(imageSource, "imageSource");
        this.f380710a = imageSource;
        this.f380711b = cVar;
        this.f380712c = oh5.h.a(new j(this));
    }

    public final String a() {
        return (String) ((oh5.n) this.f380712c).getValue();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return kotlin.jvm.internal.o.b(this.f380710a, kVar.f380710a) && kotlin.jvm.internal.o.b(this.f380711b, kVar.f380711b);
    }

    public int hashCode() {
        int iHashCode = this.f380710a.hashCode() * 31;
        c cVar = this.f380711b;
        return iHashCode + (cVar == null ? 0 : cVar.hashCode());
    }

    public String toString() {
        return "SubsamplingImage(imageSource=" + this.f380710a + ", imageInfo=" + this.f380711b + ')';
    }
}
