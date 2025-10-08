package q23;

/* loaded from: classes4.dex */
public final class c1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f332578a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f332579b;

    public c1(String instanceName, boolean z16) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        this.f332578a = instanceName;
        this.f332579b = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c1)) {
            return false;
        }
        c1 c1Var = (c1) obj;
        return kotlin.jvm.internal.o.b(this.f332578a, c1Var.f332578a) && this.f332579b == c1Var.f332579b;
    }

    public int hashCode() {
        return (this.f332578a.hashCode() * 31) + Boolean.hashCode(this.f332579b);
    }

    public String toString() {
        return "InstanceWithState(instanceName=" + this.f332578a + ", isPause=" + this.f332579b + ')';
    }
}
