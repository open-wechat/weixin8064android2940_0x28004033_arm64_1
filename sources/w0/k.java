package w0;

/* loaded from: classes12.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final float f387947a;

    /* renamed from: b, reason: collision with root package name */
    public final a2.r f387948b;

    public k(float f16, a2.r rVar, kotlin.jvm.internal.i iVar) {
        this.f387947a = f16;
        this.f387948b = rVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return i3.h.a(this.f387947a, kVar.f387947a) && kotlin.jvm.internal.o.b(this.f387948b, kVar.f387948b);
    }

    public int hashCode() {
        return (Float.hashCode(this.f387947a) * 31) + this.f387948b.hashCode();
    }

    public String toString() {
        return "BorderStroke(width=" + ((Object) i3.h.b(this.f387947a)) + ", brush=" + this.f387948b + ')';
    }
}
