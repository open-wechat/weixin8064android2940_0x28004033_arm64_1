package kk5;

/* loaded from: classes11.dex */
public abstract class m2 implements l2 {
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l2)) {
            return false;
        }
        l2 l2Var = (l2) obj;
        return a() == l2Var.a() && b() == l2Var.b() && getType().equals(l2Var.getType());
    }

    public int hashCode() {
        int iHashCode = b().hashCode();
        if (z2.o(getType())) {
            return (iHashCode * 31) + 19;
        }
        return (iHashCode * 31) + (a() ? 17 : getType().hashCode());
    }

    public String toString() {
        if (a()) {
            return "*";
        }
        if (b() == d3.f291134f) {
            return getType().toString();
        }
        return b() + " " + getType();
    }
}
