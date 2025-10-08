package da3;

/* loaded from: classes5.dex */
public final class s1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f209523a;

    /* renamed from: b, reason: collision with root package name */
    public final long f209524b;

    /* renamed from: c, reason: collision with root package name */
    public final long f209525c;

    public s1(String content, long j16, long j17) {
        kotlin.jvm.internal.o.g(content, "content");
        this.f209523a = content;
        this.f209524b = j16;
        this.f209525c = j17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s1)) {
            return false;
        }
        s1 s1Var = (s1) obj;
        return kotlin.jvm.internal.o.b(this.f209523a, s1Var.f209523a) && this.f209524b == s1Var.f209524b && this.f209525c == s1Var.f209525c;
    }

    public int hashCode() {
        return (((this.f209523a.hashCode() * 31) + Long.hashCode(this.f209524b)) * 31) + Long.hashCode(this.f209525c);
    }

    public String toString() {
        return "MusicLrcLine(content=" + this.f209523a + ", startTime=" + this.f209524b + ", endTime=" + this.f209525c + ')';
    }
}
