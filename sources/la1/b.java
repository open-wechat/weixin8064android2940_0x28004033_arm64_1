package la1;

import kotlin.jvm.internal.o;
import kotlinx.coroutines.q;

/* loaded from: classes5.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final q f296979a;

    /* renamed from: b, reason: collision with root package name */
    public final Class f296980b;

    public b(q continuation, Class respClazz) {
        o.g(continuation, "continuation");
        o.g(respClazz, "respClazz");
        this.f296979a = continuation;
        this.f296980b = respClazz;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return o.b(this.f296979a, bVar.f296979a) && o.b(this.f296980b, bVar.f296980b);
    }

    public int hashCode() {
        return (this.f296979a.hashCode() * 31) + this.f296980b.hashCode();
    }

    public String toString() {
        return "RequestContext(continuation=" + this.f296979a + ", respClazz=" + this.f296980b + ')';
    }
}
