package qd2;

import wq4.gk1;
import wq4.ok1;
import wq4.xx2;

/* loaded from: classes3.dex */
public final class p implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final int f335611d;

    /* renamed from: e, reason: collision with root package name */
    public final xx2 f335612e;

    /* renamed from: f, reason: collision with root package name */
    public pk0.f0 f335613f;

    /* renamed from: g, reason: collision with root package name */
    public final gk1 f335614g;

    /* renamed from: h, reason: collision with root package name */
    public ok1 f335615h;

    /* renamed from: i, reason: collision with root package name */
    public final String f335616i;

    public p(int i16, xx2 xx2Var, pk0.f0 f0Var, gk1 gk1Var, ok1 ok1Var, String str, int i17, kotlin.jvm.internal.i iVar) {
        xx2Var = (i17 & 2) != 0 ? null : xx2Var;
        f0Var = (i17 & 4) != 0 ? null : f0Var;
        gk1Var = (i17 & 8) != 0 ? null : gk1Var;
        ok1Var = (i17 & 16) != 0 ? null : ok1Var;
        str = (i17 & 32) != 0 ? null : str;
        this.f335611d = i16;
        this.f335612e = xx2Var;
        this.f335613f = f0Var;
        this.f335614g = gk1Var;
        this.f335615h = ok1Var;
        this.f335616i = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f335611d == pVar.f335611d && kotlin.jvm.internal.o.b(this.f335612e, pVar.f335612e) && kotlin.jvm.internal.o.b(this.f335613f, pVar.f335613f) && kotlin.jvm.internal.o.b(this.f335614g, pVar.f335614g) && kotlin.jvm.internal.o.b(this.f335615h, pVar.f335615h) && kotlin.jvm.internal.o.b(this.f335616i, pVar.f335616i);
    }

    @Override // c75.c
    public long getItemId() {
        return 0L;
    }

    @Override // c75.c
    public int h() {
        return this.f335611d;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f335611d) * 31;
        xx2 xx2Var = this.f335612e;
        int iHashCode2 = (iHashCode + (xx2Var == null ? 0 : xx2Var.hashCode())) * 31;
        pk0.f0 f0Var = this.f335613f;
        int iHashCode3 = (iHashCode2 + (f0Var == null ? 0 : f0Var.hashCode())) * 31;
        gk1 gk1Var = this.f335614g;
        int iHashCode4 = (iHashCode3 + (gk1Var == null ? 0 : gk1Var.hashCode())) * 31;
        ok1 ok1Var = this.f335615h;
        int iHashCode5 = (iHashCode4 + (ok1Var == null ? 0 : ok1Var.hashCode())) * 31;
        String str = this.f335616i;
        return iHashCode5 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "GameTogetherItem(type=" + this.f335611d + ", cardInfo=" + this.f335612e + ", cardRoot=" + this.f335613f + ", anchorTeamInfo=" + this.f335614g + ", visitorTeamInfo=" + this.f335615h + ", wording=" + this.f335616i + ')';
    }
}
