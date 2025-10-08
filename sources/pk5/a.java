package pk5;

import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final Object f328091a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f328092b;

    public a(Object obj, Object obj2) {
        this.f328091a = obj;
        this.f328092b = obj2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f328091a, aVar.f328091a) && o.b(this.f328092b, aVar.f328092b);
    }

    public int hashCode() {
        Object obj = this.f328091a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f328092b;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return "ApproximationBounds(lower=" + this.f328091a + ", upper=" + this.f328092b + ')';
    }
}
