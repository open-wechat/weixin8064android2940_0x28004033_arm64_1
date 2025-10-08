package b41;

import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class a extends c {

    /* renamed from: a, reason: collision with root package name */
    public final String f11845a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String desc) {
        super(null);
        o.g(desc, "desc");
        this.f11845a = desc;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && o.b(this.f11845a, ((a) obj).f11845a);
    }

    public int hashCode() {
        return this.f11845a.hashCode();
    }

    public String toString() {
        return "Busy(desc=" + this.f11845a + ')';
    }
}
