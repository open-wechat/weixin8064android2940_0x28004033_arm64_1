package do0;

/* loaded from: classes5.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final String f215127a;

    /* renamed from: b, reason: collision with root package name */
    public final long f215128b;

    /* renamed from: c, reason: collision with root package name */
    public final long f215129c;

    public f(String text, long j16, long j17) {
        kotlin.jvm.internal.o.g(text, "text");
        this.f215127a = text;
        this.f215128b = j16;
        this.f215129c = j17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return kotlin.jvm.internal.o.b(this.f215127a, fVar.f215127a) && this.f215128b == fVar.f215128b && this.f215129c == fVar.f215129c;
    }

    public int hashCode() {
        return (((this.f215127a.hashCode() * 31) + Long.hashCode(this.f215128b)) * 31) + Long.hashCode(this.f215129c);
    }

    public String toString() {
        return "SentenceInfo(text=" + this.f215127a + ", beginTimeMs=" + this.f215128b + ", endTimeMs=" + this.f215129c + ')';
    }
}
