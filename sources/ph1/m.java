package ph1;

/* loaded from: classes7.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final String f327236a;

    /* renamed from: b, reason: collision with root package name */
    public final long f327237b;

    /* renamed from: c, reason: collision with root package name */
    public long f327238c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f327239d;

    public m(String username, long j16, long j17, boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        z16 = (i16 & 8) != 0 ? false : z16;
        kotlin.jvm.internal.o.g(username, "username");
        this.f327236a = username;
        this.f327237b = j16;
        this.f327238c = j17;
        this.f327239d = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return kotlin.jvm.internal.o.b(this.f327236a, mVar.f327236a) && this.f327237b == mVar.f327237b && this.f327238c == mVar.f327238c && this.f327239d == mVar.f327239d;
    }

    public int hashCode() {
        return (((((this.f327236a.hashCode() * 31) + Long.hashCode(this.f327237b)) * 31) + Long.hashCode(this.f327238c)) * 31) + Boolean.hashCode(this.f327239d);
    }

    public String toString() {
        return "ConvInfo(username=" + this.f327236a + ", lastMsgTime=" + this.f327237b + ", size=" + this.f327238c + ", isSelected=" + this.f327239d + ')';
    }
}
