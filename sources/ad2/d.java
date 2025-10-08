package ad2;

import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public String f2526a;

    /* renamed from: b, reason: collision with root package name */
    public Integer f2527b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f2528c;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !o.b(d.class, obj.getClass())) {
            return false;
        }
        d dVar = (d) obj;
        return o.b(this.f2526a, dVar.f2526a) && o.b(this.f2527b, dVar.f2527b);
    }

    public int hashCode() {
        String str = this.f2526a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Integer num = this.f2527b;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }
}
