package kotlin.jvm.internal;

/* loaded from: classes11.dex */
public final class w implements f {

    /* renamed from: d, reason: collision with root package name */
    public final Class f292786d;

    public w(Class jClass, String moduleName) {
        o.g(jClass, "jClass");
        o.g(moduleName, "moduleName");
        this.f292786d = jClass;
    }

    public boolean equals(Object obj) {
        if (obj instanceof w) {
            if (o.b(this.f292786d, ((w) obj).f292786d)) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlin.jvm.internal.f
    public Class f() {
        return this.f292786d;
    }

    public int hashCode() {
        return this.f292786d.hashCode();
    }

    public String toString() {
        return this.f292786d.toString() + " (Kotlin reflection is not available)";
    }
}
