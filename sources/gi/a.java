package gi;

/* loaded from: classes14.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f247228a;

    /* renamed from: b, reason: collision with root package name */
    public final b f247229b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f247230c;

    public a(int i16, b bVar, Object obj) {
        this.f247228a = i16;
        this.f247229b = bVar;
        this.f247230c = obj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f247228a != aVar.f247228a || !this.f247229b.equals(aVar.f247229b)) {
            return false;
        }
        Object obj2 = this.f247230c;
        Object obj3 = aVar.f247230c;
        return (obj2 == null || obj2.equals(obj3)) && (obj3 == null || obj3.equals(obj2));
    }

    public int hashCode() {
        return (this.f247229b.hashCode() << 31) + this.f247228a;
    }
}
