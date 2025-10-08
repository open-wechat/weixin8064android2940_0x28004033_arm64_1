package id2;

import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f269343a;

    /* renamed from: b, reason: collision with root package name */
    public final String f269344b;

    public b(boolean z16, String error) {
        o.g(error, "error");
        this.f269343a = z16;
        this.f269344b = error;
    }

    public final b a(b otherResult) {
        o.g(otherResult, "otherResult");
        return new b(this.f269343a && otherResult.f269343a, this.f269344b + '\n' + otherResult.f269344b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f269343a == bVar.f269343a && o.b(this.f269344b, bVar.f269344b);
    }

    public int hashCode() {
        return (Boolean.hashCode(this.f269343a) * 31) + this.f269344b.hashCode();
    }

    public String toString() {
        return "Result(result=" + this.f269343a + ", error=" + this.f269344b + ')';
    }
}
