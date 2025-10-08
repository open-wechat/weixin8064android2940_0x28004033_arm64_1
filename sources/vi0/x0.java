package vi0;

/* loaded from: classes3.dex */
public final class x0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f382112a;

    /* renamed from: b, reason: collision with root package name */
    public final String f382113b;

    /* renamed from: c, reason: collision with root package name */
    public final int f382114c;

    /* renamed from: d, reason: collision with root package name */
    public final int f382115d;

    /* renamed from: e, reason: collision with root package name */
    public final String f382116e;

    /* renamed from: f, reason: collision with root package name */
    public final int f382117f;

    /* renamed from: g, reason: collision with root package name */
    public final int f382118g;

    /* renamed from: h, reason: collision with root package name */
    public final String f382119h;

    public x0(String id6, String name, int i16, int i17, String makeupSubPath, int i18, int i19, String iconPath) {
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(makeupSubPath, "makeupSubPath");
        kotlin.jvm.internal.o.g(iconPath, "iconPath");
        this.f382112a = id6;
        this.f382113b = name;
        this.f382114c = i16;
        this.f382115d = i17;
        this.f382116e = makeupSubPath;
        this.f382117f = i18;
        this.f382118g = i19;
        this.f382119h = iconPath;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x0)) {
            return false;
        }
        x0 x0Var = (x0) obj;
        return kotlin.jvm.internal.o.b(this.f382112a, x0Var.f382112a) && kotlin.jvm.internal.o.b(this.f382113b, x0Var.f382113b) && this.f382114c == x0Var.f382114c && this.f382115d == x0Var.f382115d && kotlin.jvm.internal.o.b(this.f382116e, x0Var.f382116e) && this.f382117f == x0Var.f382117f && this.f382118g == x0Var.f382118g && kotlin.jvm.internal.o.b(this.f382119h, x0Var.f382119h);
    }

    public int hashCode() {
        return (((((((((((((this.f382112a.hashCode() * 31) + this.f382113b.hashCode()) * 31) + Integer.hashCode(this.f382114c)) * 31) + Integer.hashCode(this.f382115d)) * 31) + this.f382116e.hashCode()) * 31) + Integer.hashCode(this.f382117f)) * 31) + Integer.hashCode(this.f382118g)) * 31) + this.f382119h.hashCode();
    }

    public String toString() {
        return "MakeupSubInfo(id=" + this.f382112a + ", name=" + this.f382113b + ", bgRes=" + this.f382114c + ", order=" + this.f382115d + ", makeupSubPath=" + this.f382116e + ", objectType=" + this.f382117f + ", defaultValue=" + this.f382118g + ", iconPath=" + this.f382119h + ')';
    }
}
