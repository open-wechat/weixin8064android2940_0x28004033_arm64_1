package b05;

import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f10580a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10581b;

    /* renamed from: c, reason: collision with root package name */
    public final String f10582c;

    public a(String name, String light, String dark) {
        o.g(name, "name");
        o.g(light, "light");
        o.g(dark, "dark");
        this.f10580a = name;
        this.f10581b = light;
        this.f10582c = dark;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f10580a, aVar.f10580a) && o.b(this.f10581b, aVar.f10581b) && o.b(this.f10582c, aVar.f10582c);
    }

    public int hashCode() {
        return (((this.f10580a.hashCode() * 31) + this.f10581b.hashCode()) * 31) + this.f10582c.hashCode();
    }

    public String toString() {
        return "WeUIColorToken(name=" + this.f10580a + ", light=" + this.f10581b + ", dark=" + this.f10582c + ')';
    }
}
