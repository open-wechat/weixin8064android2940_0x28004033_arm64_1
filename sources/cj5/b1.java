package cj5;

/* loaded from: classes14.dex */
public final class b1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f24245a;

    /* renamed from: b, reason: collision with root package name */
    public final sj5.g f24246b;

    /* renamed from: c, reason: collision with root package name */
    public final String f24247c;

    /* renamed from: d, reason: collision with root package name */
    public final String f24248d;

    /* renamed from: e, reason: collision with root package name */
    public final String f24249e;

    public b1(String classInternalName, sj5.g name, String parameters, String returnType) {
        kotlin.jvm.internal.o.g(classInternalName, "classInternalName");
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(parameters, "parameters");
        kotlin.jvm.internal.o.g(returnType, "returnType");
        this.f24245a = classInternalName;
        this.f24246b = name;
        this.f24247c = parameters;
        this.f24248d = returnType;
        String jvmDescriptor = name + '(' + parameters + ')' + returnType;
        kotlin.jvm.internal.o.g(jvmDescriptor, "jvmDescriptor");
        this.f24249e = classInternalName + '.' + jvmDescriptor;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b1)) {
            return false;
        }
        b1 b1Var = (b1) obj;
        return kotlin.jvm.internal.o.b(this.f24245a, b1Var.f24245a) && kotlin.jvm.internal.o.b(this.f24246b, b1Var.f24246b) && kotlin.jvm.internal.o.b(this.f24247c, b1Var.f24247c) && kotlin.jvm.internal.o.b(this.f24248d, b1Var.f24248d);
    }

    public int hashCode() {
        return (((((this.f24245a.hashCode() * 31) + this.f24246b.hashCode()) * 31) + this.f24247c.hashCode()) * 31) + this.f24248d.hashCode();
    }

    public String toString() {
        return "NameAndSignature(classInternalName=" + this.f24245a + ", name=" + this.f24246b + ", parameters=" + this.f24247c + ", returnType=" + this.f24248d + ')';
    }
}
