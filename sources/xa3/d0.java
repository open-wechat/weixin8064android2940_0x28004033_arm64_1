package xa3;

/* loaded from: classes.dex */
public final class d0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f421885a;

    public d0(String key) {
        kotlin.jvm.internal.o.g(key, "key");
        this.f421885a = key;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d0) && kotlin.jvm.internal.o.b(this.f421885a, ((d0) obj).f421885a);
    }

    public int hashCode() {
        return this.f421885a.hashCode();
    }

    public String toString() {
        return "MusicTingLyricCacheKey(key=" + this.f421885a + ')';
    }
}
