package ca4;

/* loaded from: classes5.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final String f21424a;

    /* renamed from: b, reason: collision with root package name */
    public final long f21425b;

    /* renamed from: c, reason: collision with root package name */
    public long f21426c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f21427d;

    public p(String mediaId, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        this.f21424a = mediaId;
        this.f21425b = j16;
        this.f21426c = j17;
        this.f21427d = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return kotlin.jvm.internal.o.b(this.f21424a, pVar.f21424a) && this.f21425b == pVar.f21425b && this.f21426c == pVar.f21426c && this.f21427d == pVar.f21427d;
    }

    public int hashCode() {
        return (((((this.f21424a.hashCode() * 31) + Long.hashCode(this.f21425b)) * 31) + Long.hashCode(this.f21426c)) * 31) + Boolean.hashCode(this.f21427d);
    }

    public String toString() {
        return "FileInfo(mediaId=" + this.f21424a + ", totalLen=" + this.f21425b + ", finishedLen=" + this.f21426c + ", isUpload=" + this.f21427d + ')';
    }
}
