package j1;

/* loaded from: classes3.dex */
public final class f5 implements d5 {

    /* renamed from: d, reason: collision with root package name */
    public final Object f275610d;

    public f5(Object obj) {
        this.f275610d = obj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f5) {
            return kotlin.jvm.internal.o.b(this.f275610d, ((f5) obj).f275610d);
        }
        return false;
    }

    @Override // j1.d5
    public Object getValue() {
        return this.f275610d;
    }

    public int hashCode() {
        Object obj = this.f275610d;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        return "StaticValueHolder(value=" + this.f275610d + ')';
    }
}
