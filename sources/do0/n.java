package do0;

/* loaded from: classes3.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final String f215150a;

    /* renamed from: b, reason: collision with root package name */
    public final long f215151b;

    /* renamed from: c, reason: collision with root package name */
    public final long f215152c;

    public n(String word, long j16, long j17) {
        kotlin.jvm.internal.o.g(word, "word");
        this.f215150a = word;
        this.f215151b = j16;
        this.f215152c = j17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return kotlin.jvm.internal.o.b(this.f215150a, nVar.f215150a) && this.f215151b == nVar.f215151b && this.f215152c == nVar.f215152c;
    }

    public int hashCode() {
        return (((this.f215150a.hashCode() * 31) + Long.hashCode(this.f215151b)) * 31) + Long.hashCode(this.f215152c);
    }

    public String toString() {
        return "WordInfo(word=" + this.f215150a + ", beginTimeMs=" + this.f215151b + ", endTimeMs=" + this.f215152c + ')';
    }
}
