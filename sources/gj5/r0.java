package gj5;

import java.util.List;

/* loaded from: classes14.dex */
public final class r0 {

    /* renamed from: a, reason: collision with root package name */
    public final kk5.o0 f247686a;

    /* renamed from: b, reason: collision with root package name */
    public final kk5.o0 f247687b;

    /* renamed from: c, reason: collision with root package name */
    public final List f247688c;

    /* renamed from: d, reason: collision with root package name */
    public final List f247689d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f247690e;

    /* renamed from: f, reason: collision with root package name */
    public final List f247691f;

    public r0(kk5.o0 returnType, kk5.o0 o0Var, List valueParameters, List typeParameters, boolean z16, List errors) {
        kotlin.jvm.internal.o.g(returnType, "returnType");
        kotlin.jvm.internal.o.g(valueParameters, "valueParameters");
        kotlin.jvm.internal.o.g(typeParameters, "typeParameters");
        kotlin.jvm.internal.o.g(errors, "errors");
        this.f247686a = returnType;
        this.f247687b = o0Var;
        this.f247688c = valueParameters;
        this.f247689d = typeParameters;
        this.f247690e = z16;
        this.f247691f = errors;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r0)) {
            return false;
        }
        r0 r0Var = (r0) obj;
        return kotlin.jvm.internal.o.b(this.f247686a, r0Var.f247686a) && kotlin.jvm.internal.o.b(this.f247687b, r0Var.f247687b) && kotlin.jvm.internal.o.b(this.f247688c, r0Var.f247688c) && kotlin.jvm.internal.o.b(this.f247689d, r0Var.f247689d) && this.f247690e == r0Var.f247690e && kotlin.jvm.internal.o.b(this.f247691f, r0Var.f247691f);
    }

    public int hashCode() {
        int iHashCode = this.f247686a.hashCode() * 31;
        kk5.o0 o0Var = this.f247687b;
        return ((((((((iHashCode + (o0Var == null ? 0 : o0Var.hashCode())) * 31) + this.f247688c.hashCode()) * 31) + this.f247689d.hashCode()) * 31) + Boolean.hashCode(this.f247690e)) * 31) + this.f247691f.hashCode();
    }

    public String toString() {
        return "MethodSignatureData(returnType=" + this.f247686a + ", receiverType=" + this.f247687b + ", valueParameters=" + this.f247688c + ", typeParameters=" + this.f247689d + ", hasStableParameterNames=" + this.f247690e + ", errors=" + this.f247691f + ')';
    }
}
