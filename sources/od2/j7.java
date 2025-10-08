package od2;

import wq4.sq1;

/* loaded from: classes9.dex */
public final class j7 {

    /* renamed from: a, reason: collision with root package name */
    public final k7 f318303a;

    /* renamed from: b, reason: collision with root package name */
    public final sq1 f318304b;

    /* renamed from: c, reason: collision with root package name */
    public final i7 f318305c;

    public j7(k7 type, sq1 sq1Var, i7 i7Var, int i16, kotlin.jvm.internal.i iVar) {
        sq1Var = (i16 & 2) != 0 ? null : sq1Var;
        i7Var = (i16 & 4) != 0 ? null : i7Var;
        kotlin.jvm.internal.o.g(type, "type");
        this.f318303a = type;
        this.f318304b = sq1Var;
        this.f318305c = i7Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j7)) {
            return false;
        }
        j7 j7Var = (j7) obj;
        return this.f318303a == j7Var.f318303a && kotlin.jvm.internal.o.b(this.f318304b, j7Var.f318304b) && this.f318305c == j7Var.f318305c;
    }

    public int hashCode() {
        int iHashCode = this.f318303a.hashCode() * 31;
        sq1 sq1Var = this.f318304b;
        int iHashCode2 = (iHashCode + (sq1Var == null ? 0 : sq1Var.hashCode())) * 31;
        i7 i7Var = this.f318305c;
        return iHashCode2 + (i7Var != null ? i7Var.hashCode() : 0);
    }

    public String toString() {
        return "SongPlayListItem(type=" + this.f318303a + ", song=" + this.f318304b + ", headerType=" + this.f318305c + ')';
    }
}
