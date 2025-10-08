package g95;

import java.io.Closeable;

/* loaded from: classes8.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final Closeable f236902a;

    /* renamed from: b, reason: collision with root package name */
    public final th5.l f236903b;

    /* renamed from: c, reason: collision with root package name */
    public final int f236904c;

    public b(Closeable closable, th5.l lVar, int i16) {
        kotlin.jvm.internal.o.g(closable, "closable");
        this.f236902a = closable;
        this.f236903b = lVar;
        this.f236904c = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return kotlin.jvm.internal.o.b(this.f236902a, bVar.f236902a) && kotlin.jvm.internal.o.b(this.f236903b, bVar.f236903b) && this.f236904c == bVar.f236904c;
    }

    public int hashCode() {
        int iHashCode = this.f236902a.hashCode() * 31;
        th5.l lVar = this.f236903b;
        return ((iHashCode + (lVar == null ? 0 : lVar.hashCode())) * 31) + Integer.hashCode(this.f236904c);
    }

    public String toString() {
        return "ClosableInfo(closable=" + this.f236902a + ", coroutineContext=" + this.f236903b + ", stage=" + this.f236904c + ')';
    }
}
