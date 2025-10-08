package hp2;

/* loaded from: classes5.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final int f264172a;

    /* renamed from: b, reason: collision with root package name */
    public final int f264173b;

    /* renamed from: c, reason: collision with root package name */
    public final int f264174c;

    /* renamed from: d, reason: collision with root package name */
    public final di5.a f264175d;

    /* renamed from: e, reason: collision with root package name */
    public final di5.q f264176e;

    public f(int i16, int i17, int i18, di5.a aVar, di5.q qVar, int i19, kotlin.jvm.internal.i iVar) {
        i17 = (i19 & 2) != 0 ? 0 : i17;
        i18 = (i19 & 4) != 0 ? 0 : i18;
        aVar = (i19 & 8) != 0 ? null : aVar;
        qVar = (i19 & 16) != 0 ? null : qVar;
        this.f264172a = i16;
        this.f264173b = i17;
        this.f264174c = i18;
        this.f264175d = aVar;
        this.f264176e = qVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f264172a == fVar.f264172a && this.f264173b == fVar.f264173b && this.f264174c == fVar.f264174c && kotlin.jvm.internal.o.b(this.f264175d, fVar.f264175d) && kotlin.jvm.internal.o.b(this.f264176e, fVar.f264176e);
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.f264172a) * 31) + Integer.hashCode(this.f264173b)) * 31) + Integer.hashCode(this.f264174c)) * 31;
        di5.a aVar = this.f264175d;
        int iHashCode2 = (iHashCode + (aVar == null ? 0 : aVar.hashCode())) * 31;
        di5.q qVar = this.f264176e;
        return iHashCode2 + (qVar != null ? qVar.hashCode() : 0);
    }

    public String toString() {
        return "MenuData(menuId=" + this.f264172a + ", colorResId=" + this.f264173b + ", titleResId=" + this.f264174c + ", onClick=" + this.f264175d + ", onMenuGetView=" + this.f264176e + ')';
    }
}
