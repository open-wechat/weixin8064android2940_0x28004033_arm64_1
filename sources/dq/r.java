package dq;

/* loaded from: classes10.dex */
public abstract class r {

    /* renamed from: a */
    public final int f215390a;

    public r(int i16) {
        this.f215390a = i16;
    }

    public boolean a(String groupId) {
        kotlin.jvm.internal.o.g(groupId, "groupId");
        return kotlin.jvm.internal.o.b(c(), groupId);
    }

    public boolean b(Object obj) {
        if (equals(obj) && (obj instanceof r)) {
            r rVar = (r) obj;
            if (kotlin.jvm.internal.o.b(rVar.d(), d()) && kotlin.jvm.internal.o.b(rVar.e(), e())) {
                return true;
            }
        }
        return false;
    }

    public abstract String c();

    public abstract String d();

    public abstract String e();

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof r) && kotlin.jvm.internal.o.b(obj.getClass(), getClass())) {
            r rVar = (r) obj;
            if (rVar.f215390a == this.f215390a && kotlin.jvm.internal.o.b(rVar.c(), c())) {
                return true;
            }
        }
        return false;
    }
}
