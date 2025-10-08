package fh1;

import java.util.List;

/* loaded from: classes5.dex */
public final class q extends r {

    /* renamed from: a, reason: collision with root package name */
    public final List f229289a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(List data) {
        super(null);
        kotlin.jvm.internal.o.g(data, "data");
        this.f229289a = data;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q) && kotlin.jvm.internal.o.b(this.f229289a, ((q) obj).f229289a);
    }

    public int hashCode() {
        return this.f229289a.hashCode();
    }

    public String toString() {
        return "Success(data=" + this.f229289a + ')';
    }
}
