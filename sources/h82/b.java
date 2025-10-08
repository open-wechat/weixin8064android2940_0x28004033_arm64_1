package h82;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f259813a;

    /* renamed from: b, reason: collision with root package name */
    public final String f259814b;

    /* renamed from: c, reason: collision with root package name */
    public final String f259815c;

    public b(String f_color_png, String f_darkmode_png, String f_lightmode_png) {
        kotlin.jvm.internal.o.g(f_color_png, "f_color_png");
        kotlin.jvm.internal.o.g(f_darkmode_png, "f_darkmode_png");
        kotlin.jvm.internal.o.g(f_lightmode_png, "f_lightmode_png");
        this.f259813a = f_color_png;
        this.f259814b = f_darkmode_png;
        this.f259815c = f_lightmode_png;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return kotlin.jvm.internal.o.b(this.f259813a, bVar.f259813a) && kotlin.jvm.internal.o.b(this.f259814b, bVar.f259814b) && kotlin.jvm.internal.o.b(this.f259815c, bVar.f259815c);
    }

    public int hashCode() {
        return (((this.f259813a.hashCode() * 31) + this.f259814b.hashCode()) * 31) + this.f259815c.hashCode();
    }

    public String toString() {
        return "GestureIconStatus(f_color_png=" + this.f259813a + ", f_darkmode_png=" + this.f259814b + ", f_lightmode_png=" + this.f259815c + ')';
    }
}
