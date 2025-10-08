package fk2;

import wq4.al2;

/* loaded from: classes2.dex */
public final class r2 {

    /* renamed from: a */
    public final al2 f230584a;

    /* renamed from: b */
    public final sf2.j5 f230585b;

    /* renamed from: c */
    public final int f230586c;

    /* renamed from: d */
    public final int f230587d;

    /* renamed from: e */
    public final t2 f230588e;

    public r2(al2 al2Var, sf2.j5 j5Var, int i16, int i17, t2 type) {
        kotlin.jvm.internal.o.g(type, "type");
        this.f230584a = al2Var;
        this.f230585b = j5Var;
        this.f230586c = i16;
        this.f230587d = i17;
        this.f230588e = type;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r2)) {
            return false;
        }
        r2 r2Var = (r2) obj;
        return kotlin.jvm.internal.o.b(this.f230584a, r2Var.f230584a) && kotlin.jvm.internal.o.b(this.f230585b, r2Var.f230585b) && this.f230586c == r2Var.f230586c && this.f230587d == r2Var.f230587d && this.f230588e == r2Var.f230588e;
    }

    public int hashCode() {
        al2 al2Var = this.f230584a;
        int iHashCode = (al2Var == null ? 0 : al2Var.hashCode()) * 31;
        sf2.j5 j5Var = this.f230585b;
        return ((((((iHashCode + (j5Var != null ? j5Var.hashCode() : 0)) * 31) + Integer.hashCode(this.f230586c)) * 31) + Integer.hashCode(this.f230587d)) * 31) + this.f230588e.hashCode();
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("finder_context_id=");
        al2 al2Var = this.f230584a;
        sb6.append(al2Var != null ? al2Var.getString(1) : null);
        sb6.append(",feed=");
        sb6.append(v2.f230667a.b(this.f230585b));
        sb6.append(",playPercent=");
        sb6.append(this.f230586c);
        sb6.append(",count=");
        sb6.append(this.f230587d);
        sb6.append(",type=");
        sb6.append(this.f230588e);
        return sb6.toString();
    }
}
