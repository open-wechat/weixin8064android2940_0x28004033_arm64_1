package sf2;

import wq4.yo2;

/* loaded from: classes2.dex */
public final class g5 {

    /* renamed from: a, reason: collision with root package name */
    public int f355373a;

    /* renamed from: b, reason: collision with root package name */
    public int f355374b;

    /* renamed from: c, reason: collision with root package name */
    public yo2 f355375c;

    public g5(int i16, int i17, yo2 yo2Var, int i18, kotlin.jvm.internal.i iVar) {
        yo2Var = (i18 & 4) != 0 ? null : yo2Var;
        this.f355373a = i16;
        this.f355374b = i17;
        this.f355375c = yo2Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g5)) {
            return false;
        }
        g5 g5Var = (g5) obj;
        return this.f355373a == g5Var.f355373a && this.f355374b == g5Var.f355374b && kotlin.jvm.internal.o.b(this.f355375c, g5Var.f355375c);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.f355373a) * 31) + Integer.hashCode(this.f355374b)) * 31;
        yo2 yo2Var = this.f355375c;
        return iHashCode + (yo2Var == null ? 0 : yo2Var.hashCode());
    }

    public String toString() {
        return "FriendTabLikeTipsState(state=" + this.f355373a + ", position=" + this.f355374b + ", tipsShowInfo=" + this.f355375c + ')';
    }
}
