package oz2;

/* loaded from: classes5.dex */
public final class k5 {

    /* renamed from: a, reason: collision with root package name */
    public final String f323353a;

    /* renamed from: b, reason: collision with root package name */
    public final String f323354b;

    /* renamed from: c, reason: collision with root package name */
    public final int f323355c;

    public k5(String id6, String name, int i16) {
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(name, "name");
        this.f323353a = id6;
        this.f323354b = name;
        this.f323355c = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k5)) {
            return false;
        }
        k5 k5Var = (k5) obj;
        return kotlin.jvm.internal.o.b(this.f323353a, k5Var.f323353a) && kotlin.jvm.internal.o.b(this.f323354b, k5Var.f323354b) && this.f323355c == k5Var.f323355c;
    }

    public int hashCode() {
        return (((this.f323353a.hashCode() * 31) + this.f323354b.hashCode()) * 31) + Integer.hashCode(this.f323355c);
    }

    public String toString() {
        return "LabelInfo(id=" + this.f323353a + ", name=" + this.f323354b + ", count=" + this.f323355c + ')';
    }
}
