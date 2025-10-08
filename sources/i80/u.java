package i80;

import java.util.List;
import wq4.i95;

/* loaded from: classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final List f268228a;

    /* renamed from: b, reason: collision with root package name */
    public final List f268229b;

    /* renamed from: c, reason: collision with root package name */
    public final i95 f268230c;

    public u(List remark, List phone, i95 i95Var) {
        kotlin.jvm.internal.o.g(remark, "remark");
        kotlin.jvm.internal.o.g(phone, "phone");
        this.f268228a = remark;
        this.f268229b = phone;
        this.f268230c = i95Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return kotlin.jvm.internal.o.b(this.f268228a, uVar.f268228a) && kotlin.jvm.internal.o.b(this.f268229b, uVar.f268229b) && kotlin.jvm.internal.o.b(this.f268230c, uVar.f268230c);
    }

    public int hashCode() {
        int iHashCode = ((this.f268228a.hashCode() * 31) + this.f268229b.hashCode()) * 31;
        i95 i95Var = this.f268230c;
        return iHashCode + (i95Var == null ? 0 : i95Var.hashCode());
    }

    public String toString() {
        return "RecommendRemarkSplit(remark=" + this.f268228a + ", phone=" + this.f268229b + ", imgMsgData=" + this.f268230c + ')';
    }
}
