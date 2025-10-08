package xd2;

/* loaded from: classes.dex */
public final class m0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f422701a;

    /* renamed from: b, reason: collision with root package name */
    public final String f422702b;

    public m0(String str, String str2) {
        this.f422701a = str;
        this.f422702b = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        return kotlin.jvm.internal.o.b(this.f422701a, m0Var.f422701a) && kotlin.jvm.internal.o.b(this.f422702b, m0Var.f422702b);
    }

    public int hashCode() {
        String str = this.f422701a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f422702b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "ScreenDeviceData(displayName=" + this.f422701a + ", id=" + this.f422702b + ')';
    }
}
