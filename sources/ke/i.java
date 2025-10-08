package ke;

/* loaded from: classes5.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final long f288626a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f288627b;

    /* renamed from: c, reason: collision with root package name */
    public final int f288628c;

    /* renamed from: d, reason: collision with root package name */
    public final int f288629d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f288630e;

    /* renamed from: f, reason: collision with root package name */
    public final String f288631f;

    /* renamed from: g, reason: collision with root package name */
    public final String f288632g;

    public i(long j16, boolean z16, int i16, int i17, boolean z17, String splashAppId, String splashPath) {
        kotlin.jvm.internal.o.g(splashAppId, "splashAppId");
        kotlin.jvm.internal.o.g(splashPath, "splashPath");
        this.f288626a = j16;
        this.f288627b = z16;
        this.f288628c = i16;
        this.f288629d = i17;
        this.f288630e = z17;
        this.f288631f = splashAppId;
        this.f288632g = splashPath;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f288626a == iVar.f288626a && this.f288627b == iVar.f288627b && this.f288628c == iVar.f288628c && this.f288629d == iVar.f288629d && this.f288630e == iVar.f288630e && kotlin.jvm.internal.o.b(this.f288631f, iVar.f288631f) && kotlin.jvm.internal.o.b(this.f288632g, iVar.f288632g);
    }

    public int hashCode() {
        return (((((((((((Long.hashCode(this.f288626a) * 31) + Boolean.hashCode(this.f288627b)) * 31) + Integer.hashCode(this.f288628c)) * 31) + Integer.hashCode(this.f288629d)) * 31) + Boolean.hashCode(this.f288630e)) * 31) + this.f288631f.hashCode()) * 31) + this.f288632g.hashCode();
    }

    public String toString() {
        return "SkylineConstructArgs(runtimePtr=" + this.f288626a + ", createRuntime=" + this.f288627b + ", width=" + this.f288628c + ", height=" + this.f288629d + ", useSplashCache=" + this.f288630e + ", splashAppId=" + this.f288631f + ", splashPath=" + this.f288632g + ')';
    }
}
