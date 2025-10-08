package kk5;

/* loaded from: classes14.dex */
public abstract class r implements c2 {

    /* renamed from: a */
    public int f291204a;

    public abstract boolean b(ti5.j jVar);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c2) || obj.hashCode() != hashCode()) {
            return false;
        }
        c2 c2Var = (c2) obj;
        if (c2Var.getParameters().size() != getParameters().size()) {
            return false;
        }
        ti5.j jVarI = i();
        ti5.j jVarI2 = c2Var.i();
        if (jVarI2 == null) {
            return false;
        }
        if ((mk5.m.f(jVarI) || wj5.i.p(jVarI)) ? false : true) {
            if ((mk5.m.f(jVarI2) || wj5.i.p(jVarI2)) ? false : true) {
                return b(jVarI2);
            }
        }
        return false;
    }

    public int hashCode() {
        int i16 = this.f291204a;
        if (i16 != 0) {
            return i16;
        }
        ti5.j jVarI = i();
        int iHashCode = !mk5.m.f(jVarI) && !wj5.i.p(jVarI) ? wj5.i.g(jVarI).hashCode() : System.identityHashCode(this);
        this.f291204a = iHashCode;
        return iHashCode;
    }
}
