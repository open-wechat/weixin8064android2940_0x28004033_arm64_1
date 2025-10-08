package pc;

import kotlin.jvm.internal.o;
import mq4.l;

/* loaded from: classes5.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final int f326505a;

    /* renamed from: b, reason: collision with root package name */
    public final l f326506b;

    public b(int i16, l callback) {
        o.g(callback, "callback");
        this.f326505a = i16;
        this.f326506b = callback;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f326505a == bVar.f326505a && o.b(this.f326506b, bVar.f326506b);
    }

    public int hashCode() {
        return (Integer.hashCode(this.f326505a) * 31) + this.f326506b.hashCode();
    }

    public String toString() {
        return "CallbackItem(id=" + this.f326505a + ", callback=" + this.f326506b + ')';
    }
}
