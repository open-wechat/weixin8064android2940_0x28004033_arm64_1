package vi0;

/* loaded from: classes9.dex */
public final class i0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f382021a;

    /* renamed from: b, reason: collision with root package name */
    public final String f382022b;

    /* renamed from: c, reason: collision with root package name */
    public final String f382023c;

    /* renamed from: d, reason: collision with root package name */
    public int f382024d;

    /* renamed from: e, reason: collision with root package name */
    public final int f382025e;

    /* renamed from: f, reason: collision with root package name */
    public final int f382026f;

    /* renamed from: g, reason: collision with root package name */
    public final String f382027g;

    /* renamed from: h, reason: collision with root package name */
    public final int f382028h;

    public i0(String key, String path, String title, int i16, int i17, int i18, String badgeId, int i19) {
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(badgeId, "badgeId");
        this.f382021a = key;
        this.f382022b = path;
        this.f382023c = title;
        this.f382024d = i16;
        this.f382025e = i17;
        this.f382026f = i18;
        this.f382027g = badgeId;
        this.f382028h = i19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        return kotlin.jvm.internal.o.b(this.f382021a, i0Var.f382021a) && kotlin.jvm.internal.o.b(this.f382022b, i0Var.f382022b) && kotlin.jvm.internal.o.b(this.f382023c, i0Var.f382023c) && this.f382024d == i0Var.f382024d && this.f382025e == i0Var.f382025e && this.f382026f == i0Var.f382026f && kotlin.jvm.internal.o.b(this.f382027g, i0Var.f382027g) && this.f382028h == i0Var.f382028h;
    }

    public int hashCode() {
        return (((((((((((((this.f382021a.hashCode() * 31) + this.f382022b.hashCode()) * 31) + this.f382023c.hashCode()) * 31) + Integer.hashCode(this.f382024d)) * 31) + Integer.hashCode(this.f382025e)) * 31) + Integer.hashCode(this.f382026f)) * 31) + this.f382027g.hashCode()) * 31) + Integer.hashCode(this.f382028h);
    }

    public String toString() {
        return "FilterInfo(key=" + this.f382021a + ", path=" + this.f382022b + ", title=" + this.f382023c + ", value=" + this.f382024d + ", bgRes=" + this.f382025e + ", order=" + this.f382026f + ", badgeId=" + this.f382027g + ", defaultValue=" + this.f382028h + ')';
    }
}
