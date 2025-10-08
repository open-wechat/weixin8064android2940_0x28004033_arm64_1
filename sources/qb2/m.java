package qb2;

import java.util.List;

/* loaded from: classes3.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final int f334611a;

    /* renamed from: b, reason: collision with root package name */
    public final int f334612b;

    /* renamed from: c, reason: collision with root package name */
    public final String f334613c;

    /* renamed from: d, reason: collision with root package name */
    public final int f334614d;

    /* renamed from: e, reason: collision with root package name */
    public final int f334615e;

    /* renamed from: f, reason: collision with root package name */
    public List f334616f;

    /* renamed from: g, reason: collision with root package name */
    public int f334617g;

    public m(int i16, int i17, String giftId, int i18, int i19, List battleTeam, int i26) {
        kotlin.jvm.internal.o.g(giftId, "giftId");
        kotlin.jvm.internal.o.g(battleTeam, "battleTeam");
        this.f334611a = i16;
        this.f334612b = i17;
        this.f334613c = giftId;
        this.f334614d = i18;
        this.f334615e = i19;
        this.f334616f = battleTeam;
        this.f334617g = i26;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f334611a == mVar.f334611a && this.f334612b == mVar.f334612b && kotlin.jvm.internal.o.b(this.f334613c, mVar.f334613c) && this.f334614d == mVar.f334614d && this.f334615e == mVar.f334615e && kotlin.jvm.internal.o.b(this.f334616f, mVar.f334616f) && this.f334617g == mVar.f334617g;
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.f334611a) * 31) + Integer.hashCode(this.f334612b)) * 31) + this.f334613c.hashCode()) * 31) + Integer.hashCode(this.f334614d)) * 31) + Integer.hashCode(this.f334615e)) * 31) + this.f334616f.hashCode()) * 31) + Integer.hashCode(this.f334617g);
    }

    public String toString() {
        return "battleMode: " + this.f334611a + " battleWinWay: " + this.f334612b + " selectGiftId: " + this.f334613c + " battleDuration: " + this.f334614d + " battleScope: " + this.f334615e + " battleLayout: " + this.f334617g + " battleTeam: " + ld2.w.f297833a.a(this.f334616f) + ' ';
    }
}
