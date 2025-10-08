package xd2;

/* loaded from: classes3.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final int f422765a;

    /* renamed from: b, reason: collision with root package name */
    public String f422766b;

    /* renamed from: c, reason: collision with root package name */
    public final int f422767c;

    /* renamed from: d, reason: collision with root package name */
    public int f422768d;

    /* renamed from: e, reason: collision with root package name */
    public int f422769e;

    public r(int i16, String str, int i17, int i18, int i19, int i26, kotlin.jvm.internal.i iVar) {
        str = (i26 & 2) != 0 ? "" : str;
        i19 = (i26 & 16) != 0 ? 0 : i19;
        this.f422765a = i16;
        this.f422766b = str;
        this.f422767c = i17;
        this.f422768d = i18;
        this.f422769e = i19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.f422765a == rVar.f422765a && kotlin.jvm.internal.o.b(this.f422766b, rVar.f422766b) && this.f422767c == rVar.f422767c && this.f422768d == rVar.f422768d && this.f422769e == rVar.f422769e;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f422765a) * 31;
        String str = this.f422766b;
        return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.f422767c)) * 31) + Integer.hashCode(this.f422768d)) * 31) + Integer.hashCode(this.f422769e);
    }

    public String toString() {
        return "subtitle:" + this.f422766b + ",index:" + this.f422767c + ",duration:" + this.f422768d;
    }
}
