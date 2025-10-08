package ge4;

/* loaded from: classes9.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final j f237818a;

    public a(j type) {
        kotlin.jvm.internal.o.g(type, "type");
        this.f237818a = type;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f237818a == ((a) obj).f237818a;
    }

    public int hashCode() {
        return this.f237818a.hashCode();
    }

    public String toString() {
        return "ConsumeError(type=" + this.f237818a + ')';
    }
}
