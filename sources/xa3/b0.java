package xa3;

/* loaded from: classes.dex */
public final class b0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f421875a;

    public b0(String songInfoBase64) {
        kotlin.jvm.internal.o.g(songInfoBase64, "songInfoBase64");
        this.f421875a = songInfoBase64;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b0) && kotlin.jvm.internal.o.b(this.f421875a, ((b0) obj).f421875a);
    }

    public int hashCode() {
        return this.f421875a.hashCode();
    }

    public String toString() {
        return "MusicMvRecommendListCacheKey(songInfoBase64=" + this.f421875a + ')';
    }
}
