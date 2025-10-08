package dh;

/* loaded from: classes5.dex */
public final class d1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f211332a;

    /* renamed from: b, reason: collision with root package name */
    public final String f211333b;

    /* renamed from: c, reason: collision with root package name */
    public final String f211334c;

    /* renamed from: d, reason: collision with root package name */
    public final int f211335d;

    public d1(String manufacture, String action, String settingName, int i16) {
        kotlin.jvm.internal.o.g(manufacture, "manufacture");
        kotlin.jvm.internal.o.g(action, "action");
        kotlin.jvm.internal.o.g(settingName, "settingName");
        this.f211332a = manufacture;
        this.f211333b = action;
        this.f211334c = settingName;
        this.f211335d = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d1)) {
            return false;
        }
        d1 d1Var = (d1) obj;
        return kotlin.jvm.internal.o.b(this.f211332a, d1Var.f211332a) && kotlin.jvm.internal.o.b(this.f211333b, d1Var.f211333b) && kotlin.jvm.internal.o.b(this.f211334c, d1Var.f211334c) && this.f211335d == d1Var.f211335d;
    }

    public int hashCode() {
        String str = this.f211332a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f211333b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f211334c;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.f211335d;
    }

    public String toString() {
        return "PowerSaveModeEntry(manufacture=" + this.f211332a + ", action=" + this.f211333b + ", settingName=" + this.f211334c + ", positive=" + this.f211335d + ")";
    }
}
