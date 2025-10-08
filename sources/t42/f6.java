package t42;

/* loaded from: classes2.dex */
public final class f6 {

    /* renamed from: a, reason: collision with root package name */
    public final long f360920a;

    /* renamed from: b, reason: collision with root package name */
    public final int f360921b;

    /* renamed from: c, reason: collision with root package name */
    public final int f360922c;

    /* renamed from: d, reason: collision with root package name */
    public final int f360923d;

    public f6(long j16, int i16, int i17, int i18) {
        this.f360920a = j16;
        this.f360921b = i16;
        this.f360922c = i17;
        this.f360923d = i18;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof f6)) {
            return false;
        }
        f6 f6Var = (f6) obj;
        return this.f360920a == f6Var.f360920a && this.f360921b == f6Var.f360921b && this.f360922c == f6Var.f360922c && this.f360923d == f6Var.f360923d;
    }

    public int hashCode() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f360920a);
        sb6.append('_');
        sb6.append(this.f360921b);
        sb6.append('_');
        sb6.append(this.f360922c);
        sb6.append('_');
        sb6.append(this.f360923d);
        return sb6.toString().hashCode();
    }
}
