package l23;

import wk5.p0;

/* loaded from: classes8.dex */
public final class j0 extends g0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f295336a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(String text) {
        super(null);
        kotlin.jvm.internal.o.g(text, "text");
        this.f295336a = text;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j0) && kotlin.jvm.internal.o.b(this.f295336a, ((j0) obj).f295336a);
    }

    public int hashCode() {
        return this.f295336a.hashCode();
    }

    public String toString() {
        return "MBTextScriptDescriptor(text=" + p0.y0(this.f295336a, 100) + "...)";
    }
}
