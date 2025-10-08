package ox;

/* loaded from: classes.dex */
public final class i2 {

    /* renamed from: a, reason: collision with root package name */
    public final String f322781a;

    /* renamed from: b, reason: collision with root package name */
    public final String f322782b;

    public i2(String str, String str2) {
        this.f322781a = str;
        this.f322782b = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i2)) {
            return false;
        }
        i2 i2Var = (i2) obj;
        return kotlin.jvm.internal.o.b(this.f322781a, i2Var.f322781a) && kotlin.jvm.internal.o.b(this.f322782b, i2Var.f322782b);
    }

    public int hashCode() {
        String str = this.f322781a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f322782b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "EcsUserInfo(displayNickname=" + this.f322781a + ", remoteAvatarUrl=" + this.f322782b + ')';
    }
}
