package qc2;

import wq4.q00;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public boolean f335452a;

    /* renamed from: b, reason: collision with root package name */
    public final q00 f335453b;

    public f(boolean z16, q00 productItem) {
        kotlin.jvm.internal.o.g(productItem, "productItem");
        this.f335452a = z16;
        this.f335453b = productItem;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f335452a == fVar.f335452a && kotlin.jvm.internal.o.b(this.f335453b, fVar.f335453b);
    }

    public int hashCode() {
        return (Boolean.hashCode(this.f335452a) * 31) + this.f335453b.hashCode();
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("isChoose=");
        sb6.append(this.f335452a);
        sb6.append(",  count=");
        q00 q00Var = this.f335453b;
        sb6.append(q00Var.getInteger(1));
        sb6.append(", giftId=");
        sb6.append(q00Var.getString(0));
        return sb6.toString();
    }
}
