package dh;

/* loaded from: classes4.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final Boolean f211350a;

    /* renamed from: b, reason: collision with root package name */
    public final Boolean f211351b;

    /* renamed from: c, reason: collision with root package name */
    public final Boolean f211352c;

    /* renamed from: d, reason: collision with root package name */
    public final int f211353d;

    /* renamed from: e, reason: collision with root package name */
    public final int f211354e;

    /* renamed from: f, reason: collision with root package name */
    public final Boolean f211355f;

    public g(Boolean bool, Boolean bool2, Boolean bool3, int i16, int i17, Boolean bool4) {
        this.f211350a = bool;
        this.f211351b = bool2;
        this.f211352c = bool3;
        this.f211353d = i16;
        this.f211354e = i17;
        this.f211355f = bool4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return kotlin.jvm.internal.o.b(this.f211350a, gVar.f211350a) && kotlin.jvm.internal.o.b(this.f211351b, gVar.f211351b) && kotlin.jvm.internal.o.b(this.f211352c, gVar.f211352c) && this.f211353d == gVar.f211353d && this.f211354e == gVar.f211354e && kotlin.jvm.internal.o.b(this.f211355f, gVar.f211355f);
    }

    public int hashCode() {
        Boolean bool = this.f211350a;
        int iHashCode = (bool != null ? bool.hashCode() : 0) * 31;
        Boolean bool2 = this.f211351b;
        int iHashCode2 = (iHashCode + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        Boolean bool3 = this.f211352c;
        int iHashCode3 = (((((iHashCode2 + (bool3 != null ? bool3.hashCode() : 0)) * 31) + this.f211353d) * 31) + this.f211354e) * 31;
        Boolean bool4 = this.f211355f;
        return iHashCode3 + (bool4 != null ? bool4.hashCode() : 0);
    }

    public String toString() {
        return "DeviceChargeSates(deviceChargingV1=" + this.f211350a + ", deviceChargingV2=" + this.f211351b + ", deviceChargingV3=" + this.f211352c + ", status=" + this.f211353d + ", plugged=" + this.f211354e + ", onBattery=" + this.f211355f + ")";
    }
}
