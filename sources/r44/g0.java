package r44;

/* loaded from: classes3.dex */
public final class g0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f341988a;

    /* renamed from: b, reason: collision with root package name */
    public final String f341989b;

    public g0(int i16, String userName) {
        kotlin.jvm.internal.o.g(userName, "userName");
        this.f341988a = i16;
        this.f341989b = userName;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return this.f341988a == g0Var.f341988a && kotlin.jvm.internal.o.b(this.f341989b, g0Var.f341989b);
    }

    public int hashCode() {
        return (Integer.hashCode(this.f341988a) * 31) + this.f341989b.hashCode();
    }

    public String toString() {
        return "UnReadNotifyInfo(createTime=" + this.f341988a + ", userName=" + this.f341989b + ')';
    }
}
