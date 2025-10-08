package xa3;

/* loaded from: classes.dex */
public final class c0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f421876a;

    /* renamed from: b, reason: collision with root package name */
    public final long f421877b;

    public c0(String lyric, long j16) {
        kotlin.jvm.internal.o.g(lyric, "lyric");
        this.f421876a = lyric;
        this.f421877b = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return kotlin.jvm.internal.o.b(this.f421876a, c0Var.f421876a) && this.f421877b == c0Var.f421877b;
    }

    public int hashCode() {
        return (this.f421876a.hashCode() * 31) + Long.hashCode(this.f421877b);
    }

    public String toString() {
        return "MusicTingLyricCache(lyric=" + this.f421876a + ", timestamp=" + this.f421877b + ')';
    }
}
