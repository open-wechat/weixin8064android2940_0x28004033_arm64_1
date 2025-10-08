package ah0;

/* loaded from: classes3.dex */
public final class a0 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f3250a;

    /* renamed from: b, reason: collision with root package name */
    public final long f3251b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f3252c;

    public a0(Object obj, long j16, boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        z16 = (i16 & 4) != 0 ? false : z16;
        this.f3250a = obj;
        this.f3251b = j16;
        this.f3252c = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return kotlin.jvm.internal.o.b(this.f3250a, a0Var.f3250a) && this.f3251b == a0Var.f3251b && this.f3252c == a0Var.f3252c;
    }

    public int hashCode() {
        Object obj = this.f3250a;
        return ((((obj == null ? 0 : obj.hashCode()) * 31) + Long.hashCode(this.f3251b)) * 31) + Boolean.hashCode(this.f3252c);
    }

    public String toString() {
        StringBuilder sb6;
        String str;
        boolean z16 = this.f3252c;
        long j16 = this.f3251b;
        if (z16) {
            sb6 = new StringBuilder();
            sb6.append(j16);
            str = "ns";
        } else {
            sb6 = new StringBuilder();
            sb6.append(j16);
            str = "ms";
        }
        sb6.append(str);
        return sb6.toString();
    }
}
