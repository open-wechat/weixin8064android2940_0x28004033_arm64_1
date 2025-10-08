package pj0;

import java.util.Queue;

/* loaded from: classes5.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final Object f327759a;

    /* renamed from: b, reason: collision with root package name */
    public final Queue f327760b;

    public q(Object obj, Queue second) {
        kotlin.jvm.internal.o.g(second, "second");
        this.f327759a = obj;
        this.f327760b = second;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return kotlin.jvm.internal.o.b(this.f327759a, qVar.f327759a) && kotlin.jvm.internal.o.b(this.f327760b, qVar.f327760b);
    }

    public int hashCode() {
        Object obj = this.f327759a;
        return ((obj == null ? 0 : obj.hashCode()) * 31) + this.f327760b.hashCode();
    }

    public String toString() {
        return "LoaderPair(first=" + this.f327759a + ", second=" + this.f327760b + ')';
    }
}
