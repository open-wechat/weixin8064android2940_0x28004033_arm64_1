package c3;

/* loaded from: classes12.dex */
public final class r0 {

    /* renamed from: a, reason: collision with root package name */
    public final w2.d f19333a;

    /* renamed from: b, reason: collision with root package name */
    public final v f19334b;

    public r0(w2.d text, v offsetMapping) {
        kotlin.jvm.internal.o.g(text, "text");
        kotlin.jvm.internal.o.g(offsetMapping, "offsetMapping");
        this.f19333a = text;
        this.f19334b = offsetMapping;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r0)) {
            return false;
        }
        r0 r0Var = (r0) obj;
        return kotlin.jvm.internal.o.b(this.f19333a, r0Var.f19333a) && kotlin.jvm.internal.o.b(this.f19334b, r0Var.f19334b);
    }

    public int hashCode() {
        return (this.f19333a.hashCode() * 31) + this.f19334b.hashCode();
    }

    public String toString() {
        return "TransformedText(text=" + ((Object) this.f19333a) + ", offsetMapping=" + this.f19334b + ')';
    }
}
