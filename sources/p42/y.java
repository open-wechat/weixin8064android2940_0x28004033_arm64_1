package p42;

/* loaded from: classes5.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public boolean f324360a;

    /* renamed from: b, reason: collision with root package name */
    public int f324361b;

    /* renamed from: c, reason: collision with root package name */
    public final int f324362c;

    public y(boolean z16, int i16, int i17, int i18, kotlin.jvm.internal.i iVar) {
        z16 = (i18 & 1) != 0 ? false : z16;
        i16 = (i18 & 2) != 0 ? 0 : i16;
        i17 = (i18 & 4) != 0 ? 2 : i17;
        this.f324360a = z16;
        this.f324361b = i16;
        this.f324362c = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return this.f324360a == yVar.f324360a && this.f324361b == yVar.f324361b && this.f324362c == yVar.f324362c;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.f324360a) * 31) + Integer.hashCode(this.f324361b)) * 31) + Integer.hashCode(this.f324362c);
    }

    public String toString() {
        return "ClientThumbnailReq(enable=" + this.f324360a + ", exceedWidth=" + this.f324361b + ", clientThumbnailNum=" + this.f324362c + ')';
    }
}
