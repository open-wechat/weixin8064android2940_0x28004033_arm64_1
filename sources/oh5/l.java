package oh5;

import java.io.Serializable;

/* loaded from: classes4.dex */
public final class l implements Serializable {

    /* renamed from: d, reason: collision with root package name */
    public final Object f319907d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f319908e;

    public l(Object obj, Object obj2) {
        this.f319907d = obj;
        this.f319908e = obj2;
    }

    public final Object a() {
        return this.f319907d;
    }

    public final Object b() {
        return this.f319908e;
    }

    public final Object c() {
        return this.f319907d;
    }

    public final Object d() {
        return this.f319908e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return kotlin.jvm.internal.o.b(this.f319907d, lVar.f319907d) && kotlin.jvm.internal.o.b(this.f319908e, lVar.f319908e);
    }

    public int hashCode() {
        Object obj = this.f319907d;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f319908e;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return "(" + this.f319907d + ", " + this.f319908e + ')';
    }
}
