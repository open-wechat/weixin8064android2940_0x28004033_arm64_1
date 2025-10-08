package va5;

/* loaded from: classes5.dex */
public final class e implements d {

    /* renamed from: a, reason: collision with root package name */
    public final f f380705a;

    /* renamed from: b, reason: collision with root package name */
    public final String f380706b;

    public e(f imageSource) {
        kotlin.jvm.internal.o.g(imageSource, "imageSource");
        this.f380705a = imageSource;
        this.f380706b = ((b) imageSource).f380700b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        return kotlin.jvm.internal.o.b(this.f380705a, ((e) obj).f380705a);
    }

    public int hashCode() {
        return this.f380705a.hashCode();
    }

    public String toString() {
        return "WrapperFactory(" + this.f380705a + ')';
    }
}
