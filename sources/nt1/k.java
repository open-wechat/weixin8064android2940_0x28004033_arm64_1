package nt1;

/* loaded from: classes3.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final int f314595a;

    /* renamed from: b, reason: collision with root package name */
    public final int f314596b;

    /* renamed from: c, reason: collision with root package name */
    public final l f314597c;

    /* renamed from: d, reason: collision with root package name */
    public final String f314598d;

    public k(int i16, int i17, l type, String content) {
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(content, "content");
        this.f314595a = i16;
        this.f314596b = i17;
        this.f314597c = type;
        this.f314598d = content;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f314595a == kVar.f314595a && this.f314596b == kVar.f314596b && this.f314597c == kVar.f314597c && kotlin.jvm.internal.o.b(this.f314598d, kVar.f314598d);
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f314595a) * 31) + Integer.hashCode(this.f314596b)) * 31) + this.f314597c.hashCode()) * 31) + this.f314598d.hashCode();
    }

    public String toString() {
        return "Clip(start=" + this.f314595a + ", end=" + this.f314596b + ", type=" + this.f314597c + ", content=" + this.f314598d + ')';
    }
}
