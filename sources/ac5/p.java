package ac5;

import java.util.Calendar;
import java.util.UUID;

/* loaded from: classes7.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final a f2450a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2451b;

    public p(a collectWhat, String key, int i16, kotlin.jvm.internal.i iVar) {
        if ((i16 & 2) != 0) {
            key = UUID.randomUUID().toString() + Calendar.getInstance().getTime();
        }
        kotlin.jvm.internal.o.g(collectWhat, "collectWhat");
        kotlin.jvm.internal.o.g(key, "key");
        this.f2450a = collectWhat;
        this.f2451b = key;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f2450a == pVar.f2450a && kotlin.jvm.internal.o.b(this.f2451b, pVar.f2451b);
    }

    public int hashCode() {
        return (this.f2450a.hashCode() * 31) + this.f2451b.hashCode();
    }

    public String toString() {
        return "UniqueTag(collectWhat=" + this.f2450a + ", key=" + this.f2451b + ')';
    }
}
