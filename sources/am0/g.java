package am0;

/* loaded from: classes5.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final int f4305a;

    /* renamed from: b, reason: collision with root package name */
    public final int f4306b;

    public g(int i16, int i17) {
        this.f4305a = i16;
        this.f4306b = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f4305a == gVar.f4305a && this.f4306b == gVar.f4306b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f4305a) * 31) + Integer.hashCode(this.f4306b);
    }

    public String toString() {
        return "CameraKitReportSetting(scene=" + this.f4305a + ", subScene=" + this.f4306b + ')';
    }
}
