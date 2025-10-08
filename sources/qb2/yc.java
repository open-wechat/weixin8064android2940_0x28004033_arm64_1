package qb2;

/* loaded from: classes3.dex */
public final class yc {

    /* renamed from: a, reason: collision with root package name */
    public final int f335168a;

    /* renamed from: b, reason: collision with root package name */
    public final int f335169b;

    /* renamed from: c, reason: collision with root package name */
    public final String f335170c;

    /* renamed from: d, reason: collision with root package name */
    public final int f335171d;

    /* renamed from: e, reason: collision with root package name */
    public final int f335172e;

    public yc(int i16, int i17, String giftId, int i18, int i19) {
        kotlin.jvm.internal.o.g(giftId, "giftId");
        this.f335168a = i16;
        this.f335169b = i17;
        this.f335170c = giftId;
        this.f335171d = i18;
        this.f335172e = i19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yc)) {
            return false;
        }
        yc ycVar = (yc) obj;
        return this.f335168a == ycVar.f335168a && this.f335169b == ycVar.f335169b && kotlin.jvm.internal.o.b(this.f335170c, ycVar.f335170c) && this.f335171d == ycVar.f335171d && this.f335172e == ycVar.f335172e;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.f335168a) * 31) + Integer.hashCode(this.f335169b)) * 31) + this.f335170c.hashCode()) * 31) + Integer.hashCode(this.f335171d)) * 31) + Integer.hashCode(this.f335172e);
    }

    public String toString() {
        return "FinderLiveVisitorBattleRequestData(battleMode=" + this.f335168a + ", battleWinWay=" + this.f335169b + ", giftId=" + this.f335170c + ", battleDuration=" + this.f335171d + ", battleScope=" + this.f335172e + ')';
    }
}
