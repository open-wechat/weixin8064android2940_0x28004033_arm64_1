package vj2;

/* loaded from: classes6.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final hi3.q f383389a;

    /* renamed from: b, reason: collision with root package name */
    public final hi3.o f383390b;

    public c(hi3.q tab, hi3.o templateItem, int i16, kotlin.jvm.internal.i iVar) {
        if ((i16 & 1) != 0) {
            u uVar = u.f383463a;
            tab = u.f383464b;
        }
        kotlin.jvm.internal.o.g(tab, "tab");
        kotlin.jvm.internal.o.g(templateItem, "templateItem");
        this.f383389a = tab;
        this.f383390b = templateItem;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return kotlin.jvm.internal.o.b(this.f383389a, cVar.f383389a) && kotlin.jvm.internal.o.b(this.f383390b, cVar.f383390b);
    }

    public int hashCode() {
        return (this.f383389a.hashCode() * 31) + this.f383390b.hashCode();
    }

    public String toString() {
        return "OnlyPreviewData(tab=" + this.f383389a + ", templateItem=" + this.f383390b + ')';
    }
}
