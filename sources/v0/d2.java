package v0;

/* loaded from: classes12.dex */
public final class d2 implements c2 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f377415a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f377416b;

    public d2(Object obj, Object obj2) {
        this.f377415a = obj;
        this.f377416b = obj2;
    }

    public boolean a(Object obj, Object obj2) {
        return kotlin.jvm.internal.o.b(obj, this.f377415a) && kotlin.jvm.internal.o.b(obj2, this.f377416b);
    }

    public boolean equals(Object obj) {
        if (obj instanceof c2) {
            d2 d2Var = (d2) ((c2) obj);
            if (kotlin.jvm.internal.o.b(this.f377415a, d2Var.f377415a)) {
                if (kotlin.jvm.internal.o.b(this.f377416b, d2Var.f377416b)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        Object obj = this.f377415a;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.f377416b;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }
}
