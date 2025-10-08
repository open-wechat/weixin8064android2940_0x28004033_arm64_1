package h1;

/* loaded from: classes12.dex */
public final class p1 {

    /* renamed from: a */
    public final e1.a f257634a;

    /* renamed from: b */
    public final e1.a f257635b;

    /* renamed from: c */
    public final e1.a f257636c;

    public p1(e1.a small, e1.a medium, e1.a large, int i16, kotlin.jvm.internal.i iVar) {
        small = (i16 & 1) != 0 ? e1.f.a(4) : small;
        medium = (i16 & 2) != 0 ? e1.f.a(4) : medium;
        large = (i16 & 4) != 0 ? e1.f.a(0) : large;
        kotlin.jvm.internal.o.g(small, "small");
        kotlin.jvm.internal.o.g(medium, "medium");
        kotlin.jvm.internal.o.g(large, "large");
        this.f257634a = small;
        this.f257635b = medium;
        this.f257636c = large;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p1)) {
            return false;
        }
        p1 p1Var = (p1) obj;
        return kotlin.jvm.internal.o.b(this.f257634a, p1Var.f257634a) && kotlin.jvm.internal.o.b(this.f257635b, p1Var.f257635b) && kotlin.jvm.internal.o.b(this.f257636c, p1Var.f257636c);
    }

    public int hashCode() {
        return (((this.f257634a.hashCode() * 31) + this.f257635b.hashCode()) * 31) + this.f257636c.hashCode();
    }

    public String toString() {
        return "Shapes(small=" + this.f257634a + ", medium=" + this.f257635b + ", large=" + this.f257636c + ')';
    }
}
