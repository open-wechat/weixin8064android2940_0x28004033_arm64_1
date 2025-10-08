package me2;

import kotlin.jvm.internal.o;
import wq4.jo1;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final jo1 f304441a;

    /* renamed from: b, reason: collision with root package name */
    public long f304442b;

    /* renamed from: c, reason: collision with root package name */
    public final long f304443c;

    public a(jo1 gift, long j16, long j17) {
        o.g(gift, "gift");
        this.f304441a = gift;
        this.f304442b = j16;
        this.f304443c = j17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f304441a, aVar.f304441a) && this.f304442b == aVar.f304442b && this.f304443c == aVar.f304443c;
    }

    public int hashCode() {
        return (((this.f304441a.hashCode() * 31) + Long.hashCode(this.f304442b)) * 31) + Long.hashCode(this.f304443c);
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("name: ");
        jo1 jo1Var = this.f304441a;
        sb6.append(jo1Var.getString(8));
        sb6.append(" price: ");
        sb6.append(jo1Var.getFloat(9));
        sb6.append(" target: ");
        sb6.append(this.f304442b);
        sb6.append(" curCount: ");
        sb6.append(this.f304443c);
        return sb6.toString();
    }
}
