package ln0;

import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final int f298819a;

    /* renamed from: b, reason: collision with root package name */
    public final String f298820b;

    /* renamed from: c, reason: collision with root package name */
    public final String f298821c;

    public d(int i16, String lens, String supportLevel) {
        o.g(lens, "lens");
        o.g(supportLevel, "supportLevel");
        this.f298819a = i16;
        this.f298820b = lens;
        this.f298821c = supportLevel;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f298819a == dVar.f298819a && o.b(this.f298820b, dVar.f298820b) && o.b(this.f298821c, dVar.f298821c);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f298819a) * 31) + this.f298820b.hashCode()) * 31) + this.f298821c.hashCode();
    }

    public String toString() {
        return "CameraInfo(id=" + this.f298819a + ", lens=" + this.f298820b + ", supportLevel=" + this.f298821c + ')';
    }
}
