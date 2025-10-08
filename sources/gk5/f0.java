package gk5;

/* loaded from: classes5.dex */
public final class f0 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f247956a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f247957b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f247958c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f247959d;

    /* renamed from: e, reason: collision with root package name */
    public final String f247960e;

    /* renamed from: f, reason: collision with root package name */
    public final sj5.b f247961f;

    public f0(Object obj, Object obj2, Object obj3, Object obj4, String filePath, sj5.b classId) {
        kotlin.jvm.internal.o.g(filePath, "filePath");
        kotlin.jvm.internal.o.g(classId, "classId");
        this.f247956a = obj;
        this.f247957b = obj2;
        this.f247958c = obj3;
        this.f247959d = obj4;
        this.f247960e = filePath;
        this.f247961f = classId;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return kotlin.jvm.internal.o.b(this.f247956a, f0Var.f247956a) && kotlin.jvm.internal.o.b(this.f247957b, f0Var.f247957b) && kotlin.jvm.internal.o.b(this.f247958c, f0Var.f247958c) && kotlin.jvm.internal.o.b(this.f247959d, f0Var.f247959d) && kotlin.jvm.internal.o.b(this.f247960e, f0Var.f247960e) && kotlin.jvm.internal.o.b(this.f247961f, f0Var.f247961f);
    }

    public int hashCode() {
        Object obj = this.f247956a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f247957b;
        int iHashCode2 = (iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.f247958c;
        int iHashCode3 = (iHashCode2 + (obj3 == null ? 0 : obj3.hashCode())) * 31;
        Object obj4 = this.f247959d;
        return ((((iHashCode3 + (obj4 != null ? obj4.hashCode() : 0)) * 31) + this.f247960e.hashCode()) * 31) + this.f247961f.hashCode();
    }

    public String toString() {
        return "IncompatibleVersionErrorData(actualVersion=" + this.f247956a + ", compilerVersion=" + this.f247957b + ", languageVersion=" + this.f247958c + ", expectedVersion=" + this.f247959d + ", filePath=" + this.f247960e + ", classId=" + this.f247961f + ')';
    }
}
