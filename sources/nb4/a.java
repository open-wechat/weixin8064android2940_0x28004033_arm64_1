package nb4;

/* loaded from: classes13.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public int f309641a;

    /* renamed from: b, reason: collision with root package name */
    public int f309642b;

    /* renamed from: c, reason: collision with root package name */
    public int f309643c;

    /* renamed from: d, reason: collision with root package name */
    public int f309644d;

    /* renamed from: e, reason: collision with root package name */
    public int f309645e;

    /* renamed from: f, reason: collision with root package name */
    public int f309646f;

    /* renamed from: g, reason: collision with root package name */
    public int f309647g;

    public a(int i16, int i17, int i18, int i19, int i26, int i27, int i28) {
        this.f309641a = i16;
        this.f309642b = i17;
        this.f309643c = i18;
        this.f309644d = i19;
        this.f309645e = i26;
        this.f309646f = i27;
        this.f309647g = i28;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f309641a == aVar.f309641a && this.f309642b == aVar.f309642b && this.f309643c == aVar.f309643c && this.f309644d == aVar.f309644d && this.f309645e == aVar.f309645e && this.f309646f == aVar.f309646f && this.f309647g == aVar.f309647g;
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.f309641a) * 31) + Integer.hashCode(this.f309642b)) * 31) + Integer.hashCode(this.f309643c)) * 31) + Integer.hashCode(this.f309644d)) * 31) + Integer.hashCode(this.f309645e)) * 31) + Integer.hashCode(this.f309646f)) * 31) + Integer.hashCode(this.f309647g);
    }

    public String toString() {
        return "MaterialCacheInfo(width=" + this.f309641a + ", height=" + this.f309642b + ", rotate=" + this.f309643c + ", cropLeft=" + this.f309644d + ", cropTop=" + this.f309645e + ", cropRight=" + this.f309646f + ", cropBottom=" + this.f309647g + ')';
    }
}
