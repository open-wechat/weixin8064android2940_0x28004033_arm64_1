package ro1;

import java.io.Closeable;
import kotlin.jvm.internal.o;
import th5.l;

/* loaded from: classes8.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final Closeable f347615a;

    /* renamed from: b, reason: collision with root package name */
    public final l f347616b;

    /* renamed from: c, reason: collision with root package name */
    public final int f347617c;

    public b(Closeable closable, l lVar, int i16) {
        o.g(closable, "closable");
        this.f347615a = closable;
        this.f347616b = lVar;
        this.f347617c = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return o.b(this.f347615a, bVar.f347615a) && o.b(this.f347616b, bVar.f347616b) && this.f347617c == bVar.f347617c;
    }

    public int hashCode() {
        int iHashCode = this.f347615a.hashCode() * 31;
        l lVar = this.f347616b;
        return ((iHashCode + (lVar == null ? 0 : lVar.hashCode())) * 31) + Integer.hashCode(this.f347617c);
    }

    public String toString() {
        return "ClosableInfo(closable=" + this.f347615a + ", coroutineContext=" + this.f347616b + ", stage=" + this.f347617c + ')';
    }
}
