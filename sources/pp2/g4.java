package pp2;

/* loaded from: classes2.dex */
public final class g4 {

    /* renamed from: a, reason: collision with root package name */
    public final String f329458a;

    /* renamed from: b, reason: collision with root package name */
    public final long f329459b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f329460c;

    /* renamed from: d, reason: collision with root package name */
    public final float f329461d;

    public g4(String feedId, long j16, boolean z16, float f16) {
        kotlin.jvm.internal.o.g(feedId, "feedId");
        this.f329458a = feedId;
        this.f329459b = j16;
        this.f329460c = z16;
        this.f329461d = f16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g4)) {
            return false;
        }
        g4 g4Var = (g4) obj;
        return kotlin.jvm.internal.o.b(this.f329458a, g4Var.f329458a) && this.f329459b == g4Var.f329459b && this.f329460c == g4Var.f329460c && Float.compare(this.f329461d, g4Var.f329461d) == 0;
    }

    public int hashCode() {
        return (((((this.f329458a.hashCode() * 31) + Long.hashCode(this.f329459b)) * 31) + Boolean.hashCode(this.f329460c)) * 31) + Float.hashCode(this.f329461d);
    }

    public String toString() {
        return "FinderNotifyStopPlayParam(feedId=" + this.f329458a + ", playbackTime=" + this.f329459b + ", isPause=" + this.f329460c + ", playbackRate=" + this.f329461d + ')';
    }
}
