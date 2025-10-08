package r40;

/* loaded from: classes2.dex */
public final class l0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f341888a;

    /* renamed from: b, reason: collision with root package name */
    public final String f341889b;

    /* renamed from: c, reason: collision with root package name */
    public final String f341890c;

    /* renamed from: d, reason: collision with root package name */
    public final float f341891d;

    /* renamed from: e, reason: collision with root package name */
    public final float f341892e;

    public l0(String poiId, String poiName, String poiAddress, float f16, float f17) {
        kotlin.jvm.internal.o.g(poiId, "poiId");
        kotlin.jvm.internal.o.g(poiName, "poiName");
        kotlin.jvm.internal.o.g(poiAddress, "poiAddress");
        this.f341888a = poiId;
        this.f341889b = poiName;
        this.f341890c = poiAddress;
        this.f341891d = f16;
        this.f341892e = f17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l0)) {
            return false;
        }
        l0 l0Var = (l0) obj;
        return kotlin.jvm.internal.o.b(this.f341888a, l0Var.f341888a) && kotlin.jvm.internal.o.b(this.f341889b, l0Var.f341889b) && kotlin.jvm.internal.o.b(this.f341890c, l0Var.f341890c) && Float.compare(this.f341891d, l0Var.f341891d) == 0 && Float.compare(this.f341892e, l0Var.f341892e) == 0;
    }

    public int hashCode() {
        return (((((((this.f341888a.hashCode() * 31) + this.f341889b.hashCode()) * 31) + this.f341890c.hashCode()) * 31) + Float.hashCode(this.f341891d)) * 31) + Float.hashCode(this.f341892e);
    }

    public String toString() {
        return "POICorrectActionInfo(poiId=" + this.f341888a + ", poiName=" + this.f341889b + ", poiAddress=" + this.f341890c + ", longitude=" + this.f341891d + ", latitude=" + this.f341892e + ')';
    }
}
