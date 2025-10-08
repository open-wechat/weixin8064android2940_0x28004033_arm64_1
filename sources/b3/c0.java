package b3;

/* loaded from: classes12.dex */
public final class c0 {

    /* renamed from: a, reason: collision with root package name */
    public final h f11454a;

    /* renamed from: b, reason: collision with root package name */
    public final r f11455b;

    /* renamed from: c, reason: collision with root package name */
    public final int f11456c;

    /* renamed from: d, reason: collision with root package name */
    public final int f11457d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f11458e;

    public c0(h hVar, r rVar, int i16, int i17, Object obj, kotlin.jvm.internal.i iVar) {
        this.f11454a = hVar;
        this.f11455b = rVar;
        this.f11456c = i16;
        this.f11457d = i17;
        this.f11458e = obj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        if (!kotlin.jvm.internal.o.b(this.f11454a, c0Var.f11454a) || !kotlin.jvm.internal.o.b(this.f11455b, c0Var.f11455b)) {
            return false;
        }
        if (this.f11456c == c0Var.f11456c) {
            return (this.f11457d == c0Var.f11457d) && kotlin.jvm.internal.o.b(this.f11458e, c0Var.f11458e);
        }
        return false;
    }

    public int hashCode() {
        h hVar = this.f11454a;
        int iHashCode = (((((((hVar == null ? 0 : hVar.hashCode()) * 31) + this.f11455b.f11487d) * 31) + Integer.hashCode(this.f11456c)) * 31) + Integer.hashCode(this.f11457d)) * 31;
        Object obj = this.f11458e;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        String str;
        StringBuilder sb6 = new StringBuilder("TypefaceRequest(fontFamily=");
        sb6.append(this.f11454a);
        sb6.append(", fontWeight=");
        sb6.append(this.f11455b);
        sb6.append(", fontStyle=");
        int i16 = this.f11456c;
        if (i16 == 0) {
            str = "Normal";
        } else {
            str = i16 == 1 ? "Italic" : "Invalid";
        }
        sb6.append((Object) str);
        sb6.append(", fontSynthesis=");
        sb6.append((Object) q.a(this.f11457d));
        sb6.append(", resourceLoaderCacheKey=");
        sb6.append(this.f11458e);
        sb6.append(')');
        return sb6.toString();
    }
}
