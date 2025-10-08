package bj;

/* loaded from: classes3.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final String f16418a;

    /* renamed from: b, reason: collision with root package name */
    public final int f16419b;

    /* renamed from: c, reason: collision with root package name */
    public final String f16420c;

    public q(String appId, int i16, String moduleName) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(moduleName, "moduleName");
        this.f16418a = appId;
        this.f16419b = i16;
        this.f16420c = moduleName;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return kotlin.jvm.internal.o.b(this.f16418a, qVar.f16418a) && this.f16419b == qVar.f16419b && kotlin.jvm.internal.o.b(this.f16420c, qVar.f16420c);
    }

    public int hashCode() {
        return (((this.f16418a.hashCode() * 31) + Integer.hashCode(this.f16419b)) * 31) + this.f16420c.hashCode();
    }

    public String toString() {
        return "PlayablePkgInfo(appId=" + this.f16418a + ", versionType=" + this.f16419b + ", moduleName=" + this.f16420c + ')';
    }
}
