package a12;

import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class f0 {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f448a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f449b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f450c;

    public f0(ArrayList types, ArrayList tags, ArrayList keys) {
        kotlin.jvm.internal.o.g(types, "types");
        kotlin.jvm.internal.o.g(tags, "tags");
        kotlin.jvm.internal.o.g(keys, "keys");
        this.f448a = types;
        this.f449b = tags;
        this.f450c = keys;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return kotlin.jvm.internal.o.b(this.f448a, f0Var.f448a) && kotlin.jvm.internal.o.b(this.f449b, f0Var.f449b) && kotlin.jvm.internal.o.b(this.f450c, f0Var.f450c);
    }

    public int hashCode() {
        return (((this.f448a.hashCode() * 31) + this.f449b.hashCode()) * 31) + this.f450c.hashCode();
    }

    public String toString() {
        return "SearchInfo(types=" + this.f448a + ", tags=" + this.f449b + ", keys=" + this.f450c + ')';
    }
}
