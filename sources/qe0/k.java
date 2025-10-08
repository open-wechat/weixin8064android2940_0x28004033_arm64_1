package qe0;

/* loaded from: classes3.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final l f335896a;

    /* renamed from: b, reason: collision with root package name */
    public final String f335897b;

    public k(l editType, String editId) {
        kotlin.jvm.internal.o.g(editType, "editType");
        kotlin.jvm.internal.o.g(editId, "editId");
        this.f335896a = editType;
        this.f335897b = editId;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f335896a == kVar.f335896a && kotlin.jvm.internal.o.b(this.f335897b, kVar.f335897b);
    }

    public int hashCode() {
        return (this.f335896a.hashCode() * 31) + this.f335897b.hashCode();
    }

    public String toString() {
        return "EditStateData(editType=" + this.f335896a + ", editId=" + this.f335897b + ')';
    }
}
