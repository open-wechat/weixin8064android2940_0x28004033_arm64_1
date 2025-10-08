package hy4;

/* loaded from: classes4.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f265707a;

    /* renamed from: b, reason: collision with root package name */
    public final String f265708b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f265709c;

    public c(boolean z16, String afterReplaceContent, boolean z17) {
        kotlin.jvm.internal.o.g(afterReplaceContent, "afterReplaceContent");
        this.f265707a = z16;
        this.f265708b = afterReplaceContent;
        this.f265709c = z17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f265707a == cVar.f265707a && kotlin.jvm.internal.o.b(this.f265708b, cVar.f265708b) && this.f265709c == cVar.f265709c;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.f265707a) * 31) + this.f265708b.hashCode()) * 31) + Boolean.hashCode(this.f265709c);
    }

    public String toString() {
        return "ProcessTextInfo(isNeedReplace=" + this.f265707a + ", afterReplaceContent=" + this.f265708b + ", isSpecialForNeatText=" + this.f265709c + ')';
    }
}
