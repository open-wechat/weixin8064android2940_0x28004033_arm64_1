package qr;

/* loaded from: classes.dex */
public final class z0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f339187a;

    /* renamed from: b, reason: collision with root package name */
    public final long f339188b;

    /* renamed from: c, reason: collision with root package name */
    public final String f339189c;

    public z0(long j16, long j17, String path) {
        kotlin.jvm.internal.o.g(path, "path");
        this.f339187a = j16;
        this.f339188b = j17;
        this.f339189c = path;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z0)) {
            return false;
        }
        z0 z0Var = (z0) obj;
        return this.f339187a == z0Var.f339187a && this.f339188b == z0Var.f339188b && kotlin.jvm.internal.o.b(this.f339189c, z0Var.f339189c);
    }

    public int hashCode() {
        return (((Long.hashCode(this.f339187a) * 31) + Long.hashCode(this.f339188b)) * 31) + this.f339189c.hashCode();
    }

    public String toString() {
        return "ImageInfo(mediaId=" + this.f339187a + ", addTime=" + this.f339188b + ", path=" + this.f339189c + ')';
    }
}
