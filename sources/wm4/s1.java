package wm4;

/* loaded from: classes3.dex */
public final class s1 {

    /* renamed from: a, reason: collision with root package name */
    public final long f393922a;

    /* renamed from: b, reason: collision with root package name */
    public final String f393923b;

    /* renamed from: c, reason: collision with root package name */
    public final String f393924c;

    /* renamed from: d, reason: collision with root package name */
    public int f393925d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f393926e;

    /* renamed from: f, reason: collision with root package name */
    public long f393927f;

    public s1(long j16, String animationId, String path, int i16, boolean z16, long j17, int i17, kotlin.jvm.internal.i iVar) {
        j17 = (i17 & 32) != 0 ? System.currentTimeMillis() : j17;
        kotlin.jvm.internal.o.g(animationId, "animationId");
        kotlin.jvm.internal.o.g(path, "path");
        this.f393922a = j16;
        this.f393923b = animationId;
        this.f393924c = path;
        this.f393925d = i16;
        this.f393926e = z16;
        this.f393927f = j17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s1)) {
            return false;
        }
        s1 s1Var = (s1) obj;
        return this.f393922a == s1Var.f393922a && kotlin.jvm.internal.o.b(this.f393923b, s1Var.f393923b) && kotlin.jvm.internal.o.b(this.f393924c, s1Var.f393924c) && this.f393925d == s1Var.f393925d && this.f393926e == s1Var.f393926e && this.f393927f == s1Var.f393927f;
    }

    public int hashCode() {
        return (((((((((Long.hashCode(this.f393922a) * 31) + this.f393923b.hashCode()) * 31) + this.f393924c.hashCode()) * 31) + Integer.hashCode(this.f393925d)) * 31) + Boolean.hashCode(this.f393926e)) * 31) + Long.hashCode(this.f393927f);
    }

    public String toString() {
        return "RunningAnimationInfo(glPtr=" + this.f393922a + ", animationId=" + this.f393923b + ", path=" + this.f393924c + ", animationStage=" + this.f393925d + ", isSimplicity=" + this.f393926e + ", lastExecuteCmdTime=" + this.f393927f + ')';
    }
}
