package c72;

/* loaded from: classes5.dex */
public final class m2 {

    /* renamed from: a, reason: collision with root package name */
    public final int f20109a;

    /* renamed from: b, reason: collision with root package name */
    public final r2 f20110b;

    public m2(int i16, r2 locationInfo) {
        kotlin.jvm.internal.o.g(locationInfo, "locationInfo");
        this.f20109a = i16;
        this.f20110b = locationInfo;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m2)) {
            return false;
        }
        m2 m2Var = (m2) obj;
        return this.f20109a == m2Var.f20109a && kotlin.jvm.internal.o.b(this.f20110b, m2Var.f20110b);
    }

    public int hashCode() {
        return (Integer.hashCode(this.f20109a) * 31) + this.f20110b.hashCode();
    }

    public String toString() {
        return "LocationInfoWrapper(stickerType=" + this.f20109a + ", locationInfo=" + this.f20110b + ')';
    }
}
