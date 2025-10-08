package od2;

import wq4.pj1;

/* loaded from: classes.dex */
public final class m3 {

    /* renamed from: a, reason: collision with root package name */
    public final pj1 f318383a;

    public m3(pj1 pj1Var, int i16) {
        this.f318383a = pj1Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof m3) {
            return kotlin.jvm.internal.o.b(this.f318383a, ((m3) obj).f318383a);
        }
        return false;
    }

    public int hashCode() {
        pj1 pj1Var = this.f318383a;
        return ((pj1Var == null ? 0 : pj1Var.hashCode()) * 31) + Integer.hashCode(1);
    }

    public String toString() {
        return "FinderLiveContactInfo(contact=" + this.f318383a + ", type=1)";
    }
}
