package ti5;

import java.util.List;

/* loaded from: classes5.dex */
public final class y0 {

    /* renamed from: a, reason: collision with root package name */
    public final sj5.b f364930a;

    /* renamed from: b, reason: collision with root package name */
    public final List f364931b;

    public y0(sj5.b classId, List typeParametersCount) {
        kotlin.jvm.internal.o.g(classId, "classId");
        kotlin.jvm.internal.o.g(typeParametersCount, "typeParametersCount");
        this.f364930a = classId;
        this.f364931b = typeParametersCount;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y0)) {
            return false;
        }
        y0 y0Var = (y0) obj;
        return kotlin.jvm.internal.o.b(this.f364930a, y0Var.f364930a) && kotlin.jvm.internal.o.b(this.f364931b, y0Var.f364931b);
    }

    public int hashCode() {
        return (this.f364930a.hashCode() * 31) + this.f364931b.hashCode();
    }

    public String toString() {
        return "ClassRequest(classId=" + this.f364930a + ", typeParametersCount=" + this.f364931b + ')';
    }
}
