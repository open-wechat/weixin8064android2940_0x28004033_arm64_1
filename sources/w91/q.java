package w91;

/* loaded from: classes8.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final String f389906a;

    /* renamed from: b, reason: collision with root package name */
    public final qk0.d f389907b;

    /* renamed from: c, reason: collision with root package name */
    public final String f389908c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f389909d;

    public q(String bizName, qk0.d rootConfig, String frameSetName, boolean z16) {
        kotlin.jvm.internal.o.g(bizName, "bizName");
        kotlin.jvm.internal.o.g(rootConfig, "rootConfig");
        kotlin.jvm.internal.o.g(frameSetName, "frameSetName");
        this.f389906a = bizName;
        this.f389907b = rootConfig;
        this.f389908c = frameSetName;
        this.f389909d = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return kotlin.jvm.internal.o.b(this.f389906a, qVar.f389906a) && kotlin.jvm.internal.o.b(this.f389907b, qVar.f389907b) && kotlin.jvm.internal.o.b(this.f389908c, qVar.f389908c) && this.f389909d == qVar.f389909d;
    }

    public int hashCode() {
        return (((((this.f389906a.hashCode() * 31) + this.f389907b.hashCode()) * 31) + this.f389908c.hashCode()) * 31) + Boolean.hashCode(this.f389909d);
    }

    public String toString() {
        return "ReportItem(bizName=" + this.f389906a + ", rootConfig=" + this.f389907b + ", frameSetName=" + this.f389908c + ", isVisible=" + this.f389909d + ')';
    }
}
