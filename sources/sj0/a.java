package sj0;

/* loaded from: classes10.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final Object f356742a;

    /* renamed from: b, reason: collision with root package name */
    public final b f356743b;

    public a(String str) {
        this.f356742a = str;
        this.f356743b = b.URI;
    }

    public boolean equals(Object obj) {
        Object obj2 = this.f356742a;
        if (obj2 != null) {
            if ((obj2 instanceof c) && (obj instanceof a)) {
                a aVar = (a) obj;
                if (aVar.f356742a instanceof c) {
                    return ((c) obj2).m().equals(((c) aVar.f356742a).m());
                }
            }
            if (obj instanceof a) {
                return obj2.equals(((a) obj).f356742a);
            }
        }
        return super.equals(obj);
    }

    public int hashCode() {
        Object obj = this.f356742a;
        return obj != null ? obj.hashCode() : super.hashCode();
    }

    public String toString() {
        Object obj = this.f356742a;
        return obj == null ? "" : obj instanceof c ? ((c) obj).m() : obj.toString();
    }

    public a(c cVar) {
        this.f356742a = cVar;
        this.f356743b = b.URI;
    }

    public a(String str, b bVar) {
        this.f356742a = str;
        this.f356743b = bVar;
    }
}
