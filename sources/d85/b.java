package d85;

import java.io.Closeable;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final Closeable f209081a;

    /* renamed from: b, reason: collision with root package name */
    public final th5.l f209082b;

    /* renamed from: c, reason: collision with root package name */
    public final int f209083c;

    public b(Closeable closable, th5.l lVar, int i16) {
        o.g(closable, "closable");
        this.f209081a = closable;
        this.f209082b = lVar;
        this.f209083c = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return o.b(this.f209081a, bVar.f209081a) && o.b(this.f209082b, bVar.f209082b) && this.f209083c == bVar.f209083c;
    }

    public int hashCode() {
        int iHashCode = this.f209081a.hashCode() * 31;
        th5.l lVar = this.f209082b;
        return ((iHashCode + (lVar == null ? 0 : lVar.hashCode())) * 31) + Integer.hashCode(this.f209083c);
    }

    public String toString() {
        return "ClosableInfo(closable=" + this.f209081a + ", coroutineContext=" + this.f209082b + ", stage=" + this.f209083c + ')';
    }
}
