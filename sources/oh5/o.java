package oh5;

import java.io.Serializable;

/* loaded from: classes8.dex */
public final class o implements Serializable {

    /* renamed from: d, reason: collision with root package name */
    public final Object f319915d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f319916e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f319917f;

    public o(Object obj, Object obj2, Object obj3) {
        this.f319915d = obj;
        this.f319916e = obj2;
        this.f319917f = obj3;
    }

    public final Object a() {
        return this.f319915d;
    }

    public final Object b() {
        return this.f319916e;
    }

    public final Object c() {
        return this.f319917f;
    }

    public final Object d() {
        return this.f319915d;
    }

    public final Object e() {
        return this.f319916e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return kotlin.jvm.internal.o.b(this.f319915d, oVar.f319915d) && kotlin.jvm.internal.o.b(this.f319916e, oVar.f319916e) && kotlin.jvm.internal.o.b(this.f319917f, oVar.f319917f);
    }

    public final Object f() {
        return this.f319917f;
    }

    public int hashCode() {
        Object obj = this.f319915d;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f319916e;
        int iHashCode2 = (iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.f319917f;
        return iHashCode2 + (obj3 != null ? obj3.hashCode() : 0);
    }

    public String toString() {
        return "(" + this.f319915d + ", " + this.f319916e + ", " + this.f319917f + ')';
    }
}
