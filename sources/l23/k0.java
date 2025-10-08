package l23;

/* loaded from: classes8.dex */
public final class k0 extends g0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f295338a;

    /* renamed from: b, reason: collision with root package name */
    public final String f295339b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(String pkgPath, String mainScriptName) {
        super(null);
        kotlin.jvm.internal.o.g(pkgPath, "pkgPath");
        kotlin.jvm.internal.o.g(mainScriptName, "mainScriptName");
        this.f295338a = pkgPath;
        this.f295339b = mainScriptName;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return kotlin.jvm.internal.o.b(this.f295338a, k0Var.f295338a) && kotlin.jvm.internal.o.b(this.f295339b, k0Var.f295339b);
    }

    public int hashCode() {
        return (this.f295338a.hashCode() * 31) + this.f295339b.hashCode();
    }

    public String toString() {
        return "MBWxaPkgScriptDescriptor(pkgPath=" + this.f295338a + ", mainScriptName=" + this.f295339b + ')';
    }
}
