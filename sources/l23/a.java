package l23;

/* loaded from: classes8.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f295312a;

    /* renamed from: b, reason: collision with root package name */
    public final long f295313b;

    /* renamed from: c, reason: collision with root package name */
    public final String f295314c;

    /* renamed from: d, reason: collision with root package name */
    public final long f295315d;

    public a(String pathInAssets, long j16, String md52, long j17) {
        kotlin.jvm.internal.o.g(pathInAssets, "pathInAssets");
        kotlin.jvm.internal.o.g(md52, "md5");
        this.f295312a = pathInAssets;
        this.f295313b = j16;
        this.f295314c = md52;
        this.f295315d = j17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.o.b(this.f295312a, aVar.f295312a) && this.f295313b == aVar.f295313b && kotlin.jvm.internal.o.b(this.f295314c, aVar.f295314c) && this.f295315d == aVar.f295315d;
    }

    public int hashCode() {
        return (((((this.f295312a.hashCode() * 31) + Long.hashCode(this.f295313b)) * 31) + this.f295314c.hashCode()) * 31) + Long.hashCode(this.f295315d);
    }

    public String toString() {
        return "BaseEmbedConfig(pathInAssets='" + this.f295312a + "', versionForBoots=" + this.f295313b + ", versionForUDR=" + this.f295315d + ", md5='" + this.f295314c + "')";
    }

    public /* synthetic */ a(String str, long j16, String str2, long j17, int i16, kotlin.jvm.internal.i iVar) {
        this(str, j16, (i16 & 4) != 0 ? "" : str2, (i16 & 8) != 0 ? 0L : j17);
    }
}
