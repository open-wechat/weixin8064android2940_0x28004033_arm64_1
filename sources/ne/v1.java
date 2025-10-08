package ne;

import java.util.List;

/* loaded from: classes5.dex */
public final class v1 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f310663a;

    /* renamed from: b, reason: collision with root package name */
    public final List f310664b;

    /* renamed from: c, reason: collision with root package name */
    public final List f310665c;

    public v1(boolean z16, List pathWhiteList, List exptList) {
        kotlin.jvm.internal.o.g(pathWhiteList, "pathWhiteList");
        kotlin.jvm.internal.o.g(exptList, "exptList");
        this.f310663a = z16;
        this.f310664b = pathWhiteList;
        this.f310665c = exptList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v1)) {
            return false;
        }
        v1 v1Var = (v1) obj;
        return this.f310663a == v1Var.f310663a && kotlin.jvm.internal.o.b(this.f310664b, v1Var.f310664b) && kotlin.jvm.internal.o.b(this.f310665c, v1Var.f310665c);
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.f310663a) * 31) + this.f310664b.hashCode()) * 31) + this.f310665c.hashCode();
    }

    public String toString() {
        return "SkylineExptGroup(isEnabled=" + this.f310663a + ", pathWhiteList=" + this.f310664b + ", exptList=" + this.f310665c + ')';
    }
}
